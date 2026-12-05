package com.edushield.config;

import com.edushield.model.User;
import com.edushield.repo.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminBootstrap {
    @Bean ApplicationRunner provisionAdmin(UserRepository users,PasswordEncoder encoder,@Value("${app.admin-email}")String email,@Value("${app.admin-password}")String password){
        return args->{if(password==null||password.isBlank())return;users.findByEmail(email.trim().toLowerCase()).orElseGet(()->{User u=new User();u.setName("EduShield Administrator");u.setEmail(email.trim().toLowerCase());u.setPassword(encoder.encode(password));u.setRole(User.Role.ADMIN);return users.save(u);});};
    }
}
