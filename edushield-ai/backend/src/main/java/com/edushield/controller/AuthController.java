package com.edushield.controller;

import com.edushield.model.User;
import com.edushield.repo.UserRepository;
import com.edushield.security.JwtService;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

record LoginRequest(String email,String password,String role){}

@RestController @RequestMapping("/api/auth") @CrossOrigin
public class AuthController {
    private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
    public AuthController(UserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request){
        User user=users.findByEmail(request.email().trim().toLowerCase()).orElse(null);
        if(user==null||!encoder.matches(request.password(),user.getPassword())||!user.isEnabled()) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message","Invalid email or password"));
        if(request.role()!=null&&!user.getRole().name().equalsIgnoreCase(request.role())) return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message","This account cannot access that portal"));
        return ResponseEntity.ok(Map.of("token",jwt.generate(user),"user",Map.of("id",user.getId(),"name",user.getName(),"email",user.getEmail(),"role",user.getRole().name())));
    }
}
