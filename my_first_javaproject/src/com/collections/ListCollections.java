package com.collections;

import java.util.LinkedList;
import java.util.List;

public class ListCollections {

	public static void main(String[] args) {
		
		List<Integer> i = new LinkedList<>();
		i.add(20);
		i.add(60);
		i.add(70);
		i.add(10);
		i.add(2 ,80);
//		add the Elements 
		i.add(4 ,90);
//		set is to replace the values
		i.set(0, 120);
		
//		i.get(6);
		
		System.out.println(i);
		System.out.println("-----------");
//		
//		size of the Elements
		System.out.println(i.size());
		System.out.println("-----------");
		
//		get the signle element
		System.out.println(i.get(4));
		System.out.println("-----------");
		
		for(int j = 0;j < i.size();j++) {
			System.out.println(i.get(j));
		}
		

	}

}
