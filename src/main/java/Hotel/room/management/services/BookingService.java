package Hotel.room.management.services;


import Hotel.room.management.models.Booking;
import Hotel.room.management.models.Room;
import Hotel.room.management.models.RoomStatus;
import Hotel.room.management.repositories.BookingRepository;
import Hotel.room.management.repositories.RoomRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final RoomService roomService;

    public BookingService(BookingRepository bookingRepository, RoomService roomService) {
        this.bookingRepository = bookingRepository;
        this.roomService = roomService;
    }

    public Booking createBooking(Booking booking) {
        // Check for availability of the room before creating a booking
        if (isRoomAvailable(booking.getRoom(), booking.getCheckInDate(), booking.getCheckOutDate())) {

            booking.setStatus(Booking.BookingStatus.CONFIRMED);
            return bookingRepository.save(booking);
        } else {
            throw new RuntimeException("The selected room is not available for the requested dates.");
        }
    }

    public boolean isRoomAvailable(Room room, LocalDate checkIn, LocalDate checkOut) {
        List<Booking> conflictingBookings = bookingRepository.findAll().stream()
                .filter(booking -> booking.getRoom().equals(room) &&
                        !(booking.getCheckOutDate().isBefore(checkIn) || booking.getCheckInDate().isAfter(checkOut)))
                .toList();
        return conflictingBookings.isEmpty();
    }



    public Booking checkIn(Long bookingId) {
        return bookingRepository.findById(bookingId).map(booking -> {
            if (booking.getStatus() != Booking.BookingStatus.CONFIRMED) {
                throw new RuntimeException("Cannot check in without confirmation");
            }
            booking.setActualCheckIn(LocalDate.now());
            return bookingRepository.save(booking);
        }).orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public Booking checkOut(Long bookingId) {
        return bookingRepository.findById(bookingId).map(booking -> {
            if (booking.getActualCheckIn() == null) {
                throw new RuntimeException("Cannot check out without checking in");
            }
            booking.setActualCheckOut(LocalDate.now());
            booking.setStatus(Booking.BookingStatus.COMPLETED);
            // Update the associated room status to available after checkout.
            roomService.updateRoomStatus(booking.getRoom().getId(), RoomStatus.AVAILABLE);
            return bookingRepository.save(booking);
        }).orElseThrow(() -> new RuntimeException("Booking not found"));
    }

}
