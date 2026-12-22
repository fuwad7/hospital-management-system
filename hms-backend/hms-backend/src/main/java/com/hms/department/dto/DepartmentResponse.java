
package com.hms.department.dto;

import java.time.LocalDateTime;

public record DepartmentResponse(
        Long id,
        Long branchId,
        String branchName,
        String name,
        String code,
        String description,
        Boolean active,
        LocalDateTime createdAt
) {
}