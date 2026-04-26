package com.satya.collections;

import java.util.ArrayList;
import java.util.List;

public class AddingElements {

	public static void main(String[] args) {
	  List<Integer> numbers=new ArrayList<>();
	  numbers.add(93);
	  numbers.add(47);
	  numbers.add(29);
	  numbers.add(81);
	  numbers.add(89);
	  
	  for(int n:numbers) {
		  System.out.println(n);
	  }
	}

}
