package com.store.capstone1.Service;

import com.store.capstone1.Model.Product;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class ProductService {

    ArrayList<Product> products = new ArrayList<>();
    private final CategoryService categoryService;

    //get:
    public ArrayList<Product> getAllProducts() {
        return products;
    }
    //create:
    public int addProduct(Product product){
        if(categoryService.findCategoryById(product.getCategoryId()) == null){
            return 1;
        }
        if(findProductById(product.getId()) != null){
            return 2;
        }
        products.add(product);
        return 0;
    }

    //update:
    public int updateProduct(String id, Product product){
        if(categoryService.findCategoryById(product.getCategoryId()) == null){
            return 2;
        }
        for(int i = 0; i < products.size(); i++){
            if(products.get(i).getId().equalsIgnoreCase(id)){
                product.setId(products.get(i).getId());
                products.set(i, product);
                return 0;
            }
        }
        return 1;
    }

    //delete:
    public boolean deleteProduct(String id){
        for(Product p : products){
            if(p.getId().equalsIgnoreCase(id)){
                products.remove(p);
                return true;
            }
        }
        return false;
    }
    //-------extra----------

    public Product findProductById(String id){
        for(Product p : products){
            if(p.getId().equalsIgnoreCase(id)){
                return p;
            }
        }
        return null;
    }

}
