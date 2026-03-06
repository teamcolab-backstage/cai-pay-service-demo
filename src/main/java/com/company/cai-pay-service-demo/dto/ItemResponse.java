package com.company.cai-pay-service-demo.dto;

import com.company.cai-pay-service-demo.model.Item;
import com.company.cai-pay-service-demo.model.ItemStatus;
import lombok.Builder;
import lombok.Value;

import java.time.Instant;

/** Immutable response representation of an Item. */
@Value
@Builder
public class ItemResponse {

    String id;
    String name;
    String description;
    ItemStatus status;
    Instant createdAt;
    Instant updatedAt;

    /** Factory method — maps an Item domain entity to this response DTO. */
    public static ItemResponse from(Item item) {
        return ItemResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .description(item.getDescription())
                .status(item.getStatus())
                .createdAt(item.getCreatedAt())
                .updatedAt(item.getUpdatedAt())
                .build();
    }
}
