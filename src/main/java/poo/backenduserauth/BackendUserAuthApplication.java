package poo.backenduserauth;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import poo.backenduserauth.entities.User;
import poo.backenduserauth.enums.Role;
import poo.backenduserauth.repositories.UserRepository;

import java.util.stream.Stream;

@SpringBootApplication
public class BackendUserAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendUserAuthApplication.class, args);
	}
	@Bean
	CommandLineRunner start(UserRepository userRepository) {
		return args -> {
			Stream.of("Said","Rachid","Brahim","Hanane").forEach(name -> {
				User user = User.builder()
						.firstName(name)
						.lastName("lastname")
						.email(name+"@gmail.com")
						.password("password")
						.role(Math.random()>0.5? Role.ROLE_ADMIN : Role.ROLE_USER)
						.build();
				userRepository.save(user);
			});
		};
	}
}
