package Hotel.room.management.models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="bookings")
public class Booking {
    public enum BookingStatus { CONFIRMED, PENDING, CANCELLED, COMPLETED }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Room room;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    @Enumerated(EnumType.STRING)
    private BookingStatus status = BookingStatus.PENDING;

    private LocalDate actualCheckIn;
    private LocalDate actualCheckOut;

    // FIX #1: Added required no-arg constructor (JPA / Hibernate requires it for entity classes)
    public Booking() {}

    public Booking(Room room, LocalDate checkInDate, LocalDate checkOutDate, BookingStatus status) {
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = status;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public LocalDate getActualCheckIn() {
        return actualCheckIn;
    }

    public void setActualCheckIn(LocalDate actualCheckIn) {
        this.actualCheckIn = actualCheckIn;
    }

    public LocalDate getActualCheckOut() {
        return actualCheckOut;
    }

    public void setActualCheckOut(LocalDate actualCheckOut) {
        this.actualCheckOut = actualCheckOut;
    }
}