package com.admiral.intern.exceptiondemo;

public class customDemo {
    public static void main(String[] args) {
        try {
            method1(15);
        } catch (InvalidAgeException e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }

    static void method1(int age) throws InvalidAgeException {
        method2(age);
    }

    static void method2(int age) throws InvalidAgeException {
        method3(age);
    }

    static void method3(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above");
        } else {
            System.out.println("Valid age: " + age);
        }
    }
}
