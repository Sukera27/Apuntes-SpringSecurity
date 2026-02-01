package com.example.Authentication.security.controller.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RefreshRequestDTO {
    /** El Refresh Token que se desea canjear por un nuevo Access Token. */
    String refreshToken;
}
