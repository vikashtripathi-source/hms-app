package com.hms.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum BloodGroupEnum {
    
    A_POSITIVE("A+"),
    A_NEGATIVE("A-"),
    B_POSITIVE("B+"),
    B_NEGATIVE("B-"),
    AB_POSITIVE("AB+"),
    AB_NEGATIVE("AB-"),
    O_POSITIVE("O+"),
    O_NEGATIVE("O-");
    
    private final String value;
    
    BloodGroupEnum(String value) {
        this.value = value;
    }
    
    @JsonValue
    public String getValue() {
        return value;
    }
    
    @JsonCreator
    public static BloodGroupEnum fromValue(String value) {
        for (BloodGroupEnum bloodGroup : BloodGroupEnum.values()) {
            if (bloodGroup.getValue().equalsIgnoreCase(value)) {
                return bloodGroup;
            }
        }
        throw new IllegalArgumentException("Unknown blood group: " + value);
    }
}
