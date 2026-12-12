package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Task {

	public static void main(String[] args) {
		
		Collection<String> c = new ArrayList<>();
		c.add("sai");
		c.add("shashank");
		c.add("prakash");
		c.add("venkat");
		c.add("kavya");
		c.add("swathi");
		c.add("sai");
		c.add("sai");
		c.add("prakash");
		
		for(String student : c) {
			System.out.println(student);
		}

	}

}
