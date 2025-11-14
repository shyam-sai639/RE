package com.example.RE3.service;

import com.example.RE3.model.Property;
import com.example.RE3.model.User;
import com.example.RE3.model.status.PropertyStatus;
import com.example.RE3.repository.PropertyRepository;
import com.example.RE3.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyServiceImpl implements PropertyService{
    @Autowired
    private PropertyRepository propertyRepository;
    @Autowired
    private UserRepository userRepository;
    @Override
    public ResponseEntity<?> getPropertyUser(Property property, String uniqueId, long userId) {

        // Check duplicates using correct repository methods
        boolean exists =
                propertyRepository.existsByPropertyId(property.getPropertyId()) ||
                        propertyRepository.existsByAddress(property.getAddress()) ||
                        propertyRepository.existsByTitleDeedNumber(property.getTitleDeedNumber()) ||
                        propertyRepository.existsByLatitudeAndLongitude(property.getLatitude(), property.getLongitude());

        if (exists) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Property already exists by\n1. Deed Number\n2. Address\n3. Property Id\n4. Coordinates");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        property.setPropertyStatus(PropertyStatus.PENDING);
        property.setUser(user);          // JPA relation
        property.setUniqueUserId(uniqueId); // store external unique identifier
        propertyRepository.save(property);
        return ResponseEntity.ok("Property successfully registered");
    }


    @Override
    public String checkProperty(String propertyId) {
        boolean existsId = propertyRepository.existsByPropertyId(propertyId);
        if(existsId){
            return "property exits, donn't add the property";
        }
        return "Property not found procced with regestration";
    }

    @Override
    public String getCheckProperty(String propertyId) {
        boolean existsId = propertyRepository.existsByPropertyId(propertyId);
        if (existsId) {
            return "FOUND";
        }
        return "NOT FOUND";
    }

    @Override
    public List<Property> getPropertyById(Long userId) {
        return propertyRepository.findAllById(userId);
    }
}
