package com.tsf.rentalsystem.dto.request.rent;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class TerminateRentRequest {
    @NotBlank private String reason;
    private LocalDate terminationDate;
}
