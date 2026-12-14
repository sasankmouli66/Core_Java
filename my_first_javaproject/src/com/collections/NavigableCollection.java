package com.collections;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableCollection {

	public static void main(String[] args) {
		
		NavigableSet<Integer> sort = new TreeSet<>();
		sort.add(52);
		sort.add(63);
		sort.add(69);
		sort.add(20);
		sort.add(36);
		sort.add(29);
		
		System.out.println(sort);
		
		System.out.println(sort.ceiling(29));
		System.out.println(sort.floor(52));
		
		

	}

}
