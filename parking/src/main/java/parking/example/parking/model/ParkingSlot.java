package parking.example.parking.model;

import jakarta.persistence.*;

@Entity
public class ParkingSlot {
    @Id
    private Integer id; // Slot numbers 1-10

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    private boolean occupied = false;

    public ParkingSlot() {}
    public ParkingSlot(Integer id) { this.id = id; }

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }
    public boolean isOccupied() { return occupied; }
    public void setOccupied(boolean occupied) { this.occupied = occupied; }
}