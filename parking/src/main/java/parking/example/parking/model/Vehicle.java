package parking.example.parking.model;

import jakarta.persistence.*;

@Entity
public class Vehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ownerName;
    private String plateNumber;
 

    public Vehicle() {}
    public Vehicle(String ownerName, String plateNumber) {
        this.ownerName = ownerName;
        this.plateNumber = plateNumber;
    }
    // Getters and Setters
    public Long getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }
    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
}