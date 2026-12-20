package com.store.lab5_3.Controller;


import com.store.lab5_3.Api.ApiResponse;
import com.store.lab5_3.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {
    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Event> getEvents() {
        return events;
    }

    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event) {
        events.add(event);
        return new ApiResponse("Event added successfully");
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateEvent( @PathVariable String id, @RequestBody Event event){
        for(int i=0 ; i< events.size(); i++){
            if(events.get(i).getId().equalsIgnoreCase(id)){
                events.set(i,event);
                return new ApiResponse("Event updated successfully");
            }
        }
        return new ApiResponse("Event not found");

    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteEvent(@PathVariable String id){
        for(int i=0 ; i< events.size(); i++){
            if(events.get(i).getId().equalsIgnoreCase(id)){
                events.remove(i);
                return new ApiResponse("Event deleted successfully");
            }
        }
        return new ApiResponse("Event not found");
    }

    @PutMapping("/change-capacity/{id}/{capacity}")
    public ApiResponse changeCapacity( @PathVariable String id, @PathVariable int capacity){
        for(int i=0 ; i< events.size(); i++){
            if(events.get(i).getId().equalsIgnoreCase(id)){
                events.get(i).setCapacity(capacity);
                return new ApiResponse("Event id: "+events.get(i).getId()+" updated its capacity successfully");
            }
        }
        return new ApiResponse("Event not found");
    }

    @GetMapping("/search-event-id/{id}")
    public Event getEventById(@PathVariable String id){
        for( Event e : events){
            if(e.getId().equalsIgnoreCase(id))
                return e;
        }
        return null;
    }

}
