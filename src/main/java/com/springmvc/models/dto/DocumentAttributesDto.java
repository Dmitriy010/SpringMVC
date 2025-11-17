package com.springmvc.models.dto;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class DocumentAttributesDto {

    @NotEmpty
    private List<Integer> documentCategoryId = new ArrayList<>(Collections.singletonList(11));

    @NotNull
    private Integer documentGroupId = 125;

    @NotNull
    private Integer documentTypeId = 251;

    @NotNull
    private UUID ecmDocument;

    @NotBlank
    @Pattern(regexp = "\\d{4}")
    private String salePointTfuRef = "0000";

    @NotNull
    private ViewType viewType = ViewType.ELECTRONIC;

    @NotNull
    private ElectronicDocumentKind electronicDocumentKind = ElectronicDocumentKind.DIGITAL_VISUAL;

    @NotBlank
    private String documentNumber = "Б/Н";

    @NotBlank
    private String source = "CRCM";

    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssXXX")
    private OffsetDateTime effectiveDate;

    public DocumentAttributesDto() {
    }

    public List<Integer> getDocumentCategoryId() {
        return documentCategoryId;
    }

    public void setDocumentCategoryId(List<Integer> documentCategoryId) {
        this.documentCategoryId = documentCategoryId;
    }

    public Integer getDocumentGroupId() {
        return documentGroupId;
    }

    public void setDocumentGroupId(Integer documentGroupId) {
        this.documentGroupId = documentGroupId;
    }

    public Integer getDocumentTypeId() {
        return documentTypeId;
    }

    public void setDocumentTypeId(Integer documentTypeId) {
        this.documentTypeId = documentTypeId;
    }

    public UUID getEcmDocument() {
        return ecmDocument;
    }

    public void setEcmDocument(UUID ecmDocument) {
        this.ecmDocument = ecmDocument;
    }

    public String getSalePointTfuRef() {
        return salePointTfuRef;
    }

    public void setSalePointTfuRef(String salePointTfuRef) {
        this.salePointTfuRef = salePointTfuRef;
    }

    public ViewType getViewType() {
        return viewType;
    }

    public void setViewType(ViewType viewType) {
        this.viewType = viewType;
    }

    public ElectronicDocumentKind getElectronicDocumentKind() {
        return electronicDocumentKind;
    }

    public void setElectronicDocumentKind(ElectronicDocumentKind electronicDocumentKind) {
        this.electronicDocumentKind = electronicDocumentKind;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public OffsetDateTime getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(OffsetDateTime effectiveDate) {
        this.effectiveDate = effectiveDate;
    }
}
