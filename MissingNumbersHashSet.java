package com.satya.arrays;

import java.util.*;

public class MissingNumbersHashSet {
    public static void main(String[] args) {
//        int[] arr = {2, 3, 7, 4, 9};
//        int n = 10;
//
//        Set<Integer> set = new HashSet<>();
//        for (int num : arr) {
//            set.add(num);
//        }
//
//        System.out.print("Missing numbers are: ");
//        for (int i = 1; i <= n; i++) {
//            if (!set.contains(i)) {
//                System.out.println(i + " ");
//            }
//        } 
    	
    	
//    	int[] arr = {1, 3, 5, 6};
//    	int n = 6;
//
//    	boolean[] present = new boolean[n + 1];
//
//    	for(int num : arr){
//    	    present[num] = true;
//    	}
//
//    	System.out.print("Missing numbers: ");
//    	for(int i = 1; i <= n; i++){
//    	    if(!present[i]){
//    	        System.out.print(i + " ");
//    	    }
//    	}
    	
    	
    	
    	

    	        int[] arr = {1, 2, 4, 5, 6};
    	        int n = arr.length + 1; // Because one number is missing
    	        int totalSum = n * (n + 1) / 2;

    	        int sumArr = 0;
    	        for (int num : arr) {
    	            sumArr += num;
    	        }

    	        int missing = totalSum - sumArr;
    	        System.out.println("Missing number is: " + missing);
    	


    }
}

