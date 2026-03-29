package com.test.jwt_auth;

import com.test.jwt_auth.entity.User;
import com.test.jwt_auth.reporsitory.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JwtAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(JwtAuthApplication.class, args);
	}

	@Bean
	CommandLineRunner init(UserRepository repo) {
		return args -> {

			if (repo.findByUsername("admin").isEmpty()) {
				repo.save(new User(null, "admin", "1234"));
			}

			if (repo.findByUsername("user").isEmpty()) {
				repo.save(new User(null, "user", "1234"));
			}
		};
	}
}