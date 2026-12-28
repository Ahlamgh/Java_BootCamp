package com.store.capstone1.Service;

import com.store.capstone1.Model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {

    ArrayList<Category> categories = new ArrayList<>();

    //get:
    public ArrayList<Category> getAllCategories() {
        return categories;
    }
    //create:
    public boolean addCategory(Category category){
        for(Category c : categories){
            if( c.getId().equalsIgnoreCase(category.getId())){
                return false;
            }
        }
        categories.add(category);
        return true;
    }
    //update:
    public boolean updateCategory(String id, Category category){
        for(int i=0; i< categories.size() ; i++){
            if(categories.get(i).getId().equalsIgnoreCase(id)){
                category.setId(categories.get(i).getId());
                categories.set(i, category);
                return true;
            }
        }
        return false;
    }
    //delete:
    public boolean deleteCategory(String id){
        for(Category c: categories){
            if(c.getId().equalsIgnoreCase(id)){
                categories.remove(c);
                return true;
            }
        }
        return false;
    }
    //-------------extra-----------------
    public Category findCategoryById(String id){
        for (Category c: categories){
            if(c.getId().equalsIgnoreCase(id)){
                return c;
            }
        }
        return null;
    }
}
