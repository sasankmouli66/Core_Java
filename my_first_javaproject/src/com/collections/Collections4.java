package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedList;

public class Collections4 {

	public static void main(String[] args) {
		
		Collection<String> fruits = new LinkedList<>();
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Mango");
		fruits.add("Orange");
		fruits.add("Grapes");

//		Object to access the data
		String[] collect = fruits.toArray(new String [2]);
		
		for(String fruit : collect) {
			System.out.println(fruit);
		}
//		System.out.println("-------------------------");
//		System.out.println(Arrays.toString(collect));
		
		
		Collection<String> vegetables = new LinkedList<>();
		vegetables.add("Carrot");
		vegetables.add("Potato");
		vegetables.add("Tomato");
		vegetables.add("Apple");
		vegetables.add("Cabbage");
		
//		RetainAll is to find Common Element
		vegetables.retainAll(fruits);
		
		System.out.println(vegetables);
		
		
		

	}

	

}
