package productapi.controller;

import org.springframework.web.bind.annotation.*;
import productapi.model.Student;
import productapi.exception.*;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public Student getStudent(@PathVariable int id){

        if(id <= 0){
            throw new InvalidInputException("Invalid student ID");
        }

        if(id != 1){
            throw new StudentNotFoundException("Student not found with ID " + id);
        }

        return new Student(1,"Surya Kasi Viswanadham","CSE-1");
    }
}