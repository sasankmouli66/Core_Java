package com.collections;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class ListCollections1 {

	public static void main(String[] args) {
		
		List<Integer> number = new LinkedList<>();
		number.add(69);
		number.add(25);
		number.add(32);
		number.add(89);
		number.add(12);
		
//		sublist is start and end point values 
		List<Integer> n = number.subList(1, 5);
		System.out.println(n);
		System.out.println("----------------");
		
//		remove the values in index
		number.remove(3);
		
		
		System.out.println(number);

		number.sort(Comparator.reverseOrder());
		System.out.println("----------------");
		System.out.println(number);
		System.out.println("----------------");
		number.sort(Comparator.naturalOrder());
		System.out.println(number);
		

	}

}
