package com.satya.arrays;

public class EvenOdd {

	public static void main(String[] args) {
		int num[]= {1,2,3,4,5,6,7,8,9,10,11};
		int even=0;
		int odd=0;
		for(int n:num) {
			
			if(n%2==0) {
				even++;
			}
			else {
				odd++;
			}
		}
		
		System.out.println(even);
		System.out.println(odd);
	}

}
