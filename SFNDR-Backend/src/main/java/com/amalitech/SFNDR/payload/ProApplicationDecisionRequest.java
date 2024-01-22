package com.amalitech.SFNDR.payload;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Payload representing the decision an admin takes after reviewing a pro application
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProApplicationDecisionRequest {
    private String providerUuid;
    private Boolean status;
}
