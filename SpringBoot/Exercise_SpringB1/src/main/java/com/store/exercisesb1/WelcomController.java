package com.store.exercisesb1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomController {

    @GetMapping("/name")
    public String getName(){
        return "My name is .....";
    }

    @GetMapping("/age")
    public String getAge(){
        return "My Age is ....";
    }

    @GetMapping("check/status")
    public String getCheckStatus(){
        return "Everything OK ";
    }

    @GetMapping("/health")
    public String getHealth(){
        return"Server health is up and running";
    }

    @GetMapping("/names")
    public String[] getNames(){
        String [] names= {"Ahlam", "Reema", "Nasser"};
        return names;
    }



}
