package com.store.lab7.Controller;

import com.store.lab7.Api.ApiResponse;
import com.store.lab7.Model.Materials;
import com.store.lab7.Service.MaterialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("api/v1/materials")
@RequiredArgsConstructor
public class MaterialsController {

    private final MaterialService materialsService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllMaterials(){
        return ResponseEntity.status(200).body(materialsService.getAllMaterials());
    }

    @PostMapping("/add")
    public ResponseEntity addMaterials(@RequestBody @Valid Materials material, Errors errors) {

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        int result = materialsService.addMaterials(material);
        if (result == 1) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse("Closing date cannot be before available date"));
        }
        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Material ID already exists"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Material added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity updateMaterials(@PathVariable String id,
                                          @RequestBody @Valid Materials material,Errors errors) {
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(materialsService.updateMaterial(id,material)){
            return ResponseEntity.status(200).body(new ApiResponse("Material updated successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Material not Found"));
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMaterial(@PathVariable String id){
        if(materialsService.deleteMaterial(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Material deleted successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Material not Found"));
        }
    }

    @GetMapping("/category/{category}")
    public ResponseEntity getMaterialsByCategory(@PathVariable String category) {
        ArrayList<Materials> result = materialsService.getMaterialsByCategory(category);
        if (result.size() == 0) {
            return ResponseEntity.status(400).body(new ApiResponse("No materials found in this category"));
        }
        return ResponseEntity.status(200).body(result);
    }

    @PutMapping("/extend-exam/{id}/{days}")
    public ResponseEntity extendExam(@PathVariable String id, @PathVariable int days) {
        int result = materialsService.extendExam(id, days);

        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("Days must be greater than zero"));
        }
        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Material is not an exam"));
        }
        if (result == 3) {
            return ResponseEntity.status(400).body(new ApiResponse("Exam has no closing date"));
        }
        if (result == 4) {
            return ResponseEntity.status(400).body(new ApiResponse("Exam is already closed"));
        }
        if (result == 5) {
            return ResponseEntity.status(400).body(new ApiResponse("Material not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Exam extended successfully"));
    }

    @GetMapping("/available-material-course/{courseId}")
    public ResponseEntity getAvailableMaterialsByCourse(@PathVariable String courseId) {

        if (materialsService.getAvailableMaterialsByCourse(courseId) == null) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse("No available materials found for this course"));
        }
        return ResponseEntity.status(200).body(materialsService.getAvailableMaterialsByCourse(courseId));
    }

    @GetMapping("/upcoming-course-exams/{courseId}")
    public ResponseEntity getUpcomingExams(@PathVariable String courseId) {

        if (materialsService.getUpcomingExams(courseId).isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No upcoming exams found for this course"));
        }
        return ResponseEntity.status(200).body(materialsService.getUpcomingExams(courseId));
    }


}
