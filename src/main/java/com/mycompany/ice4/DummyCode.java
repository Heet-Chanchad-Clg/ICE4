/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ice4;

import java.util.Scanner;

/**
 *
 * @author heetc
 */
public class DummyCode {
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        checkEvenOdd(num);
    }

    static void checkEvenOdd(int n) {
        if (n % 2 == 0)
            System.out.println(n + " is even");
        else
            System.out.println(n + " is odd");
    }
    
    static void checkPositiveNegative(int n) {
    if (n > 0)
        System.out.println("The number is positive");
    else if (n < 0)
        System.out.println("The number is negative");
    else
        System.out.println("The number is zero");
}

    
}
