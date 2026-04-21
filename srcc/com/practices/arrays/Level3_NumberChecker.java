package com.practices.arrays;

public class Level3_NumberChecker {

    public static int countDigits(int n) {
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static int sumDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static boolean isPalindrome(int n) {
        int rev = 0, temp = n;

        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }

        return n == rev;
    }

    public static boolean isPrime(int n) {
        if (n <= 1) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }

        return true;
    }

    public static void main(String[] args) {

        int n = 121;

        System.out.println("Digits: " + countDigits(n));
        System.out.println("Sum: " + sumDigits(n));
        System.out.println("Palindrome: " + isPalindrome(n));
        System.out.println("Prime: " + isPrime(n));
    }
}
