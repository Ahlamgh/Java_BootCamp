package com.store.capstone1.Model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.HashMap;

@Data
@AllArgsConstructor
public class SplitRequest {

    private String id;
    private String creatorId;
    private String productId;
    private String merchantId;
    private double totalPrice;
    private double splitPrice;
    private HashMap<String, String> responses;
    private String status;
    private String groupId;
}
