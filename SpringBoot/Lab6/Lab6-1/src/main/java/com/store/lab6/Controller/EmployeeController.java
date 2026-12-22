package com.store.lab6.Controller;

import com.store.lab6.Api.ApiResponse;
import com.store.lab6.Model.Employee;
import jakarta.validation.Valid;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    ArrayList<Employee> employees  = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getAllEmployees() {

        return ResponseEntity.status(200).body(employees);
    }

    @PostMapping("/add")
    public ResponseEntity addEmployee(@RequestBody @Valid Employee employee,Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        // if employee exists do not add
        for (Employee e : employees) {
            if (e.getId().equalsIgnoreCase(employee.getId())) {
                return ResponseEntity.status(400).body(new ApiResponse("Employee ID already exists"));
            }
        }
        employee.setOnLeave(false);
        employees.add(employee);

        return ResponseEntity.status(200).body(new ApiResponse("Employee added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity updateEmployee(@PathVariable String id ,
                                         @RequestBody@Valid Employee employee, Errors errors){
        for(int i = 0; i< employees.size(); i++){
            if(employees.get(i).getId().equalsIgnoreCase(id)){
                employees.set(i,employee);
                return ResponseEntity.status(200).body(new ApiResponse("Employee updated Successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteEmployee( @PathVariable String id){

        for(int i = 0; i< employees.size(); i++){
            if(employees.get(i).getId().equalsIgnoreCase(id)){
                employees.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Employee deleted Successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee not found"));
    }

    @GetMapping("/employees-by-postion/{position}")
    public ResponseEntity getEmployeesByPosition(@PathVariable String position){

        ArrayList<Employee> employeesPosition = new ArrayList<>();

        if(position.equalsIgnoreCase("supervisor") ||
                position.equalsIgnoreCase("coordinator")){

            for(Employee e : employees){
                if(e.getPosition().equalsIgnoreCase(position)){
                    employeesPosition.add(e);
                }
            }
            return ResponseEntity.status(200).body(employeesPosition);
        }else{
            return ResponseEntity.status(400).body(new ApiResponse("Position must be supervisor or coordinator"));
        }
    }// end search by postion

    @GetMapping("/employees-by-range-age/{minAge}/{maxAge}")
    public ResponseEntity getEmployeesByAge(@PathVariable int minAge, @PathVariable int maxAge){

        ArrayList<Employee> employeesAge = new ArrayList<>();
        if(minAge<25 || maxAge<25){
            return ResponseEntity.status(400).body(new ApiResponse("min age and max age must be greater than 25"));
        }
        if(minAge >= maxAge){
            return ResponseEntity.status(400).body(new ApiResponse("max age must be greater than min age "));
        }
        for(Employee e: employees){
            if(e.getAge()>= minAge && e.getAge()<= maxAge){
                employeesAge.add(e);
            }
        }
        return ResponseEntity.status(200).body(employeesAge);

    }//end Age


    @PutMapping("apply-annual-leave/{id}")
    public ResponseEntity applyAnnualLeave(@PathVariable String id){
        for(int i = 0; i< employees.size();i++){
            if(employees.get(i).getId().equalsIgnoreCase(id)){
                if(!employees.get(i).isOnLeave()){
                    if(employees.get(i).getAnnualLeave()>= 1){
                            employees.get(i).setAnnualLeave(employees.get(i).getAnnualLeave()-1);
                            employees.get(i).setOnLeave(true);
                            return ResponseEntity.status(200).body(new ApiResponse("Employee on Leave now"));
                    }else{
                        return ResponseEntity.status(400).body(new ApiResponse("Employee does not have leave Remaining"));
                    }
                }else{
                    return ResponseEntity.status(400).body(new ApiResponse("Employee is already on leave"));
                }
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Employee is not exist"));
    }// end annual Leave

    @GetMapping("/employees-with-no-leave")
    public ResponseEntity getEmployeesNoAnnualLeave(){
        ArrayList<Employee> employeesNoLeave = new ArrayList<>();
        for(Employee e : employees){
            if(e.getAnnualLeave() == 0){
                employeesNoLeave.add(e);
            }
        }
        if(employees.isEmpty()){
            return ResponseEntity.status(400).body(new ApiResponse("there are no employees who have used all their annual leave"));
        }else{
            return ResponseEntity.status(200).body(employeesNoLeave);
        }
    }//end no annual

    @PutMapping("promote-employee/{idRequester}/{idEmployee}")
    public ResponseEntity promoteEmployee(@PathVariable String idRequester, @PathVariable String idEmployee){

        Employee requester = null;
        Employee employee = null;

        //find requester and employee

        for (Employee r : employees) {
            if (idRequester.equalsIgnoreCase(r.getId())) {
                requester = r;
            }
            if(r.getId().equalsIgnoreCase(idEmployee)){
                employee = r;
            }
            if(requester != null && employee != null){
                break;
            }
        }

        //check exists:
        if (requester == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Employee Requester not found"));
        }

        if (employee == null) {
            return ResponseEntity.status(400).body(new ApiResponse("Employee who will promoted not found"));
        }

        //Check postion for requester
        if (!requester.getPosition().equalsIgnoreCase("supervisor")) {
            return ResponseEntity.status(400).body(new ApiResponse("Only supervisors can promote employees"));
        }

        // check if already promoted
        if (employee.getPosition().equalsIgnoreCase("supervisor")) {
            return ResponseEntity.status(400).body(new ApiResponse("Employee is already a supervisor"));
        }
        //check Employee criteria:
        if (employee.getAge() < 30) {
            return ResponseEntity.status(400).body(new ApiResponse("Employee must be at least 30 years old"));
        }

        if (employee.isOnLeave()) {
            return ResponseEntity.status(400).body(new ApiResponse("Employee is currently on leave"));
        }
        //Promot
        employee.setPosition("supervisor");
        return ResponseEntity.status(200).body(new ApiResponse("Employee promoted successfully"));

    }//promote



}
