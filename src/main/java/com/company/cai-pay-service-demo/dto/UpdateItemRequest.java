package com.company.cai-pay-service-demo.dto;

import com.company.cai-pay-service-demo.model.ItemStatus;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Request body for updating an existing Item. All fields optional. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateItemRequest {

    @Size(max = 255, message = "Name must not exceed 255 characters")
    private String name;

    private String description;

    private ItemStatus status;
}
