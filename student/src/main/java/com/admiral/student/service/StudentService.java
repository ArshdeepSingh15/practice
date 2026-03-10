package com.admiral.student.service;

import com.admiral.student.dto.StudentDTO;
import com.admiral.student.entity.StudentEntity;
import com.admiral.student.repository.StudentRepository;
import com.admiral.student.utility.CustomExceptionHandler;
import com.admiral.student.utility.StudentAlreadyPresent;
import com.admiral.student.utility.StudentNotFound;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.validation.Valid;

@Service

public class StudentService {
    Logger logger= LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepository studentRepository;

    ModelMapper mapper= new ModelMapper();


    public List<StudentDTO> getAllStudents(){
        List<StudentDTO> sDto=new ArrayList<>();
        List<StudentEntity> studentEntities = studentRepository.findAll();
        for (StudentEntity s:studentEntities) {
            StudentDTO studentDto=mapper.map(s,StudentDTO.class);
            sDto.add(studentDto);
        }
        return sDto;
    }

    public StudentDTO getStudent(Long id) throws StudentNotFound, Exception{
        Optional<StudentEntity> studentEntity=studentRepository.findById(id);
        if(studentEntity.isEmpty()){
            throw new StudentNotFound("Student Not Found!!");
        }
        StudentDTO studentDto=mapper.map(studentEntity,StudentDTO.class);
        logger.info("Student : "+studentDto.getId());
        return studentDto;
    }

    public Long addStudent(StudentDTO studentDto) throws StudentAlreadyPresent ,Exception{
        StudentEntity studentEntity=mapper.map(studentDto,StudentEntity.class );
        Optional<StudentEntity> studentOptional=studentRepository.findByPassportNo(studentEntity.getPassportNo());
        if(!studentOptional.isEmpty()){
            throw new StudentAlreadyPresent("Student Already Present!!");
        }
        studentEntity=studentRepository.save(studentEntity);
        logger.info("Student : "+studentDto.getId()+" Added!!");
        return studentEntity.getId();
    }

    public String updateStudent(StudentDTO studentDto,Long id) throws StudentNotFound,Exception{
//        StudentEntity studentEntity=mapper.map(studentDto,StudentEntity.class );
        Optional<StudentEntity> studentOptional=studentRepository.findById(id);
        if(studentOptional.isEmpty()){
//            throw new Exception("Student Not Found!!");
            throw new StudentNotFound("Student Not Found!!");
        }
        StudentEntity studentEntity=mapper.map(studentDto,StudentEntity.class);
        studentEntity.setId(studentOptional.get().getId());
        studentRepository.save(studentEntity);
        logger.info("Student : "+studentDto.getId()+" Updated!!");
        return "Student Updated Successfully!! "+id;
    }
}
