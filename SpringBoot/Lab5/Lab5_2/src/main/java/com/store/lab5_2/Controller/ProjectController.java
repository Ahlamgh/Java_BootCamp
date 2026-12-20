package com.store.lab5_2.Controller;

import com.store.lab5_2.Api.ApiResponse;
import com.store.lab5_2.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {
    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Project> getProjects() {
        return projects;
    }

    @PostMapping("/add")
    public ApiResponse addProject( @RequestBody Project project){
        projects.add(project);
        return new ApiResponse("project added successfully");
    }

    @PutMapping("/update/{id}")
    public ApiResponse upadteProjects(@PathVariable String id, @RequestBody Project project) {
      for(int i = 0; i< projects.size(); i++){
          if(projects.get(i).getId().equalsIgnoreCase(id)){
              projects.set(i,project);
              return new ApiResponse("project updated successfully");
          }
      }
        return new ApiResponse("project not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deletedProjects(@PathVariable String id) {
        for(int i = 0; i< projects.size(); i++){
            if(projects.get(i).getId().equalsIgnoreCase(id)){
                projects.remove(i);
                return new ApiResponse("project deleted successfully");
            }
        }
        return new ApiResponse("project not found");
    }

    @PutMapping("/change-status/{id}/{status}")
    public ApiResponse changeStatusProject( @PathVariable String id, @PathVariable String status){
        for(int i=0; i<projects.size(); i++){
            if(projects.get(i).getId().equalsIgnoreCase(id)){
                projects.get(i).setStatus(status);
                return new ApiResponse("Project changed status successfully");
            }
        }
        return new ApiResponse("Project Not found");
    }

    @GetMapping("/search-title/{title}")
    public Project getProjectByTitle(@PathVariable String title){
        for(Project p : projects){
            if(p.getTitle().equalsIgnoreCase(title))
                return p;
        }
        return null;
    }

    @GetMapping("/projects-company/{nameCompany}")
    public ArrayList<Project> getProjectsByCompanyName(@PathVariable String nameCompany){
        ArrayList<Project> projectsCompany = new ArrayList<>();
        for(Project p : projects){
            if(p.getCompanyName().equalsIgnoreCase(nameCompany)){
                projectsCompany.add(p);
            }
        }
        return projectsCompany;
    }
}
