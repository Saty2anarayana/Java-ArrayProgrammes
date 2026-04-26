package com.satya.arrays;

public class CopyArray {

	public static void main(String[] args) {
		int num[]= {10, 20, 30, 40, 50};
		int num2[]= new int[num.length];
		
		for(int i=0;i<num.length;i++) {
			num2[i]=num[i];
		}
		
		for(int i=0;i<num2.length;i++) {
			System.out.println(num2[i] +" ");
		}
	}

}
