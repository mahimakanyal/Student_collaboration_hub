
package com.sch.studentcollaborationhub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class StudentCollaborationHubApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentCollaborationHubApplication.class, args);
    }
@EventListener(ApplicationReadyEvent.class)
public void openBrowser() {
    try {
        new ProcessBuilder(
            "cmd", "/c", "start", "",
            "http://localhost:8080"
        ).start();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
   
}
