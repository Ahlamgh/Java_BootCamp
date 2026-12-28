package com.store.capstone1.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Purchase {

    private String id;
    private String userId;
    private String productId;
    private String merchantId;
    private double purchasePrice;
    private double paidAmount;
    private LocalDateTime purchaseDate;
    private boolean refunded;
    private String groupId;

}
