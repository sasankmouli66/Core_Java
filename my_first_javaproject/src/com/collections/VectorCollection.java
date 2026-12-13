package com.collections;

import java.util.Enumeration;
import java.util.Vector;

public class VectorCollection {

	public static void main(String[] args) {
		
		Vector<Integer> l = new Vector<>();
		l.addElement(30);
		l.addElement(40);
		l.addElement(50);
		l.addElement(60);
		l.addElement(70);
		
		System.out.println(l);
		
		Enumeration<Integer> en = l.elements();
		
		System.out.println("-------------------");
		
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}
		
		System.out.println("-------------------");
		System.out.println(l.firstElement());
		
		System.out.println("-------------------");
		System.out.println(l.lastElement());
		
		System.out.println("-------------------");
		System.out.println(l.removeElement(50));
		
		System.out.println("-------------------");
		System.out.println(l.firstElement());
		
		System.out.println("-------------------");
		l.removeElementAt(3);
		System.out.println(l);
	}

}
