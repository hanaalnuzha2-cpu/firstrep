package com.example.demo.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    StudentRepositary studentRepositary;
    @Autowired
    public StudentService(StudentRepositary studentRepositary){
        this.studentRepositary=studentRepositary;
    }
    public List<Student> getStudent() {
        return studentRepositary.findAll();
    }

    public void saveStudent(Student student) {
        Optional<Student>  student1=studentRepositary.findStudentByEmail(student.getEmail());
        if (student1.isPresent())
            throw new IllegalStateException("you can't use this email");
        studentRepositary.save(student);

    }
    public void deleteStudent(Long id){
        Boolean exist=studentRepositary.existsById(id);
        if(!exist)
            throw new IllegalStateException("student with id " +id+"does  not exist");
        studentRepositary.deleteById(id);

    }
    @Transactional
    public void  updateStudent(Long id,String email,String name){
        Optional<Student> student=studentRepositary.findById(id);
        if(student.isEmpty())
            throw new IllegalStateException("student with id " +id+"does  not exist");
        if(email!=null && email.length()>0 && !email.equals(student.get().getEmail())) {
            Optional<Student>  student1=studentRepositary.findStudentByEmail(email);
            if (student1.isPresent())
                throw new IllegalStateException("you can't use this email");
            student.get().setEmail(email);
        }
        else
            throw new IllegalStateException("there is an error in the email");

        if(name!=null && name.length()>0 && !name.equals(student.get().getEmail()))
            student.get().setName(name);
        else
            throw new IllegalStateException("there is an error in the name");


    }

}
