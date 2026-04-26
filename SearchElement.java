package com.satya.arrays;

public class SearchElement {

	public static void main(String[] args) {
		int num[]={10, 20, 30, 40, 50};
		int element=30;
		boolean status=false;
		
		for(int i=0;i<num.length;i++) {
			if(num[i]==element) {
				System.out.println("The element find at index :"+" "+i);
				status=true;
				
			}
		}
		if(!status) {
			System.out.println("The element is not found");
		}

	}

}
