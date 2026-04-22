package com.hms.common.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.Getter;

@Getter
public enum PaymentModeEnum {
    
    CASH("Cash"),
    CARD("Card"),
    UPI("UPI"),
    NET_BANKING("Net Banking"),
    CHEQUE("Cheque"),
    INSURANCE("Insurance"),
    TPA("TPA");
    
    private final String value;
    
    PaymentModeEnum(String value) {
        this.value = value;
    }
    
    @JsonValue
    public String getValue() {
        return value;
    }
    
    @JsonCreator
    public static PaymentModeEnum fromValue(String value) {
        for (PaymentModeEnum mode : PaymentModeEnum.values()) {
            if (mode.getValue().equalsIgnoreCase(value)) {
                return mode;
            }
        }
        throw new IllegalArgumentException("Unknown payment mode: " + value);
    }
}
