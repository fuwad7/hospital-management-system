package com.hms.auth.dto;

import java.util.Set;

public record LoginResponse(

        String accessToken,
        String tokenType,
        Long userId,
        String fullName,
        String username,
        String email,
        Long branchId,
        Set<String> roles

) {}
