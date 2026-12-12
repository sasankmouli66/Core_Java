package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Collections3 {

	public static void main(String[] args) {

// Remove and Remove Collections the Elements ......
		Collection<Integer> n = new ArrayList<Integer>();
		n.add(10);
		n.add(20);
		n.add(30);
		n.add(40);
		n.add(50);
		n.add(60);
		
		Iterator<Integer> itr = n.iterator();
		
		while(itr.hasNext()) {
			Integer i = itr.next();
			if(i == 30) {
				itr.remove();
			}
		}
		
		System.out.println(n);
		
		Collection<Integer> n1 = new ArrayList<Integer>();
		n1.add(70);
		n1.add(80);
		n1.add(90);
		n1.add(100);
		n1.add(110);
		n1.add(120);

		System.out.println(n1);
		System.out.println("=============================");
		Collection<Integer> n2 = new ArrayList<Integer>();
		n2.addAll(n);
		n2.addAll(n1);
		n2.removeAll(n);
		
		for(Integer number : n2) {
			System.out.println(number);
		}
		

	}

	

}
