package com.practices.arrays;

import java.util.Scanner;

public class Level1_MultiplicationTable {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.err.println("Invalid number");
            System.exit(0);
        }

        int[] result = new int[10];

        for (int i = 0; i < result.length; i++) {
            result[i] = number * (i + 1);
        }

        for (int i = 0; i < result.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = " + result[i]);
        }

        input.close();
    }
}