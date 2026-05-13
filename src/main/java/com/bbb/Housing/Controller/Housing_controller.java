package com.bbb.Housing.Controller;

import com.bbb.Housing.Model.Housing;
import com.bbb.Housing.Service.Housing_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/housing")
public class Housing_controller {

    @Autowired
    private Housing_service service;

    // Upload JSON data and store in MySQL
    @PostMapping("/upload")
    public List<Housing> saveHousingData(@RequestBody List<Housing> data) {
        return service.saveHousingData(data);
    }

    // Average sale price overall
    @GetMapping("/avg-price")
    public Double getAveragePrice() {
        return service.getAveragePrice();
    }

    // Average sale price by location
    @GetMapping("/avg-location")
    public List<Object[]> getAveragePriceByLocation() {
        return service.getAveragePriceByLocation();
    }

    // Maximum sale price
    @GetMapping("/max-price")
    public Double getMaxPrice() {
        return service.getMaxPrice();
    }

    // Average price for given location
    @GetMapping("/avg/{location}")
    public Double getAveragePriceForLocation(@PathVariable String location) {
        return service.getAveragePriceForLocation(location);
    }

    @DeleteMapping("/delete/{location}")
    public String deleteLocation(@PathVariable String location){
        service.deleteByLocation(location);
        return "Data deleted successfully";
    }
}