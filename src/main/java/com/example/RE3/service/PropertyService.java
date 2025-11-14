package com.example.RE3.service;

import com.example.RE3.model.Property;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PropertyService {
    ResponseEntity<?> getPropertyUser(Property property, String uniqueId, long userId);

    String checkProperty(String propertyId);

    String getCheckProperty(String propertyId);

    List<Property> getPropertyById(Long userId);
}
