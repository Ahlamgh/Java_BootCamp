package com.store.exercisesb4.Controller;

import com.store.exercisesb4.Api.ApiResponse;
import com.store.exercisesb4.Model.Customer;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    ArrayList<Customer> customers = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Customer> getCustomers(){
        return customers;
    }

    @PostMapping("/add")
    public ApiResponse addCustomer(@RequestBody Customer customer){
        customers.add(customer);
        return new ApiResponse("Customer added Successfuly");
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateCustomer( @PathVariable String id, @RequestBody Customer customer){

        for( int i=0; i< customers.size(); i++){
            if(customers.get(i).getId().equalsIgnoreCase(id)){
                customers.set(i,customer);
                return new ApiResponse("Customer updated Successfully");
            }
        }
        return new ApiResponse("Customer not Found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteCustomer( @PathVariable String id , @RequestBody Customer customer){
        for( int i=0; i< customers.size(); i++){
            if(customers.get(i).getId().equalsIgnoreCase(id)){
                customers.remove(i);
                return new ApiResponse("Customer deleted Successfully");
            }
        }
        return new ApiResponse("Customer not Found");
    }

    @PutMapping("/deposit/{id}/{amount}")
    public ApiResponse depositBalance(@PathVariable String id, @PathVariable double amount){
        for( Customer c : customers){
            if(c.getId().equalsIgnoreCase(id)){
                if(amount >0){
                    c.setBalance(c.getBalance()+amount);
                    return new ApiResponse("Deposit successful .. New Balance is "+ c.getBalance());
                }else{
                    return new ApiResponse(" amount must be >0");
                }
            }
        }
        return new ApiResponse("Customer Not Found");
    }

    @PutMapping("/withdraw/{id}/{amount}")
    public ApiResponse withdrawBalance(@PathVariable String id, @PathVariable double amount){
        for( Customer c : customers){
            if(c.getId().equalsIgnoreCase(id)){
                if(amount >0){
                    if (c.getBalance() < amount) {
                        return new ApiResponse("Insufficient balance");
                    }
                    c.setBalance(c.getBalance()- amount);
                    return new ApiResponse("Withdrawal successful..New Balance is "+ c.getBalance());
                }else{
                    return new ApiResponse(" amount must be >0");
                }
            }
        }
        return new ApiResponse("Customer Not Found");
    }




}
