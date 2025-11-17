package com.springmvc.models.dto;

import javax.validation.Valid;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.util.List;

public class DoseTransRequestDto {

    @NotEmpty
    private List<Long> dossierRef;

    @NotNull
    @Valid
    private DocumentAttributesDto documentAttributes;

    @NotEmpty
    @Valid
    private List<SignatureDto> signature;

    public DoseTransRequestDto() {
    }

    public DoseTransRequestDto(List<Long> dossierRef,
                               DocumentAttributesDto documentAttributes,
                               List<SignatureDto> signature) {
        this.dossierRef = dossierRef;
        this.documentAttributes = documentAttributes;
        this.signature = signature;
    }

    public List<Long> getDossierRef() {
        return dossierRef;
    }

    public void setDossierRef(List<Long> dossierRef) {
        this.dossierRef = dossierRef;
    }

    public DocumentAttributesDto getDocumentAttributes() {
        return documentAttributes;
    }

    public void setDocumentAttributes(DocumentAttributesDto documentAttributes) {
        this.documentAttributes = documentAttributes;
    }

    public List<SignatureDto> getSignature() {
        return signature;
    }

    public void setSignature(List<SignatureDto> signature) {
        this.signature = signature;
    }
}
