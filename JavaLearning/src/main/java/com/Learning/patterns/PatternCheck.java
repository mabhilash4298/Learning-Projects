package com.Learning.patterns;

public class PatternCheck {

    public static void main(String[] args) {

        int n = 5;
        for (int j = 1; j <= 5; j++) {

            for (int k = 5; k > j; k--) {
                System.out.print(" ");

            }
            for (int k = j; k >= 1; k--) {
                System.out.print(k);
            }
            for (int k = 2; k <= j; k++) {
                System.out.print(k);
            }
            System.out.println();


        }

        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++");
        for (int j = 1; j <= n; j++) {

            for (int i = 1; i <= n + j - 1; i++) {
                if (i <= n - j) {
                    System.out.print(" ");
                } else {
                    int pos = i - (n - j);
                    int mid = j;
                    if (pos <= mid) {
                        System.out.print(mid - pos + 1); // decreasing
                    } else {
                        System.out.print(pos - mid + 1); // increasing
                    }
                }
            }
            System.out.println();
        }
    }
}
