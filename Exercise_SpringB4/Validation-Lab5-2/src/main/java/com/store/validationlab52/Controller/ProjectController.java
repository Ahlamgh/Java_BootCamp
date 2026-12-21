package com.store.validationlab52.Controller;

import com.store.validationlab52.Api.ApiResponse;
import com.store.validationlab52.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getProjects() {
        return ResponseEntity.status(200).body(projects);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProject(@RequestBody@Valid Project project, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(!project.getStatus().equalsIgnoreCase("not started")){
            return ResponseEntity.status(400).body(
                    new ApiResponse(" the status of a new project should be not started"));
        }
        projects.add(project);
        return  ResponseEntity.status(200).body(new ApiResponse("project added Successfully"));
    }

    @PutMapping("update/{id}")
    public ResponseEntity updatePrject( @PathVariable String id, @RequestBody@Valid Project project, Errors error){

        if(error.hasErrors()){
            String message = error.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        for(int i = 0; i< projects.size(); i++){
            if(projects.get(i).getId().equalsIgnoreCase(id)){
                projects.set(i,project);
                return ResponseEntity.status(200).body(new ApiResponse("project updated successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deletedProject(@PathVariable String id) {
        for(int i = 0; i< projects.size(); i++){
            if(projects.get(i).getId().equalsIgnoreCase(id)){
                projects.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("project deleted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project not found"));
    }

    @PutMapping("/change-status/{id}")
    public ResponseEntity changeStatusProject( @PathVariable String id){
        for(int i=0; i<projects.size(); i++){
            if(projects.get(i).getId().equalsIgnoreCase(id)){

                if(projects.get(i).getStatus().equalsIgnoreCase("not Started")){
                    projects.get(i).setStatus("in progress");
                    return ResponseEntity.status(200).body(new ApiResponse("the status changed to in progress successfully"));
                }else if(projects.get(i).getStatus().equalsIgnoreCase("in progress")) {
                    projects.get(i).setStatus("completed");
                    return ResponseEntity.status(200).body(new ApiResponse("the status changed to completed successfully"));
                }else{
                    return ResponseEntity.status(200).body(new ApiResponse("the status project already completed"));
                }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Project Not found"));
    }

    @GetMapping("/search-title/{title}")
    public ResponseEntity getProjectByTitle(@PathVariable String title){
        for(Project p : projects){
            if(p.getTitle().equalsIgnoreCase(title))
                return ResponseEntity.status(200).body(p);
        }
        return ResponseEntity.status(400).body(new ApiResponse("project not found"));
    }

    @GetMapping("/projects-company/{nameCompany}")
    public ResponseEntity getProjectsByCompanyName(@PathVariable String nameCompany){
        ArrayList<Project> projectsCompany = new ArrayList<>();
        for(Project p : projects){
            if(p.getCompanyName().equalsIgnoreCase(nameCompany)){
                projectsCompany.add(p);
            }
        }
        if(!projectsCompany.isEmpty()){
            return ResponseEntity.status(200).body(projectsCompany);
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("there is no project with this company"));
        }
    }


}
