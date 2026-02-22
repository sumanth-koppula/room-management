package Hotel.room.management.controllers;

import Hotel.room.management.models.Room;
import Hotel.room.management.models.RoomStatus;
import Hotel.room.management.services.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// FIX #4: Removed unused imports:
//   - org.springframework.beans.factory.annotation.Autowired (not used)
//   - org.springframework.http.HttpStatus (not used)
//   - org.springframework.http.ResponseEntity (not used)
//   - org.springframework.security.access.prepost.PreAuthorize (imported but never applied to any method)

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<Room> getAllRooms() {
        return roomService.getAllRooms();
    }

    @PostMapping
    public Room addRoom(@RequestBody Room room) {
        return roomService.addRoom(room);
    }

    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable Long id, @RequestBody Room updatedRoom) {
        return roomService.updateRoom(id, updatedRoom);
    }

    @PutMapping("/{id}/status")
    public void updateRoomStatus(@PathVariable Long id, @RequestParam String status) {
        roomService.updateRoomStatus(id, RoomStatus.valueOf(status.toUpperCase()));
    }
}