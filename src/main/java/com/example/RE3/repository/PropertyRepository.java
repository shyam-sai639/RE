package com.example.RE3.repository;

import com.example.RE3.model.Property;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property,Long> {
    List<Property> findAllById(long id);

    boolean existsByPropertyId(String propertyId);

    boolean existsByAddress(String address);

    boolean existsByLatitudeAndLongitude(String latitude, String longitude);

    boolean existsByTitleDeedNumber(String titleDeedNumber);

    List<Property> findAllById(Long userId);
}
