package Hotel.room.management.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import java.util.Objects;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name="rooms")
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private RoomType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "available", nullable = false)
    private RoomStatus status = RoomStatus.AVAILABLE;

    private String description;
    private double price;

    // Constructors
    public Room() {}

    public Room(RoomType type, String description, double price, RoomStatus status) {
        this.type = type;
        this.description = description;
        this.price = price;
        this.status = status;
    }

    // Getters/Setters
    public Long getId() { return id; }
    public RoomType getType() { return type; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public RoomStatus isAvailable() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setType(RoomType type) { this.type = type; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(double price) { this.price = price; }
    public void setAvailable(RoomStatus status) { this.status = status; }

    // FIX #2: Added equals() and hashCode() based on 'id'
    // Without this, BookingService.isRoomAvailable() uses reference equality,
    // which fails when the same room is fetched in different JPA sessions/contexts.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Room)) return false;
        Room room = (Room) o;
        return Objects.equals(id, room.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}