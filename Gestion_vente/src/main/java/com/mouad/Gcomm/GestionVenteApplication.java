package com.mouad.Gcomm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
@EnableFeignClients(basePackages = "com.mouad.Gcomm.feign")
public class GestionVenteApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionVenteApplication.class, args);
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		String hash = encoder.encode("1234");
		System.out.println(hash+"                      h"); // Copiez cette sortie et utilisez-la dans la BDD
	}

}
