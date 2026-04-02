package parking.example.parking.repository;

import parking.example.parking.model.ParkingSlot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParkingSlotRepository extends JpaRepository<ParkingSlot, Integer> {
    // No extra methods needed for basic 10-slot logic.
    // JpaRepository already provides:
    // .findAll() -> to see all 10 slots
    // .findById(id) -> to find a specific slot (1-10)
    // .save(entity) -> to update a slot when parking/removing
}