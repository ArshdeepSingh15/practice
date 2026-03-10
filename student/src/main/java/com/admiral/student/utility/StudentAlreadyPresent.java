package com.admiral.student.utility;

public class StudentAlreadyPresent extends Exception{

    public StudentAlreadyPresent(String message){
        super(message);
    }
}