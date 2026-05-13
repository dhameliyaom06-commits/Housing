package com.bbb.Housing.Repository;

import com.bbb.Housing.Model.Housing;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface Housing_repository extends JpaRepository<Housing, Long> {

    // Average sale price overall
    @Query(value = "SELECT AVG(price) FROM housing", nativeQuery = true)
    Double getAveragePrice();

    // Average sale price by location
    @Query(value = "SELECT location, AVG(price) FROM housing GROUP BY location", nativeQuery = true)
    List<Object[]> getAveragePriceByLocation();

    // Max sale price
    @Query(value = "SELECT MAX(price) FROM housing", nativeQuery = true)
    Double getMaxPrice();

    // Avg price for given location
    @Query(value = "SELECT AVG(price) FROM housing WHERE location = :location", nativeQuery = true)
    Double getAveragePriceForLocation(@Param("location") String location);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM housing WHERE location = :location", nativeQuery = true)
    void deleteByLocation(@Param("location") String location);


}