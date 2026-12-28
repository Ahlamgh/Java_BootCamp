package com.store.capstone1.Controllor;

import com.store.capstone1.Api.ApiResponse;
import com.store.capstone1.Model.MerchantStock;
import com.store.capstone1.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/merchant-stock")
@RequiredArgsConstructor
public class MerchantStockController {

    public final MerchantStockService merchantStockService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMerchantStock() {
        return ResponseEntity.status(200).body(merchantStockService.getAllMerchantStocks());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchantStock(@RequestBody @Valid MerchantStock ms, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int result = merchantStockService.addMerchantStock(ms);
        if(result == 5){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock ID already exists"));
        }else if(result == 4){
            return ResponseEntity.status(400).body(new ApiResponse("This merchant already has this product"));
        }else if(result == 3){
            return ResponseEntity.status(400).body(new ApiResponse("Stock must be greater than 10"));
        }else if(result ==2){
            return ResponseEntity.status(400).body(new ApiResponse("Product ID is not exist in products"));
        }else if(result ==1){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant ID does not exist"));
        }else{
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock added Successfully"));

        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @RequestBody @Valid MerchantStock ms,
                                                        Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        int result = merchantStockService.updateMerchantStock(id, ms);
        if(result == 4) {
            return ResponseEntity.status(400).body(new ApiResponse("This merchant already has this product"));
        }else if(result ==3){
            return ResponseEntity.status(400).body(new ApiResponse("Product ID is not exist in products"));
        }else if(result ==2){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant ID is not exist in categories"));
        }else if(result ==1){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant Stock not Found "));
        }else{
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock updated Successfully"));
        }

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id){
        if(merchantStockService.deleteMerchantStock(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant Stock deleted Successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not Found"));
        }
    }

    @PutMapping("/add-stock/{productId}/{merchantId}/{stock}")
    public ResponseEntity<?> addStockByProductIdMerchantId(@PathVariable String productId, @PathVariable String merchantId, @PathVariable int stock){
        int result = merchantStockService.addStockByProductIdMerchantId(productId,merchantId,stock);
        if(result == 4){
            return ResponseEntity.status(400).body(new ApiResponse("Additional stock quantity must be greater than zero"));
        }else if(result == 3){
            return ResponseEntity.status(400).body(new ApiResponse("Product ID is not exist in products"));
        }else if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant ID is not exist in categories"));
        } else if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("No stock record exists for this product and merchant"));
        }else{
            return ResponseEntity.status(200).body(new ApiResponse("Stock quantity increased successfully"));
        }
    }

    //applied discount for over stock for merchant uses
    @PutMapping("/overstock-discount/{merchantId}/{productId}")
    public ResponseEntity<?> applyOverstockDiscount(@PathVariable String merchantId, @PathVariable String productId) {
        int result = merchantStockService.applyOverstockDiscount(merchantId, productId);

        if (result == 0) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }else if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }else if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
        } else if (result == 3) {
            return ResponseEntity.status(400).body(new ApiResponse("Stock quantity is not eligible for discount"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Discount applied successfully"));
    }//end discount

    //competitivePricing-for Merchant
    @GetMapping("/competitive-price-analysis/{merchantId}/{productId}")
    public ResponseEntity<?> competitivePriceAnalysis(@PathVariable String merchantId, @PathVariable String productId){
        HashMap<String, Object> result = merchantStockService.competitivePriceAnalysis(merchantId, productId);
        if(result.containsKey("message")){
            return ResponseEntity.status(400).body(result);
        }
        return ResponseEntity.status(200).body(result);
    }


}
