package com.edushield.controller;

import com.edushield.model.*;
import com.edushield.repo.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.*;

record StudentRequest(String name,String rollNumber,String email,String phone,String department,String year,String password){}

@RestController @RequestMapping("/api/students") @CrossOrigin
public class StudentController {
    private final StudentRepository students; private final UserRepository users; private final PasswordEncoder encoder;
    public StudentController(StudentRepository students,UserRepository users,PasswordEncoder encoder){this.students=students;this.users=users;this.encoder=encoder;}
    @GetMapping @PreAuthorize("hasRole('ADMIN')") public List<Student> all(){return students.findAll();}
    @PostMapping @Transactional @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> create(@RequestBody StudentRequest r){
        String email=r.email().trim().toLowerCase();
        if(users.findByEmail(email).isPresent()) return ResponseEntity.badRequest().body(Map.of("message","Email is already registered"));
        User u=new User(); u.setName(r.name().trim()); u.setEmail(email); u.setPassword(encoder.encode(r.password())); u.setRole(User.Role.STUDENT);
        u=users.save(u);
        Student s=new Student(); s.setName(r.name().trim()); s.setRollNumber(r.rollNumber().trim()); s.setEmail(email); s.setPhone(r.phone()); s.setDepartment(r.department()); s.setYear(r.year()); s.setStatus("ACTIVE"); s.setUser(u);
        return ResponseEntity.ok(students.save(s));
    }
    @PutMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Student> update(@PathVariable Long id,@RequestBody StudentRequest r){return students.findById(id).map(s->{s.setName(r.name());s.setRollNumber(r.rollNumber());s.setEmail(r.email());s.setPhone(r.phone());s.setDepartment(r.department());s.setYear(r.year());return ResponseEntity.ok(students.save(s));}).orElse(ResponseEntity.notFound().build());}
    @DeleteMapping("/{id}") @PreAuthorize("hasRole('ADMIN')") public ResponseEntity<Void> delete(@PathVariable Long id){if(!students.existsById(id))return ResponseEntity.notFound().build();students.deleteById(id);return ResponseEntity.noContent().build();}
}
