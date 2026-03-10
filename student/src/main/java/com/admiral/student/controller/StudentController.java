package com.admiral.student.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.admiral.student.dto.StudentDTO;
import com.admiral.student.service.StudentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {
    Logger logger = LoggerFactory.getLogger(StudentController.class);

    @Autowired
    StudentService studentService;

    @GetMapping("/example")
    public String exampleGetAPI() {
        logger.info("Get all Student..");
        return "This is Get API...";
    }

    @GetMapping()
    public List<StudentDTO> getAllStudents() {
        logger.info("Get all Student..");
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDTO getStudent(@PathVariable Long id) throws Exception {
        logger.info("Get one Student..");
        return studentService.getStudent(id);
    }

    @PostMapping()
    public ResponseEntity<Long> addStudent(@Valid @RequestBody StudentDTO studentDto) throws Exception {
        logger.info("Adding Student...");
        Long id = studentService.addStudent(studentDto);
        ResponseEntity<Long> student = new ResponseEntity<Long>(id, HttpStatus.CREATED);
        logger.info("Student Added!");
        return student;
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@Valid @RequestBody StudentDTO studentDto, @PathVariable Long id)
            throws Exception {
        String response = studentService.updateStudent(studentDto, id);
        logger.info("Update Student.");
        return new ResponseEntity<String>(response, HttpStatus.ACCEPTED);
    }
}
