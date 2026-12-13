package com.collections;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ListCollections3 {

	public static void main(String[] args) {
		
//		Conncernent the elements 
		List<Integer> m = new CopyOnWriteArrayList<>();
		m.add(10);
		m.add(20);
		m.add(30);
		m.add(40);
		m.add(50);
		
		for(Integer s : m) {
			
			m.add(60);
		}
		
		System.out.println(m);
	}

}
