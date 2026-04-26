package com.satya.arrays;

public class SecondMinimumElement {

	public static void main(String[] args) {
		int num[]= {2,5,22,45,65,68};
		
		int min = Integer.MAX_VALUE;
		int second=Integer.MAX_VALUE;
		
		for(int i=0; i<num.length;i++) {
			if(num[i]<min) {
				second=min;
				min=num[i];
//				second=min;
			}
			else if(num[i]>min && num[i]<second) {
				second=num[i];
			}
		}
		
		System.out.println("The second smallest element is :"+" "+second);

	}

}
