package com.Learning.ds;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;
import java.util.concurrent.CopyOnWriteArrayList;

public class SortingDS {

    public static void main(String[] args) {

        Integer[] nums={3,7,1,9,2};




        bubbleSorting(nums);
       // System.out.println("=================");
        //selectionSort(nums);
        //insertionSort(nums);
//        System.out.println(Arrays.toString(nums));
//        quickSortMethod(nums,0,nums.length-1);
//        System.out.println(Arrays.toString(nums));
    }
/*
Bubble Sorting
 */
    public static void bubbleSorting(Integer[] nums){
        System.out.println(Arrays.toString(nums));
        int n=nums.length;
        while(n>0){
            for(int i=0;i<n-1;i++){
                if(nums[i]<nums[i+1]){
                    int temp=nums[i];
                    nums[i]=nums[i+1];
                    nums[i+1]=temp;
                }
            }
            n--;
        }

        System.out.println(Arrays.toString(nums));
    }
    /*
    Selection Sorting
     */

    public static void selectionSort(Integer[] nums){
        System.out.println(Arrays.toString(nums));
        int n=nums.length;
        int temp=0;
        int min=0;
        int minIndex=-1;
        for(int i=0;i<n;i++){
            minIndex=i;
            for(int j=i;j<n;j++){
               if(nums[minIndex]>nums[j]){
                   minIndex=j;
               }
            }
            temp=nums[minIndex];
           nums[minIndex]=nums[i];
           nums[i]=temp;
        }
        System.out.println(Arrays.toString(nums));
    }
    /*
    Insertion Sorting
     */

    public static void insertionSort(Integer[] nums){
        System.out.println(Arrays.toString(nums));
        int n=nums.length;

        int temp=0;
        for (int i=1;i<n;i++){
            temp=nums[i];
            int j=i-1;
            while(j>=0 && nums[j]>temp){
                nums[j+1]=nums[j];
                j--;

            }
            nums[j+1]=temp;
        }

        System.out.println(Arrays.toString(nums));

    }

    /*
    Quick Sort Search
     */
    public static void quickSortMethod(Integer[] nums,int low,int high){


        if(low<high){
            int pi=partition(nums,low,high);
            quickSortMethod(nums,low,pi-1);
            quickSortMethod(nums,pi+1,high);
        }



    }

    private static int partition(Integer[] nums, int low, int high) {
        int pivot=nums[high];
        int i=low-1;
        for(int j=low; j<high;j++){

          if(nums[j]<pivot) {
              i++;
              int temp = nums[i];
              nums[i] = nums[j];
              nums[j] = temp;

          }

        }
        int temp=nums[i+1];
        nums[i+1]=nums[high];
        nums[high]=temp;
    return i+1;
    }


}
