package org.example.trimly;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class TrimlyApplication {

    public static void main(String[] args) {
        SpringApplication.run(TrimlyApplication.class, args);
    }

}
