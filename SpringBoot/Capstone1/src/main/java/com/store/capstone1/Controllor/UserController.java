package com.store.capstone1.Controllor;

import com.store.capstone1.Api.ApiResponse;
import com.store.capstone1.Model.SplitRequest;
import com.store.capstone1.Model.User;
import com.store.capstone1.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {
    public final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUserService() {
       return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(userService.addUser(user)){
            return ResponseEntity.status(200).body(new ApiResponse("User added Successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("User already exist"));

        }

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @RequestBody @Valid User user,Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(userService.updateUser(id,user)){
            return ResponseEntity.status(200).body(new ApiResponse("User updated Successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id){
        if(userService.deleteUser(id)){
            return ResponseEntity.status(200).body(new ApiResponse("User deleted Successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
    }

    @PutMapping("/buy-product/{userId}/{productId}/{merchantId}")
    public ResponseEntity<?> buyProduct(@PathVariable String userId, @PathVariable String productId,
                                        @PathVariable String merchantId){
        int result = userService.buyProduct(userId,productId,merchantId);
        if(result == 6){
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }else if (result == 5){
            return ResponseEntity.status(400).body(new ApiResponse("Product not exist"));
        }else if (result == 4){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not exist"));
        }else if (result == 3){
            return ResponseEntity.status(400).body(new ApiResponse("This merchant does not sell the selected product"));
        }else if (result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("This product is currently out of stock"));
        }else if (result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("Insufficient balance to purchase this product"));
        }else{
            return ResponseEntity.status(200).body(new ApiResponse("Product purchased successfully"));
        }


    }

    @GetMapping("/get-purchases")
    public ResponseEntity<?> getPurchases() {
        return ResponseEntity.status(200).body(userService.getPurchases());
    }

    //----------detect------:
    @GetMapping("/detect-suspicious/{userId}")
    public ResponseEntity<?> detectSuspiciousPurchase(@PathVariable String userId) {

        int result = userService.detectSuspiciousPurchase(userId);
        if (result == 0) {
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("No recent purchases"));
        }
        if (result == 2) {
            return ResponseEntity.status(200).body(new ApiResponse("High risk: frequent purchases and high spending"));
        }

        if (result == 3) {
            return ResponseEntity.status(200).body(new ApiResponse("Suspicious activity: too many purchases"));
        }

        if (result == 4) {
            return ResponseEntity.status(200).body(new ApiResponse("Suspicious activity: high spending"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Normal purchase activity"));
    }//end Detect--

    //-----------splitPayment-----------:
    //----------1)Split Payment Request-----------
    @PutMapping("/split-payment/{creatorId}/{productId}/{merchantId}")
    public ResponseEntity<?> splitPayment(@PathVariable String creatorId, @PathVariable String productId,
                                          @PathVariable String merchantId, @RequestBody ArrayList<String> userIds){

        int result = userService.splitPayment(creatorId, productId, merchantId, userIds);
        if(result == 7){
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        if(result == 6){
            return ResponseEntity.status(400).body(new ApiResponse("At least two users are required"));
        }
        if(result == 5){
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        if(result == 4){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        if(result == 3){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant stock not found"));
        }
        if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("Product out of stock"));
        }
        if(result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("Insufficient user balance"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Split payment request sent successfully"));
    }//end Request Split

    //--------2)GetPendingRequests-----------
    @GetMapping("/pending-requests/{userId}")
    public ResponseEntity<?> getPendingRequests(@PathVariable String userId){
        ArrayList<SplitRequest> result = userService.getPendingRequests(userId);
        if(result == null){
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        return ResponseEntity.status(200).body(result);
    }//end pending


    //----------3)RespondToSplitPayment------------------
    @PutMapping("/respond-split/{id}/{userId}/{response}")
    public ResponseEntity<?> respondToSplitPayment(@PathVariable String id, @PathVariable String userId,
                                                   @PathVariable String response){

        int result = userService.respondToSplitPayment(id, userId, response);
        if(result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("Request already closed"));
        }
        if(result == 3){
            return ResponseEntity.status(400).body(new ApiResponse("User is not a participant"));
        }
        if(result == 4){
            return ResponseEntity.status(400).body(new ApiResponse("User already responded"));
        }
        if(result == 5){
            return ResponseEntity.status(200).body(new ApiResponse("Split payment request rejected"));
        }
        if(result == 6){
            return ResponseEntity.status(400).body(new ApiResponse("Response must be accept or reject"));
        }
        if(result == 7){
            return ResponseEntity.status(200).body(new ApiResponse("You have accepted the request. We are waiting for the remaining participants to accept or reject it"));
        }
        if(result == 8){
            return ResponseEntity.status(400).body(new ApiResponse("Product not found"));
        }
        if(result == 9){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        if(result == 10){
            return ResponseEntity.status(400).body(new ApiResponse("Product not available"));
        }
        if(result == 11){
            return ResponseEntity.status(400).body(new ApiResponse("Product price has changed, Please create a new request"));
        }
        if(result == 12){
            return ResponseEntity.status(400).body(new ApiResponse("Insufficient user balance"));
        }
        if(result == 13){
            return ResponseEntity.status(400).body(new ApiResponse("Split request not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Split payment completed successfully"));
    }//end Responsed

    //--------priceDropProtection----------------------------------------
    @PutMapping("/price-drop-protection/{userId}/{purchaseId}")
    public ResponseEntity<?> priceDropProtection(@PathVariable String userId, @PathVariable String purchaseId){
        int result = userService.priceDropProtection(userId, purchaseId);
        if(result == 1){
            return ResponseEntity.status(400).body(new ApiResponse("User not found"));
        }
        if(result == 2){
            return ResponseEntity.status(400).body(new ApiResponse("Purchase not found"));
        }
        if(result == 3){
            return ResponseEntity.status(400).body(new ApiResponse("Already refunded"));
        }
        if(result == 4){
            return ResponseEntity.status(400).body(new ApiResponse("Refund period has expired"));
        }
        if(result == 5){
            return ResponseEntity.status(400).body(new ApiResponse("Product no longer available"));
        }
        if(result == 6){
            return ResponseEntity.status(400).body(new ApiResponse("No refundable price difference"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Price difference refunded successfully"));
    }///end priceDropProtection

    //----------SharedPurchaseSummary----------
    @GetMapping("/group-summary/{groupId}")
    public ResponseEntity<?> groupSummary(@PathVariable String groupId){
        HashMap<String, Object> result = userService.groupSummary(groupId);
        if(result == null){
            return ResponseEntity.status(400).body(new ApiResponse("Purchase group not found"));
        }
        return ResponseEntity.status(200).body(result);
    }
    //----------loyalCustomers--------
    @GetMapping("/loyal-customers/{merchantId}")
    public ResponseEntity<?> loyalCustomers(@PathVariable String merchantId){
        HashMap<String, Integer> result = userService.loyalCustomers(merchantId);
        if(result == null){
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not found"));
        }
        return ResponseEntity.status(200).body(result);
    }

}
