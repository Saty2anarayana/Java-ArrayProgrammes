package com.satya.arrays;

public class RemoveDuplicatesManual {

	public static void main(String[] args) {
		int num[] = {1, 2,4, 3, 2, 4, 3,2, 5};
		
		for(int i=0;i<num.length;i++) {
			boolean isDuplicate=false;
			
			for(int j=0; j<i;j++) {
				if(num[i]==num[j]) {
					isDuplicate=true;
					break;
				}
			}
			if(!isDuplicate) {
				System.out.println(num[i]+" ");
			}
		}

	}

}
