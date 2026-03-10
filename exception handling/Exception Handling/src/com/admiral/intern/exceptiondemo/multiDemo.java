package com.admiral.intern.exceptiondemo;

public class multiDemo {
    public static void main(String[] args) {
        try {
            method1();
        } catch (NullPointerException e) {
            System.out.println("Handled NullPointerException: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Handled ArithmeticException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Handled General Exception: " + e.getMessage());
        }
    }

    static void method1() {
        method2();
    }

    static void method2() {
        method3();
    }

    static void method3() {
        String str = null;
        System.out.println(str.length());

        int result = 10 / 0;    
        System.out.println(result);
    }
}
