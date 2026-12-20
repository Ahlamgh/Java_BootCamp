package com.store.lab5.Controller;

import com.store.lab5.Api.ApiResponse;
import com.store.lab5.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Student> getAllStudents(){
        return students;
    }

    @PostMapping("/add")
    public ApiResponse addStudent( @RequestBody Student student){
        students.add(student);
        return new ApiResponse("Student added Successfully");
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateStudent( @PathVariable String id, @RequestBody Student student){
        for(int i= 0; i< students.size(); i++){
            if(students.get(i).getId().equalsIgnoreCase(id)){
                students.set(i,student);
                return new ApiResponse(" Student updated Successfully");
            }
        }
        return new ApiResponse(" Student not found");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteStudent( @PathVariable String id){
        for(int i= 0; i< students.size(); i++){
            if(students.get(i).getId().equalsIgnoreCase(id)){
                students.remove(i);
                return new ApiResponse(" Student deleted Successfully");
            }
        }
        return new ApiResponse(" Student not found");
    }


    @GetMapping("/get-honors")
    public HashMap<String, ArrayList<String>> getHonors() {
        ArrayList<String> first = new ArrayList<>();
        ArrayList<String> second = new ArrayList<>();

        for (Student student : students) {
            if (student.getGpa() <= 5.0 && student.getGpa() >= 4.75 ) {

                first.add(student.getName());

            } else if (student.getGpa() <= 4.74 && student.getGpa() >= 4.25) {

                second.add(student.getName());

            }
        }
        HashMap<String, ArrayList<String>> result = new HashMap<>();
        result.put("First Class Honors", first);
        result.put("Second Class Honors", second);
        return result;
    }

    @GetMapping("/student-greater-average")
    public ArrayList<Student> getStudentsGpaGreaterAvg() {
        ArrayList<Student> aboveAvgStudents = new ArrayList<>();
        double sum = 0;
        double average ;
        if(!students.isEmpty()){
            for (Student s : students){
                sum += s.getGpa();
            }
            average =  sum / students.size();
            for( Student ss : students){
                if(ss.getGpa() > average)
                    aboveAvgStudents.add(ss);
            }
            return aboveAvgStudents;
        }

        return null;
    }




}