package parking.example.parking.service;

import parking.example.parking.model.ParkingSlot;
import parking.example.parking.model.Vehicle;
import parking.example.parking.repository.ParkingSlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ParkingService {

    @Autowired
    private ParkingSlotRepository slotRepository;

    // PARK: Finds first free slot and assigns vehicle
    public String parkVehicle(Vehicle vehicle) {
        List<ParkingSlot> slots = slotRepository.findAll();
        for (ParkingSlot slot : slots) {
            if (!slot.isOccupied()) {
                slot.setVehicle(vehicle);
                slot.setOccupied(true);
                slotRepository.save(slot);
                return "Parked at Slot " + slot.getId();
            }
        }
        return "No slots available!";
    }

    // REMOVE: Clears the vehicle but keeps the slot
    public String releaseSlot(Integer slotId) {
        return slotRepository.findById(slotId).map(slot -> {
            slot.setVehicle(null); // Remove vehicle link
            slot.setOccupied(false);
            slotRepository.save(slot);
            return "Slot " + slotId + " is now free.";
        }).orElse("Slot not found");
    }
}