package Hotel.room.management.controllers;

import Hotel.room.management.models.Booking;
import Hotel.room.management.services.BookingService;
import org.springframework.web.bind.annotation.*;

// FIX #5: Removed unused imports:
//   - org.springframework.beans.factory.annotation.Autowired (not used)
//   - org.springframework.http.HttpStatus (not used)
//   - org.springframework.http.ResponseEntity (not used)
//   - java.time.LocalDateTime (not used)
//   - java.util.List (not used)

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/")
    public Booking createBooking(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    @PutMapping("/{id}/checkin")
    public Booking checkIn(@PathVariable Long id) {
        return bookingService.checkIn(id);
    }

    @PutMapping("/{id}/checkout")
    public Booking checkOut(@PathVariable Long id) {
        return bookingService.checkOut(id);
    }
}