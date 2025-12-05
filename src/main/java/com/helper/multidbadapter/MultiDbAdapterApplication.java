package com.helper.multidbadapter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
        exclude = {
                org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class,
                org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration.class
        }
)
public class MultiDbAdapterApplication {

    public static void main(String[] args) {
        SpringApplication.run(MultiDbAdapterApplication.class, args);
    }

}
