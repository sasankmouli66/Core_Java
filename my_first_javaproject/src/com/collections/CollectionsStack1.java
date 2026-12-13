package com.collections;

import java.util.Stack;

public class CollectionsStack1 {

	public static void main(String[] args) {
		
		Stack<String> s = new Stack<>();
		s.push("JAVA");
		s.push("MYSQL");
		s.push("SPRING");
		s.push("REACT");
		s.push("HTML");
		s.push("JAVA SCRIPT");
		
//		POP remove the last element 
		s.pop();
		
//		peek remove the top element
		s.peek();
		
		if(s.empty()) {
			System.out.println("Microservices");
		}
		else {
			System.out.println("Microservice + AI");
		}
		
		s.search("JAVA");
//		search the element to show index value
		System.out.println(s.search("JAVA"));

	}

}
