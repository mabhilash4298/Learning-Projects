package com.Learning;

import java.util.HashSet;
import java.util.Set;

public class TestClass {

    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 5, 7, 8, 9};
        int target = 7;
        Set<Integer> seen = new HashSet<>();

        for (int num : arr) {
            int complement = target - num;
            if (seen.contains(complement)) {
                System.out.println("(" + num + ", " + complement + ")");
            }
            seen.add(num);
            System.out.println(seen);
        }
        System.out.println(seen);
    }




}
