package com.store.exercisesp3.Controller;

import com.store.exercisesp3.Api.ApiResponse;
import com.store.exercisesp3.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class TaskController {

    ArrayList<Task> tasks = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Task> getTasks(){
        return tasks;
    }

    @PostMapping("/add")
    public ApiResponse addTask( @RequestBody Task task){
        tasks.add(task);
        return new ApiResponse("Task added successfully");
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateTask(@PathVariable String id , @RequestBody Task task){
        for(int i =0; i< tasks.size() ; i++){
            if(tasks.get(i).getId().equalsIgnoreCase(id)){
                tasks.set(i,task);
                return new ApiResponse("Task updated successfully");
            }
        }
        return new ApiResponse("Task Not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteTask(@PathVariable String id){
        for(int i=0; i<tasks.size(); i++){
            if(tasks.get(i).getId().equalsIgnoreCase(id)){
                tasks.remove(i);
                return new ApiResponse("Task deleted successfully");
            }
        }
        return new ApiResponse("Task Not found");
    }

    @PutMapping("/change-status/{id}/{status}")
    public ApiResponse changeStatusTask( @PathVariable String id, @PathVariable String status){
        for(int i=0; i<tasks.size(); i++){
            if(tasks.get(i).getId().equalsIgnoreCase(id)){
                tasks.get(i).setStatus(status);
                return new ApiResponse("Task changed status successfully");
            }
        }
        return new ApiResponse("Task Not found");
    }

    @GetMapping("/search-title/{title}")
    public Task getTaskByTitle(@PathVariable String title){
        for(Task t : tasks){
            if(t.getTitle().equalsIgnoreCase(title))
                return t;
        }
        return null;
    }


}
