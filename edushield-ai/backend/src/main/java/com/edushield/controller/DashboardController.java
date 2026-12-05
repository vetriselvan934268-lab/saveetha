package com.edushield.controller;
import com.edushield.repo.StudentRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/dashboard") @CrossOrigin
public class DashboardController {
    private final StudentRepository students;
    public DashboardController(StudentRepository students){this.students=students;}
    @GetMapping("/admin") @PreAuthorize("hasRole('ADMIN')") public Map<String,Object> admin(){long total=students.count();return Map.of("totalStudents",total,"riskStudents",0,"attendance",0,"marks",0);}
}
