package org.example.remoanalyzer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RemoAnalyzerApplication {

    public static void main(String[] args) {
        SpringApplication.run(RemoAnalyzerApplication.class, args);
        System.out.println("RemoAnalyzerApplication Started on port 9090");
    }

}

