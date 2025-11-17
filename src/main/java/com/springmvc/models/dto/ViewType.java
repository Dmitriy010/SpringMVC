package com.springmvc.models.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ViewType {
    PAPER("paper"),
    ELECTRONIC("electronic"),
    UNKNOWN("unknown");

    private final String value;

    ViewType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ViewType fromValue(String value) {
        for (ViewType viewType : values()) {
            if (viewType.value.equalsIgnoreCase(value)) {
                return viewType;
            }
        }
        return UNKNOWN;
    }
}
