package com.store.validationlab53.Controller;

import com.store.validationlab53.Api.ApiResponse;
import com.store.validationlab53.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEvents() {
        return  ResponseEntity.status(200).body(events);
    }

    @PostMapping("/add")
    public ResponseEntity addEvent(@RequestBody@Valid Event event, Errors errors) {
        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        if (event.getEndDate().isBefore(event.getStartDate())) {
            return ResponseEntity.status(400).body("end date cannot be before start date");
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("Event added successfully"));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity updateEvent( @PathVariable String id, @RequestBody@Valid Event event, Errors errors){

        if(errors.hasErrors()){
            String message= errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }

        if (event.getEndDate().isBefore(event.getStartDate())) {
            return ResponseEntity.status(400).body(new ApiResponse("end date cannot be before start date"));
        }

        for(int i=0 ; i< events.size(); i++){
            if(events.get(i).getId().equalsIgnoreCase(id)){
                events.set(i,event);
                return ResponseEntity.status(200).body(new ApiResponse("Event updated successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity deleteEvent(@PathVariable String id){
        for(int i=0 ; i< events.size(); i++){
            if(events.get(i).getId().equalsIgnoreCase(id)){
                events.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Event deleted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }

    @PutMapping("/change-capacity/{id}/{capacity}")
    public ResponseEntity changeCapacity( @PathVariable String id, @PathVariable int capacity){

        if (capacity <= 0) {
            return ResponseEntity.status(400).body(new ApiResponse("capacity should be >0 zero"));
        }

        for(int i=0 ; i< events.size(); i++){
            if(events.get(i).getId().equalsIgnoreCase(id)){
                events.get(i).setCapacity(capacity);
                return ResponseEntity.status(200).body(
                        new ApiResponse("Event id: "+events.get(i).getId()+" updated its capacity successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }

    @GetMapping("/search-event-id/{id}")
    public  ResponseEntity getEventById(@PathVariable String id){
        for( Event e : events){
            if(e.getId().equalsIgnoreCase(id))
                return  ResponseEntity.status(200).body(e);
        }
        return  ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }




}
