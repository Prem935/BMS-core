package com.bms.bms_core.utilities;

import com.bms.bms_core.models.GlobalRecords;

import java.time.LocalDateTime;

public class CommonUtility {
    public static synchronized String generateUserId(String entityName){
        long timeStamp = System.currentTimeMillis();
        return entityName + "-" + timeStamp;
    }

    public static synchronized void setGlobalRecordFields(GlobalRecords globalRecords,
                                                          String entityName,
                                                          String createdBy,
                                                          String updatedBy){
        globalRecords.setId(CommonUtility.generateUserId(entityName));
        globalRecords.setCreatedAt(LocalDateTime.now());
        globalRecords.setUpdatedAt(LocalDateTime.now());
        globalRecords.setCreatedBy(createdBy);
        globalRecords.setUpdatedBy(updatedBy);
    }
}
