package com.lumen.spending.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter@Setter@Builder
public class SpendingResponse {
    private Integer id;
    private Double amount;
    private String description;
    private SpendingResponse spendingResponse;
}
