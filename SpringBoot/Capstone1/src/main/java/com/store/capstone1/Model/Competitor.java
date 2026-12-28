package com.store.capstone1.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Competitor {
    private String merchantName;
    private double totalPrice;
    private double priceDifference;
    private double differencePercentage;
}
