package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Collection1 {

    public static void main(String[] args) {

        Collection<Integer> a = new ArrayList<>();

        a.add(10);
        a.add(20);
        a.add(30);
        a.add(50);
        a.add(10);
        a.add(20);
        a.add(30);
        a.add(50);
        
        for(Integer b : a) {
        		System.out.println(b);
        }
        
       System.out.println("------------------------------");

        Collection<String> name = new ArrayList<>();
        
        name.add("Sai");
        name.add("Shashank");
        name.add("Prakash");
        name.add("Venkat");
        name.add("Sai");
        name.add("Shashank");
        name.add("Prakash");
        name.add("Venkat");
        for(String n : name) {
    		System.out.println(n);
    }
        System.out.println("------------------------------");
        Collection<String> girls = new ArrayList<>();
        girls.add("Kavya");
        girls.add("Sai");
        girls.add("devi");
        girls.add("Swathi");
        
        for(String g : girls) {
    		System.out.println(g);
    }
        System.out.println("------------------------------");
        Collection<String> student = new ArrayList<>();
        student.addAll(name);
        student.addAll(girls);
        
        for(String s : student) {
    		System.out.println(s);
    }
        System.out.println("------------------------------");
        System.out.println(name.contains("sai"));
        
        
    }
}