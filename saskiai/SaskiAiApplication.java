package com.yupi.saskiai;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
//@SpringBootApplication
public class SaskiAiApplication {

    public static void main(String[] args) {
        SpringApplication.run(SaskiAiApplication.class, args);
    }

}
