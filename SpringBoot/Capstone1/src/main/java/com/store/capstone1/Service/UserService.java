package com.store.capstone1.Service;

import com.store.capstone1.Model.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UserService {
    ArrayList<User> users = new ArrayList<>();
    ArrayList<Purchase> purchases = new ArrayList<>();
    private int groupCounter = 1;
    private int purchaseCounter = 1;

    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;
    //get:
    public ArrayList<User> getAllUsers() {
        return users;
    }

    //create:
    public boolean addUser(User user){
        for(User u : users){
            if(u.getId().equalsIgnoreCase(user.getId())){
                return false;
            }
        }
        users.add(user);
        return true;
    }

    //update:
    public boolean updateUser(String id, User user){
        for(int i=0; i< users.size(); i++){
            if(users.get(i).getId().equalsIgnoreCase(id)){
                user.setId(users.get(i).getId());
                users.set(i, user);
                return true;
            }
        }
        return false;
    }

    //delete:
    public boolean deleteUser(String id){
        for(User u : users){
            if(u.getId().equalsIgnoreCase(id)){
                users.remove(u);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Purchase> getPurchases() {
        return purchases;
    }

    //-------Extra--------

    public User findUserById(String userId){
        for(User u : users){
            if(u.getId().equalsIgnoreCase(userId)){
                return u;
            }
        }
        return null;
    }



    public int buyProduct(String userId, String productId, String merchantId){
        User user = findUserById(userId);
        if(user == null){
            return 6; //user not found
        }
        Product product = productService.findProductById(productId);
        if(product == null){
            return 5; //product not exist
        }
        if(merchantService.findMerchantById(merchantId)==null){
            return 4; //merchant not exist
        }
        MerchantStock ms = merchantStockService.findMerchantByMerchntIdProductId(productId,merchantId);
        if(ms == null){
            return 3;// there is no product in this merchant
        }
        if(ms.getStock()<=0){
            return 2; // this product ot of Stock in that merchant
        }
        //using overStockdiscount:
        double discount = (product.getPrice() * ms.getDiscountPercentage())/100;
        double finalPrice = product.getPrice() - discount;
        if(user.getBalance() < finalPrice){
            return 1; //no enough balance to buy this product
        }
        //when all condtions true:

        ms.setStock(ms.getStock()-1);
        user.setBalance(user.getBalance() - finalPrice);
        //add purchase b/f detect and discount drop
        String purchaseId = String.format("PUR%03d", purchaseCounter++);
        Purchase purchase = new Purchase(purchaseId, userId, productId, merchantId,
                finalPrice, finalPrice, LocalDateTime.now(), false, null);
        purchases.add(purchase);
        return 0;
    }

    //-------2)detecte-------------------:
    public int detectSuspiciousPurchase(String userId) {

        User user = findUserById(userId);
        if (user == null) {
            return 0;
        }
        int purchaseCount = 0;
        double totalSpent = 0;
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime startTime = now.minusMinutes(10);

        for (Purchase purchase : purchases) {
            if (purchase.getUserId().equalsIgnoreCase(userId) && !purchase.getPurchaseDate().isBefore(startTime)
                                    && !purchase.getPurchaseDate().isAfter(now)) {
                purchaseCount++;
                totalSpent += purchase.getPaidAmount();
            }
        }

        if (purchaseCount == 0) {
            return 1;
        }
        if (purchaseCount >= 5 && totalSpent >= 5000) {
            return 2;
        }
        if (purchaseCount >= 5) {
            return 3;
        }
        if (totalSpent >= 5000) {
            return 4;
        }

        return 5;
    }//end detect

    //------------3) spilt payment--------:
    public int splitPayment(String productId, String merchantId, ArrayList<String> userIds){
        // Check user list
        if(userIds == null || userIds.size() < 2){
            return 6;
        }
        // Remove duplicate IDs
        ArrayList<String> uniqUserIds = new ArrayList<>(new LinkedHashSet<>(userIds));
        if(uniqUserIds.size() < 2){
            return 6;
        }
        // Check product
        Product product = productService.findProductById(productId);
        if(product == null){
            return 5;
        }
        // Check merchant
        Merchant merchant = merchantService.findMerchantById(merchantId);
        if(merchant == null){
            return 4;
        }
        // Check merchant stock
        MerchantStock ms = merchantStockService.findMerchantByMerchntIdProductId(productId, merchantId);
        if(ms == null){
            return 3;
        }
        if(ms.getStock() <= 0){
            return 2;
        }
        // Calculate final price after discount
        double finalPrice = merchantStockService.calculateFinalPrice(ms);
        double splitPrice = finalPrice / uniqUserIds.size();

        ArrayList<User> participants = new ArrayList<>();
        // Validate all users before payment
        for(String userId : uniqUserIds){
            User user = findUserById(userId);
            if(user == null){
                return 7;
            }
            if(user.getBalance() < splitPrice){
                return 1;
            }
            participants.add(user);
        }

        // Create shared purchase information
        String groupId = String.format("G%03d", groupCounter++);
        LocalDateTime purchaseDate = LocalDateTime.now();

        // Deduct balance and save purchases
        for(User user : participants){
            user.setBalance(user.getBalance() - splitPrice);
            String purchaseId = String.format("PUR%03d", purchaseCounter++);
            Purchase purchase = new Purchase(purchaseId, user.getId(), productId, merchantId,
                                finalPrice, splitPrice, purchaseDate, false, groupId);
            purchases.add(purchase);
        }

        // Reduce stock only once
        ms.setStock(ms.getStock() - 1);
        return 0;
    }//end split

    //-----4)priceDropProtection-------------------------------------

    public int priceDropProtection(String userId, String purchaseId){
        User user = findUserById(userId);
        if(user == null){
            return 1; //user not found
        }
        for(Purchase p : purchases){
            if(p.getId().equalsIgnoreCase(purchaseId) && p.getUserId().equalsIgnoreCase(userId)){
                // Check if already refunded
                if(p.isRefunded()){
                    return 3;
                }
                // Check if more than 7 days
                if(p.getPurchaseDate().plusDays(7).isBefore(LocalDateTime.now())){
                    return 4;
                }
                //To Get new Discount in the same merchant
                MerchantStock ms = merchantStockService.findMerchantByMerchntIdProductId(p.getProductId(), p.getMerchantId());
                if(ms == null || productService.findProductById(p.getProductId()) == null
                                || merchantService.findMerchantById(p.getMerchantId()) == null){
                    return 5;
                }

                double oldPrice = p.getPurchasePrice();
                double newPrice = merchantStockService.calculateFinalPrice(ms);

                // Check if price decreased
                if(newPrice >= oldPrice){
                    return 6;
                }

                // Calculate refund
                double priceDropRate = (oldPrice - newPrice) / oldPrice;
                double refundAmount = p.getPaidAmount() * priceDropRate;
                refundAmount = Math.round(refundAmount * 100.0) / 100.0;
                if(refundAmount <= 0){
                    return 6;
                }
                // Return money to user
                user.setBalance(user.getBalance() + refundAmount);
                p.setRefunded(true);
                return 0;
            }
        }
        return 2;
    }
    //---------SharedPurchaseSummary--------------------
    public HashMap<String, Object> groupSummary(String groupId){

        HashMap<String, Object> result = new LinkedHashMap<>();
        HashMap<String, Double> participants = new HashMap<>();
        double totalPaid = 0;
        double totalPrice = 0;

        for(Purchase p : purchases){
            if(groupId.equalsIgnoreCase(p.getGroupId())){
                participants.put(p.getUserId(), p.getPaidAmount());
                totalPaid += p.getPaidAmount();
                totalPrice = p.getPurchasePrice();
            }
        }

        if(participants.isEmpty()){
            return null;
        }

        result.put("groupId", groupId);
        result.put("totalPrice", totalPrice);
        result.put("participantsCount", participants.size());
        result.put("participants", participants);
        result.put("totalPaid", Math.round(totalPaid * 100.0) / 100.0);

        return result;
    }

    //---------------------loyalCustomers-----------------------------
    public HashMap<String, Integer> loyalCustomers(String merchantId){

        if(merchantService.findMerchantById(merchantId) == null){
            return null;
        }
        HashMap<String, Integer> customers = new HashMap<>();

        for(Purchase p : purchases){
            if(p.getMerchantId().equalsIgnoreCase(merchantId)){
                String userId = p.getUserId();
                //count
                if(customers.containsKey(userId)){
                    int count = customers.get(userId);
                    customers.put(userId, count + 1);
                }else{
                    customers.put(userId, 1);
                }
            }
        }
        //remove id count < 3
        customers.values().removeIf(count -> count < 3);
        return customers;
    }
}
