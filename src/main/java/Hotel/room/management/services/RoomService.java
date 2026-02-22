package Hotel.room.management.services;

import Hotel.room.management.models.Room;
import Hotel.room.management.models.RoomStatus;
import Hotel.room.management.repositories.RoomRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class RoomService {

    // FIX #3: Removed duplicate @Autowired field injection.
    // The original code had BOTH @Autowired on the field AND constructor injection,
    // causing double injection. Using only constructor injection is the recommended approach.
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room addRoom(Room room) {
        return roomRepository.save(room);
    }

    public Room updateRoom(Long id, Room updatedRoom) {
        return roomRepository.findById(id).map(room -> {
            room.setType(updatedRoom.getType());
            room.setPrice(updatedRoom.getPrice());
            room.setDescription(updatedRoom.getDescription());
            return roomRepository.save(room);
        }).orElseThrow(() -> new RuntimeException("Room not found"));
    }

    public void updateRoomStatus(Long id, RoomStatus status) {
        roomRepository.findById(id).ifPresent(room -> {
            room.setAvailable(status);
            roomRepository.save(room);
        });
    }

    public List<Room> getAvailableRooms() {
        return roomRepository.findAll().stream()
                .filter(room -> room.isAvailable() == RoomStatus.AVAILABLE)
                .toList();
    }
}