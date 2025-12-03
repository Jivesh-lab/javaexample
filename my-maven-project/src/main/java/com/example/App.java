package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello, Maven World!");
        
        // Calculate sum of numbers from 1 to 10
        int sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += i;
        }
        
        System.out.println("Sum of numbers from 1 to 10: " + sum);
        System.out.println("Average: " + (sum / 10.0));
    }
}
