package com.admiral.intern.exceptiondemo;

public class uncheckedDemo {
    public static void main(String[] args) {
        try {
            method1();
        } catch (ArithmeticException e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }

    static void method1() {
        method2();
    }

    static void method2() {
        method3();
    }

    static void method3() {
        int result = 10 / 0; 
        System.out.println(result);
    }
}
