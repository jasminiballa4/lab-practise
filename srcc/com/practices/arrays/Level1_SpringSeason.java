package com.practices.arrays;

import java.util.Scanner;

public class Level1_SpringSeason {

    public static boolean isSpring(int month, int day) {
        return (month == 3 && day >= 20) ||
               (month == 4 || month == 5) ||
               (month == 6 && day <= 20);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month: ");
        int m = sc.nextInt();

        System.out.print("Enter day: ");
        int d = sc.nextInt();

        if (isSpring(m, d))
            System.out.println("Spring Season");
        else
            System.out.println("Not Spring Season");

        sc.close();
    }
}