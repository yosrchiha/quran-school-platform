package net.javaguides.springboot.controller;
import net.javaguides.springboot.model.students_coraan;
import net.javaguides.springboot.repository.StudentCorranRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students_coraan")
@CrossOrigin(origins = "*") // permet d’accéder à l’API depuis le front (React, Angular, etc.)
public class students_coraancontroller {

    @Autowired
    private StudentCorranRepository studentRepository;

    // 🟢 GET - Récupérer tous les étudiants
    @GetMapping("/students")
    public List<students_coraan> getAllStudents() {
        return studentRepository.findAll();
    }


}
