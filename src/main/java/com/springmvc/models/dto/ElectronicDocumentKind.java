package com.springmvc.models.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ElectronicDocumentKind {
    DIGITAL_COPY("digitalCopy"),
    DIGITAL_VISUAL("digitalVisual"),
    DIGITAL_DOCUMENT("digitalDocument"),
    UNKNOWN("unknown");

    private final String value;

    ElectronicDocumentKind(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ElectronicDocumentKind fromValue(String value) {
        for (ElectronicDocumentKind kind : values()) {
            if (kind.value.equalsIgnoreCase(value)) {
                return kind;
            }
        }
        return UNKNOWN;
    }
}
