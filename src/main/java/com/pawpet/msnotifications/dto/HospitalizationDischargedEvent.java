package com.pawpet.msnotifications.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HospitalizationDischargedEvent implements Serializable {
    private UUID hospitalizationId;
    private Long patientId;
    private String patientName;
    private String ownerEmail;
    private LocalDateTime dischargedAt;
    private String notes;
}
