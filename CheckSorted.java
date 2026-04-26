package com.satya.arrays;

public class CheckSorted {

	public static void main(String[] args) {
		int num[]= {1,2,3,4,5,6,7};
		
		boolean status=true;
		
		for(int i=0;i<num.length-1;i++) {
			if(num[i]>num[i+1]) {
				status = false;
			}
		}
		if(status) {
			System.out.println("The Array is in sorted order");
		}
		else {
			System.out.println("The Array is not sorted order");
		}

	}

}
