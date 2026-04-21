package com.practices.arrays;

import java.util.Scanner;

public class Level1_VotingEligibility {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        

        int totalStudents = 10;
        int[] ages = new int[totalStudents];

        // Input
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();

            if (ages[i] < 0) {
                System.err.println("Invalid age entered.");
                System.exit(0);
            }
        }

        // Check voting eligibility
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] >= 18) {
                System.out.println("Age " + ages[i] + " can vote");
            } else {
                System.out.println("Age " + ages[i] + " cannot vote");
            }
        }

        input.close();
    }
}