package com.example.demo.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Required;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@RestController
@RequestMapping(path="api/student")

public class StudentController {

    private final StudentService studentService;
@Autowired
    public StudentController(StudentService studentService ){
        this.studentService=studentService;
    }

    @GetMapping
    public List<Student> getStudent() {
        return studentService.getStudent();
    }

    @PostMapping
    public  void saveStudent(@RequestBody Student student) {
        studentService.saveStudent(student);
    }
    @DeleteMapping(path = "{studentId}")
    public void deleteStudent(@PathVariable("studentId") Long id){
        studentService.deleteStudent(id);

    }
    @PutMapping(path = "{studentId}")
    public void updateStudentEmailName(@PathVariable("studentId") Long id,
                                       @RequestParam(required = false)String email,
                                       @RequestParam(required = false)String name){
        studentService.updateStudent(id,email,name);

    }


    }

