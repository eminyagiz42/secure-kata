package dev.secure.kata;

import com.ulisesbocchio.jasyptspringboot.annotation.EnableEncryptableProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableEncryptableProperties
public class SecureKataApplication {

    public static void main(String[] args) {
        SpringApplication.run(SecureKataApplication.class, args);
    }
}
