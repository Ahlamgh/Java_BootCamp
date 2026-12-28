package com.store.capstone1.Service;

import com.store.capstone1.Model.Competitor;
import com.store.capstone1.Model.Merchant;
import com.store.capstone1.Model.MerchantStock;
import com.store.capstone1.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;


@Service
@RequiredArgsConstructor
public class MerchantStockService {

    ArrayList<MerchantStock> merchantStocks = new ArrayList<>();
    private final ProductService productService;
    private final MerchantService merchantService;

    //get:
    public ArrayList<MerchantStock> getAllMerchantStocks() {

        return merchantStocks;
    }

    //create:
    public int addMerchantStock(MerchantStock ms){
        if(productService.findProductById(ms.getProductId())== null){
            return 2; //product not exist
        }
        if(merchantService.findMerchantById(ms.getMerchantId())==null){
            return 1; //merchant not exist
        }
        if(ms.getStock() <= 10){
            return 3;
        }
        if(findMerchantByMerchntIdProductId(ms.getProductId(), ms.getMerchantId()) != null){
            return 4;
        }
        for(MerchantStock stock : merchantStocks){
            if(stock.getId().equalsIgnoreCase(ms.getId())){
                return 5;
            }
        }
        merchantStocks.add(ms);
        return 0; //added
    }

    //update:
    public int updateMerchantStock(String id, MerchantStock ms){
        if(productService.findProductById(ms.getProductId())== null){
            return 3; //product not exist
        }
        if(merchantService.findMerchantById(ms.getMerchantId())==null){
            return 2; //merchant not exist
        }

        MerchantStock existing = findMerchantByMerchntIdProductId(ms.getProductId(), ms.getMerchantId());
        if(existing != null && !existing.getId().equalsIgnoreCase(id)){
            return 4; //exist
        }

        for(int i =0; i< merchantStocks.size(); i++){
            if(merchantStocks.get(i).getId().equalsIgnoreCase(id)){
                ms.setId(merchantStocks.get(i).getId());
                merchantStocks.set(i,ms);
                return 0; //updated
            }
        }

        return 1; //not found
    }

    //delete:
    public boolean deleteMerchantStock(String id){
        for(MerchantStock ms: merchantStocks){
            if(ms.getId().equalsIgnoreCase(id)){
                merchantStocks.remove(ms);
                return true;
            }
        }
        return false;
    }

    //----------Extra-------
    public MerchantStock findMerchantByMerchntIdProductId(String productId, String merchantId){
        for(MerchantStock ms :merchantStocks){
            if(ms.getMerchantId().equalsIgnoreCase(merchantId) && ms.getProductId().equalsIgnoreCase(productId)){
                return ms;
            }
        }
        return null;
    }

    public int addStockByProductIdMerchantId(String productId, String merchantId, int stock){
        if(stock <=0){
            return 4;
        }
        if(productService.findProductById(productId)== null){
            return 3; //product not exist
        }
        if(merchantService.findMerchantById(merchantId)==null){
            return 2; //merchant not exist
        }
        MerchantStock mStock= findMerchantByMerchntIdProductId(productId,merchantId);
        if(mStock!= null){
            mStock.setStock(mStock.getStock() + stock);
            return 0;
        }

        return 1;

    }




    //----1)--------OverStockDiscount-This is for Merchant --------
    public int applyOverstockDiscount(String merchantId, String productId) {

        if (merchantService.findMerchantById(merchantId) == null) {
            return 0; // no merchant found
        }

        if (productService.findProductById(productId) == null) {
            return 1; //no product found
        }

        for (MerchantStock ms : merchantStocks) {
            if (ms.getMerchantId().equalsIgnoreCase(merchantId)
                    && ms.getProductId().equalsIgnoreCase(productId)) {

                if (ms.getStock() >= 200) {
                    ms.setDiscountPercentage(30);
                } else if (ms.getStock() >= 100) {
                    ms.setDiscountPercentage(20);
                } else if (ms.getStock() >= 50) {
                    ms.setDiscountPercentage(10);
                } else {
                    ms.setDiscountPercentage(0);
                    return 3;
                }
                return 4;
            }
        }
        return 2;
    }//end discount


    //----------------------
    public double calculateFinalPrice(MerchantStock ms){
        Product product = productService.findProductById(ms.getProductId());
        double price = product.getPrice();
        if(ms.getDiscountPercentage() == 0.0){
            return price;
        }
        double discount = price * ms.getDiscountPercentage() / 100;
        return price - discount;
    }

    public double calculateShipping(HashMap<String, Integer> order){
        double totalShipping = 0;
        for(String merchantId : order.keySet()){
            Merchant merchant = merchantService.findMerchantById(merchantId);
            totalShipping += merchant.getShippingFee();
        }
        return totalShipping;
    }
    //-------------5)competitivePricing--for Merchant----------------
    public HashMap<String, Object> competitivePriceAnalysis(String merchantId, String productId){

        //HashMap<String, Object> result = new HashMap<>();
        HashMap<String, Object> result = new LinkedHashMap<>();
        ArrayList<Competitor> cheaperCompetitors = new ArrayList<>();

        // Check merchant
        Merchant merchant = merchantService.findMerchantById(merchantId);
        if(merchant == null){
            result.put("message", "Merchant not found");
            return result;
        }
        // Check product
        Product product = productService.findProductById(productId);
        if(product == null){
            result.put("message", "Product not found");
            return result;
        }

        // Check merchant stock
        MerchantStock currentStock = findMerchantByMerchntIdProductId(productId, merchantId);
        if(currentStock == null){
            result.put("message", "Merchant stock not found");
            return result;
        }

        if(currentStock.getStock() <= 0){
            result.put("message", "Product out of stock");
            return result;
        }

        // Calculate current price including shipping
        double currentPrice = calculateFinalPrice(currentStock) + merchant.getShippingFee();
        currentPrice = Math.round(currentPrice * 100.0) / 100.0;

        // Find cheaper competitors
        for(MerchantStock ms : merchantStocks){
            if(ms.getProductId().equalsIgnoreCase(productId) && !ms.getMerchantId().equalsIgnoreCase(merchantId)
                    && ms.getStock() > 0){

                Merchant competitor = merchantService.findMerchantById(ms.getMerchantId());
                if(competitor == null){
                    continue;
                }

                double competitorPrice = calculateFinalPrice(ms) + competitor.getShippingFee();
                competitorPrice = Math.round(competitorPrice * 100.0) / 100.0;

                if(competitorPrice < currentPrice){
                    double difference = currentPrice - competitorPrice;
                    double percentage = (difference / currentPrice) * 100;
                    Competitor details = new Competitor(competitor.getName(), competitorPrice,
                            Math.round(difference * 100.0) / 100.0,
                            Math.round(percentage * 100.0) / 100.0);

                    cheaperCompetitors.add(details);
                }
            }
        }//end for

        // Return price analysis
        result.put("merchantName", merchant.getName());
        result.put("productName", product.getName());
        result.put("currentTotalPrice", currentPrice);
        result.put("cheaperCompetitors", cheaperCompetitors);//List
        return result;
    }


}
