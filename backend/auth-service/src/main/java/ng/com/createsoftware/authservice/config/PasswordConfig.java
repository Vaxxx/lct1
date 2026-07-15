package ng.com.createsoftware.authservice.config;

import ng.com.createsoftware.authservice.entity.User;
import ng.com.createsoftware.authservice.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


//    @Bean
//    CommandLineRunner testPassword(
//            UserRepository userRepository,
//            PasswordEncoder passwordEncoder
//    ) {
//        return args -> {
//            User user = userRepository.findByEmail("admin@lct.org").orElseThrow();
//
//            System.out.println(
//                    passwordEncoder.matches(
//                            "V4kp0r1z3.com",
//                            user.getPassword()
//                    )
//            );
//        };
//    }
}