package com.store.capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MerchantStock {
    @NotEmpty(message = "Id can not be empty")
    private String id;

    @NotEmpty(message = "Product Id can not be empty")
    private String productId;

    @NotEmpty(message = "Merchant Id can not be empty")
    private String merchantId;

    @NotNull(message = "stock can not be null")
    @PositiveOrZero(message = "Stock quantity cannot be negative")
    private int stock = 10;

    private double discountPercentage = 0.0;


}
