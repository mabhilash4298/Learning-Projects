package com.Learning.classes;

import java.util.Arrays;
import java.util.List;

public class MainClassTest {

    public static void main(String[] args) {

        int value=34;

        String binary=Integer.toBinaryString(value);
        System.out.println(binary);



//       List<Integer> l= Arrays.asList(1,2,4,5,1,5,6);
//        java.util.List numbers = new java.util.ArrayList();
//numbers=l;
//        System.out.println(numbers.get(0));
//       int[] ints=new int[l.size()];
//       for(int i=0;i<ints.length;i++){
//           ints[i]=l.get(i);
//       }
//
//        System.out.println(Arrays.binarySearch(ints,11));


//        String name="ABHILASH";
//        char[] namesArray=name.toCharArray();
//        int left=0;
//        int right=namesArray.length-1;
//        for(char c: namesArray){
//            System.out.print(c+" ");
//        }
//        int k=0;
//        while (left<right){
//            char temp=namesArray[right];
//            namesArray[right]=namesArray[left];
//            namesArray[left]=temp;
//            left++;
//            right--;
//            k++;
//        }
//
//
//        System.out.println(k);
//
//        System.out.println("++++++++++++++");
//        for(char c: namesArray){
//            System.out.print(c+" ");
//        }

    }
}
