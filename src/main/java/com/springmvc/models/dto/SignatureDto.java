package com.springmvc.models.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;
import java.util.UUID;

public class SignatureDto {

    @NotNull
    private UUID signatureEcmDocument;

    @NotNull
    private SignatureTypeId signatureTypeId = SignatureTypeId.UNEP;

    @JsonProperty("isTechType")
    private boolean techType = true;

    public SignatureDto() {
    }

    public UUID getSignatureEcmDocument() {
        return signatureEcmDocument;
    }

    public void setSignatureEcmDocument(UUID signatureEcmDocument) {
        this.signatureEcmDocument = signatureEcmDocument;
    }

    public SignatureTypeId getSignatureTypeId() {
        return signatureTypeId;
    }

    public void setSignatureTypeId(SignatureTypeId signatureTypeId) {
        this.signatureTypeId = signatureTypeId;
    }

    @JsonProperty("isTechType")
    public boolean isTechType() {
        return techType;
    }

    public void setTechType(boolean techType) {
        this.techType = techType;
    }
}
