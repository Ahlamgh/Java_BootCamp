package com.store.capstone1.Service;

import com.store.capstone1.Model.Merchant;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class MerchantService {

    ArrayList<Merchant> merchants = new ArrayList<>();

    //get:
    public ArrayList<Merchant> getAllMerchants() {
        return merchants;
    }
    //create:
    public boolean addMerchant(Merchant merchant){
        for(Merchant m: merchants){
            if(m.getId().equalsIgnoreCase(merchant.getId())){
                return false;
            }
        }
        merchants.add(merchant);
        return true;
    }
    //update:
    public boolean updateMerchant(String id, Merchant merchant){
        for(int i=0; i<merchants.size(); i++){
            if(merchants.get(i).getId().equalsIgnoreCase(id)){
                merchant.setId(merchants.get(i).getId());
                merchants.set(i, merchant);
                return true;
            }
        }
        return false;
    }
    //delete:
    public boolean deleteMerchant(String id){
        for(Merchant m : merchants){
            if(m.getId().equalsIgnoreCase(id)){
                merchants.remove(m);
                return true;
            }
        }
        return false;
    }

    //----------------extra-------------------
    public Merchant findMerchantById(String id){
        for(Merchant m: merchants){
            if(m.getId().equalsIgnoreCase(id)){
                return m;
            }
        }
        return null;
    }

}
