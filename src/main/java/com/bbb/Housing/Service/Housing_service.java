package com.bbb.Housing.Service;

import com.bbb.Housing.Model.Housing;
import com.bbb.Housing.Repository.Housing_repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Housing_service {

    @Autowired
    private Housing_repository repo;

    // Save housing data
    public List<Housing> saveHousingData(List<Housing> data){
        return repo.saveAll(data);
    }

    // Average sale price overall
    public Double getAveragePrice(){
        return repo.getAveragePrice();
    }

    // Average sale price by location
    public List<Object[]> getAveragePriceByLocation(){
        return repo.getAveragePriceByLocation();
    }

    // Maximum sale price
    public Double getMaxPrice(){
        return repo.getMaxPrice();
    }

    // Average price for given location
    public Double getAveragePriceForLocation(String location){
        return repo.getAveragePriceForLocation(location);
    }

    public void deleteByLocation(String location){
        repo.deleteByLocation(location);
    }
}