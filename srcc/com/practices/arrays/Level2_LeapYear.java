package com.practices.arrays;

import java.util.Scanner;

public class Level2_LeapYear {

    public static boolean isLeap(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year: ");
        int y = sc.nextInt();

        if (isLeap(y))
            System.out.println("Leap Year");
        else
            System.out.println("Not Leap Year");

        sc.close();
    }
}