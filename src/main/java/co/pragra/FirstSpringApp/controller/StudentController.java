package co.pragra.FirstSpringApp.controller;

import co.pragra.FirstSpringApp.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @GetMapping("/student1/{name}/{pass}")
    public String getStudentDetails(@PathVariable String name, @PathVariable String pass){
        // logic to accept user name and pass and then check the same in db whether
        // these credetainls exist and if they then login also error
       return  "Hi, my username is " +  name + " and my password is " + pass;
    }

    @GetMapping("/student2")
    public String getStudentDetail(@RequestBody String name ){
        return name;
    }




}
