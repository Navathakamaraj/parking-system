package parking.example.parking.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import parking.example.parking.model.Vehicle;
import parking.example.parking.model.ParkingSlot;
import parking.example.parking.repository.ParkingSlotRepository;
import parking.example.parking.service.ParkingService;

import java.util.List;

@Controller // Use @Controller to return the HTML page
public class ParkingController {

    @Autowired
    private ParkingSlotRepository slotRepository;

    @Autowired
    private ParkingService parkingService;

    // FIX: This method provides the data for index.html
    @GetMapping("/")
    public String index(Model model) {
        List<ParkingSlot> allSlots = slotRepository.findAll();
        
        // Count how many are occupied to prevent the 'null' error in Thymeleaf
        long occupiedCount = allSlots.stream().filter(ParkingSlot::isOccupied).count();

        model.addAttribute("slots", allSlots);
        model.addAttribute("count", occupiedCount); // This variable is used in 10-count
        model.addAttribute("vehicle", new Vehicle()); // For the park form
        return "index";
    }

    // Handle Parking
    @PostMapping("/park")
    public String parkVehicle(@ModelAttribute Vehicle vehicle) {
        parkingService.parkVehicle(vehicle);
        return "redirect:/"; // Refresh the page
    }

    // Handle Removal from middle
    @PostMapping("/remove/{id}")
    public String removeVehicle(@PathVariable Integer id) {
        parkingService.releaseSlot(id);
        return "redirect:/"; // Refresh the page
    }
}