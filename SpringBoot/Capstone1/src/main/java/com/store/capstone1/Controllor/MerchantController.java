package com.store.capstone1.Controllor;

import com.store.capstone1.Api.ApiResponse;
import com.store.capstone1.Model.Merchant;
import com.store.capstone1.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant")
@RequiredArgsConstructor
public class MerchantController {
    public final MerchantService merchantService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMerchants(){
        return ResponseEntity.status(200).body(merchantService.getAllMerchants());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addMerchant(@RequestBody @Valid Merchant merchant, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(merchantService.addMerchant(merchant)){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant added Successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Merchant already exist"));
        }
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable String id, @RequestBody @Valid Merchant merchant
                                    , Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(merchantService.updateMerchant(id,merchant)){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant updated Successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not Found"));
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String id){
        if(merchantService.deleteMerchant(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Merchant updated Successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Merchant not Found"));
        }
    }

}
