package com.example.demo.Student;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.List;

@Configuration
public class StudentConfiguration {

    @Bean
    public CommandLineRunner commandLineRunner(StudentRepositary studentRepositary){
        return args -> {
            Student hana =new Student(
                    "hana",
                    "hanaalnuzha@gmail.com",
                    LocalDate.of(1996,3,12)

            );
            Student moe =new Student(
                    "Moe",
                    "moe@gmail.com",
                    LocalDate.of(1998,3,12)
            );
            studentRepositary.saveAll(List.of(hana,moe));
        };


    }
}
