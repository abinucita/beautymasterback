package com.beauty.BeautyMaster;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.TimeZone;
@SpringBootApplication
public class BeautyMasterApplication {
    @PostConstruct
    public void init() {
        // 🌟 Fuerza a que toda la aplicación use la hora de tu región
        TimeZone.setDefault(TimeZone.getTimeZone("America/Bogota"));
    }
	public static void main(String[] args) {
		SpringApplication.run(BeautyMasterApplication.class, args);
	}
}