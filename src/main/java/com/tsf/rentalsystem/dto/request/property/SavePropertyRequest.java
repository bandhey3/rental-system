package com.tsf.rentalsystem.dto.request.property;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SavePropertyRequest {
    @NotNull private Long propertyId;
}
