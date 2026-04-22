package com.hms.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum PaymentStatusEnum {
    
    PENDING("Pending"),
    PAID("Paid"),
    UNPAID("Unpaid"),
    PARTIALLY_PAID("Partially Paid"),
    REFUNDED("Refunded"),
    CANCELLED("Cancelled");
    
    private final String value;
    
    PaymentStatusEnum(String value) {
        this.value = value;
    }
    
    @JsonValue
    public String getValue() {
        return value;
    }
    
    @JsonCreator
    public static PaymentStatusEnum fromValue(String value) {
        for (PaymentStatusEnum status : PaymentStatusEnum.values()) {
            if (status.getValue().equalsIgnoreCase(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown payment status: " + value);
    }
}
