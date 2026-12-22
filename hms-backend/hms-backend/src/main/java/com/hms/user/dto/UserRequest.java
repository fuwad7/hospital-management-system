package com.hms.user.dto;

import java.util.Set;

public record UserRequest(
        Long branchId,
        String fullName,
        String username,
        String email,
        String password,
        Set<Long> roleIds
) {
}
