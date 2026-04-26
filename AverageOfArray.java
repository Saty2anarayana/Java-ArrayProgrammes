 package com.satya.arrays;

public class AverageOfArray {

	public static void main(String[] args) {
		int num[]= {2,3,4,5,6,7,8,9,};
		int len=num.length;
		int sum=0;
		for(int i=0;i<num.length;i++) {
			sum=sum+num[i];
		}
		int average=sum/len;
		System.out.println(average);
		
	}

}
