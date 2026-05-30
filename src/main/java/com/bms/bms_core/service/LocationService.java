package com.bms.bms_core.service;

import com.bms.bms_core.config.Constants;
import com.bms.bms_core.models.Location;
import com.bms.bms_core.repositories.LocationRepository;
import com.bms.bms_core.utilities.CommonUtility;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LocationService {
    @Autowired
    LocationRepository locationRepository;
    public Location createLocation(Location location) {
        location.setCreatedAt(LocalDateTime.now());
        location.setUpdatedAt(LocalDateTime.now());
        location.setCreatedBy(Constants.systemName);
        location.setUpdatedBy(Constants.systemName);
        location.setId(CommonUtility.generateUserId(Constants.locationName));
        return locationRepository.save(location);
    }
}
