package com.hms.user.dto;

import java.time.LocalDateTime;
import java.util.Set;

public record UserResponse(
        Long id,
        Long branchId,
        String branchName,
        String fullName,
        String username,
        String email,
        Boolean active,
        Set<String> roles,
        LocalDateTime createdAt
) {
}
