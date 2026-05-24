package com.it211_ss08_01.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class StockRequest {

    @NotBlank(message = "SKU cannot be blank")
    private String sku;

    @Positive(message = "Quantity must be greater than 0")
    private Integer quantity;

}