package com.collections;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedCollections {

	public static void main(String[] args) {
		
		SortedSet<Integer> sort = new TreeSet<>();
		sort.add(52);
		sort.add(63);
		sort.add(69);
		sort.add(20);
		sort.add(36);
		sort.add(29);
		
		System.out.println(sort.first());
		System.out.println(sort.last());
		System.out.println(sort.headSet(69));
		System.out.println(sort.tailSet(29));
		System.out.println(sort);
		
		

	}

}
