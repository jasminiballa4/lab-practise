package com.practices.arrays;

public class Level3_RandomArrayStats {

    public static int[] generate(int size) {
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = (int)(Math.random() * 9000) + 1000;
        }

        return arr;
    }

    public static void stats(int[] arr) {
        int min = arr[0], max = arr[0], sum = 0;

        for (int i : arr) {
            sum += i;
            if (i < min) min = i;
            if (i > max) max = i;
        }

        double avg = sum / (double) arr.length;

        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
        System.out.println("Avg: " + avg);
    }

    public static void main(String[] args) {

        int[] arr = generate(5);

        for (int i : arr)
            System.out.print(i + " ");

        System.out.println();

        stats(arr);
    }
}