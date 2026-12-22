package com.hms.branch.dto;

import java.time.LocalDateTime;

public record BranchResponse(
        Long id,
        Long hospitalId,
        String hospitalName,
        String name,
        String code,
        String address,
        String phone,
        Boolean active,
        LocalDateTime createdAt
) {
}