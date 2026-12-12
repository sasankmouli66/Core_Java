package com.collections;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class ListCollections2 {

	public static void main(String[] args) {

		List<String> name = new LinkedList<>();
		name.add("Rajesh");
		name.add("Ramesh");
		name.add("Suresh");
		name.add("Mahesh");
		name.add("Naresh");
		name.add("Ganesh");
		name.add("Kiran");
		name.add("Srinivas");
		name.add("Venkatesh");
		name.add("Praveen");
		name.add("Ramesh");
//		name.add(1, "Mouli");
//		name.set(2, "Shashank");
		System.out.println(name);
		System.out.println("----------------------------");

		Iterator<String> itr = name.iterator();

		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println("----------------------------");
//		
//		Reverse order and Mirror image
		ListIterator<String> litr = name.listIterator();

		while (litr.hasNext()) {
			litr.next();
		}

		while (litr.hasPrevious()) {
			System.out.println(litr.previous());
		}
		

	}

}
