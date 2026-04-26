package com.satya.arrays;

public class MaxElementArray{
	public static void main(String[] args) {
		int num[]= {23,99,67,98,10};
		int max=num[0];
		for(int i=1;i<num.length;i++) {
			if(num[i]>max) {
				max=num[i];
			}
		}
		
		System.out.println(max);

	}

}
