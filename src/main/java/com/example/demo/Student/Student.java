package com.example.demo.Student;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.Period;

//to hibrnate
@Entity
@Table
public class Student {
    @Id
    //to specify the  name of id and how incremental will be
    @SequenceGenerator(
            name="student_generator",
            sequenceName ="student_sequence",
            allocationSize = 1

    )
    //to specify the type of generator that used in @SequenceGenerator
    @GeneratedValue(
         strategy = GenerationType.SEQUENCE,
            generator = "student_generator"
    )
    private long id ;
    private String name;
    private String email;
    private LocalDate dof;
    @Transient
    private Integer age;

    public Student() {
    }

    public Student(long id,
                   String name,
                   String email,
                   LocalDate dof
                   ) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.dof = dof;
    }

    public Student(String name,
                   String email,
                   LocalDate dof) {
        this.name = name;
        this.email = email;
        this.dof = dof;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDof() {
        return dof;
    }

    public void setDof(LocalDate dof) {
        this.dof = dof;
    }

    public Integer getAge() {
        return Period.between(this.dof,LocalDate.now()).getYears();
    }



    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", dof=" + dof +

                '}';
    }
}
