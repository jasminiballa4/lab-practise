package com.practices.arrays;

import java.util.Scanner;

public class Level1_PositiveCheck {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int[] numbers = new int[5];

        // Input
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Check
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                if (numbers[i] % 2 == 0)
                    System.out.println(numbers[i] + " is Positive Even");
                else
                    System.out.println(numbers[i] + " is Positive Odd");
            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is Negative");
            } else {
                System.out.println("Zero");
            }
        }

        // Compare first and last
        if (numbers[0] == numbers[numbers.length - 1])
            System.out.println("First and Last are Equal");
        else if (numbers[0] > numbers[numbers.length - 1])
            System.out.println("First is Greater");
        else
            System.out.println("Last is Greater");

        input.close();
    }
}