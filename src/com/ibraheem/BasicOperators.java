package com.ibraheem;

import java.util.Scanner;

public class BasicOperators {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number:");
        int a = input.nextInt();

        System.out.print("Enter second number:");
        int b = input.nextInt();

        int Sum = a + b;
        int diff = a - b;
        int pro = a * b;
        int qui = a / b;
        int rem = a % b;

        System.out.println("Sum of " + a + " and " + b + " : " + Sum);
        System.out.println("Difference of " + a + " and " + b + " : " + diff);
        System.out.println("Product of " + a + " and " + b + " : " + pro);
        System.out.println("Quitent of " + a + " and " + b + " : " + qui);
        System.out.println("Remainder of " + a + " and " + b + " : " + rem);
        input.close();
    }
}
