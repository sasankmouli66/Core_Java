package com.collections;

import java.util.HashSet;
import java.util.Set;

public class HashSet1 {

	public static void main(String[] args) {
		
		Set<Integer> s = new HashSet<>();
		s.add(20); // 20 % 16 = 4
		s.add(40); // 40 % 16 = 8
		s.add(30); // 30 % 16 = 14
		s.add(500);// 500 % 16 = 
		s.add(60);
		s.add(70);
		s.add(80);
		s.add(36);
		s.add(29);
		s.add(96);
		s.add(63);
		
		System.out.println(s);
	}

}
