package com.student.Student.exception;

public class StudentExistsException extends RuntimeException{
    public StudentExistsException(String message){
        super(message);
    }
}
