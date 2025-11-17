package com.springmvc.models.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum SignatureTypeId {
    PEP("PEP"),
    UNEP("UNEP"),
    UKEP("UKEP"),
    UNKN("UNKN");

    private final String value;

    SignatureTypeId(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SignatureTypeId fromValue(String value) {
        for (SignatureTypeId type : values()) {
            if (type.value.equalsIgnoreCase(value)) {
                return type;
            }
        }
        return UNKN;
    }
}
