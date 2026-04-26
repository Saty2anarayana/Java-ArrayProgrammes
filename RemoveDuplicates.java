package com.satya.collections;

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicates {

	public static void main(String[] args) {
		ArrayList<Integer>numbers=new ArrayList<>();
		numbers.add(9);
		numbers.add(4);
		numbers.add(2);
		numbers.add(8);
		numbers.add(8);
		numbers.add(2);
		numbers.add(7);
		
		System.out.println("Before Removing The Duplicates :"+numbers);
		
		List<Integer> unique=new ArrayList<>();
		for(int i=0;i<numbers.size();i++) {
			int current=numbers.get(i);
			boolean isDuplicate=false;
			
			for(int j=0;j<unique.size();j++) {
				if(current==unique.get(j)) {
					isDuplicate=true;
					break;
				}
			}
			if(!isDuplicate) {
				unique.add(current);
			}
		}
		
		System.out.println("After Removing The Duplicates :"+unique);

	}

}
