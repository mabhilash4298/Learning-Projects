package com.Learning.ds;

import java.util.Arrays;
import java.util.Comparator;

public class DS {

    public static String getSubstringByCharDiff(String input, int k) {
        if (input == null || input.length() <= 1) {
            return input; // If empty or single char, return as is
        }

        StringBuilder result = new StringBuilder();
        result.append(input.charAt(0)); // Start with first character

        for (int i = 1; i < input.length(); i++) {
            int diff = Math.abs(input.charAt(i) - input.charAt(i - 1));
            if (diff <= k) {
                result.append(input.charAt(i));
            } else {
                break; // Stop when diff exceeds k
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        String name="hackerrank";
        System.out.println(getSubstringByCharDiff(name,0));


//
//        int[] nums = {1, 6, 3, 8, 2, 9, 5, 10, 11, 23};
//Integer[] numsInteger=Arrays.stream(nums).boxed().toArray(Integer[]::new);
//        Arrays.sort(numsInteger,Comparator.reverseOrder());
//
//
////        for (int i = 0; i < numsInteger.length; i++) {
////            System.out.println(numsInteger[i]);
////        }
//
//        int linearSearchValue=linearSearchMethod(numsInteger,23);
//        System.out.println(linearSearchValue);
//
//        int binarySearchValue=binarySearchMethod(numsInteger,23);
//        System.out.println(binarySearchValue);
    }

    /*
    Linear Search Algorithm  which it will search element Linearly one by  one and give the result
    and Time complexity is  O(n) n is the no of Search.
     */
    public static int linearSearchMethod(Integer[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target) {
                return i+1;
            }


        }
        return -1;
    }


public static int binarySearchMethod(Integer[] array, int target){
        int leftIndex=0;
        int rightIndex=array.length-1;
        boolean sortOrderCheck=array[leftIndex]<array[rightIndex];
        while(leftIndex<=rightIndex){

            int midIndex=(leftIndex+rightIndex)/2;
            if(array[midIndex]==target) {
                return midIndex + 1;
            }
            /* for Ascending order check
            /
             */
                if (sortOrderCheck) {
                 if (array[midIndex] < target) {
                    leftIndex = midIndex + 1;
                } else if (array[midIndex] > target) {
                    rightIndex = midIndex - 1;

                }
                   /* for Descending order check
            /
             */
            }else{
                    if (array[midIndex] > target) {
                        leftIndex = midIndex + 1;
                    } else if (array[midIndex] < target) {
                        rightIndex = midIndex - 1;

                    }
                }

        }
        return -1;
}

}
