package com.store.lab7.Controller;

import com.store.lab7.Api.ApiResponse;
import com.store.lab7.Model.Course;
import com.store.lab7.Service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;

    //get:
    @GetMapping("/get")
    public ResponseEntity<?> getAllCourses(){
        return ResponseEntity.status(200).body(courseService.getAllCourses());
    }

    //add:
    @PostMapping("/add")
    public ResponseEntity<?> addCourse(@RequestBody @Valid Course course, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        int result = courseService.addCourse(course);
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("End date cannot be before start date"));
        }
        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Course already exists"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("Course added successfully"));
    }

    //update:
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable String id
            , @RequestBody @Valid Course course, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if(courseService.updateCourse(id,course)){
            return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Course not Found"));
        }
    }

    //delete:
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable String id){
        if(courseService.deleteCourse(id)){
            return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Course not Found"));
        }
    }

    //get courses that are not started yet and has capacity > 0:
    @GetMapping("/available-courses")
    public ResponseEntity getAvailableCourses() {

        if (courseService.getAvailableCourses().isEmpty()) {
            return ResponseEntity.status(400).body(new ApiResponse("No available courses found"));
        }

        return ResponseEntity.status(200).body(courseService.getAvailableCourses());
    }

    //change Assistant
    @PutMapping("/change-assistant/{id}/{assistantId}")
    public ResponseEntity changeAssistant(@PathVariable String id, @PathVariable String assistantId) {
        int result = courseService.changeAssistant(id, assistantId);
        if (result == 1) {
            return ResponseEntity.status(400).body(new ApiResponse("Assistant cannot be the course teacher"));
        }
        if (result == 2) {
            return ResponseEntity.status(400).body(new ApiResponse("Course has already ended"));
        }
        if (result == 3) {
            return ResponseEntity.status(400)
                    .body(new ApiResponse("Assistant is assigned to another course during the same period"));
        }
        if (result == 4) {
            return ResponseEntity.status(404).body(new ApiResponse("Course not found"));
        }

        return ResponseEntity.status(200).body(new ApiResponse("Assistant changed successfully"));
    }

    @GetMapping("/course-teacher/{teacherId}")
    public ResponseEntity getCoursesByTeacher(@PathVariable String teacherId) {
        if (courseService.getCoursesByTeacher(teacherId)==null) {
            return ResponseEntity.status(400).body(new ApiResponse("No courses found for this teacher"));
        }
        return ResponseEntity.status(200).body(courseService.getCoursesByTeacher(teacherId));
    }

    @GetMapping("/course-status/{id}")
    public ResponseEntity getCourseStatus(@PathVariable String id) {
        if (courseService.getCourseStatus(id) == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Course not found"));
        }
        return ResponseEntity.status(200).body(courseService.getCourseStatus(id));
    }

}
