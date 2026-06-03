package employee_management.config;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import employee_management.entity.Role;
import employee_management.entity.User;
import employee_management.repository.RoleRepository;
import employee_management.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;

	@Override
	public void run(String... args) {

		Role adminRole = roleRepository.findByName("ADMIN")
				.orElseGet(() -> roleRepository.save(Role.builder().name("ADMIN").build()));

		if (userRepository.findByUsername("admin").isEmpty()) {

			User admin = User.builder().username("admin").password(passwordEncoder.encode("admin123")).enabled(true)
					.roles(Set.of(adminRole)).build();

			userRepository.save(admin);
		}
	}
}