package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestAgriculter {

	public static void main(String[] args) {
		
		Agriculter s1 = new Agriculter(1, "Tractor", "Ploughing", 750000.0);
		Agriculter s2 = new Agriculter(2, "Seeds", "Crop Growing", 1500.0);
		Agriculter s3 = new Agriculter(3, "Fertilizer", "Soil Nutrition", 2500.0);
		Agriculter s4 = new Agriculter(4, "Pesticide", "Pest Control", 1200.0);
		Agriculter s5 = new Agriculter(5, "Water Pump", "Irrigation", 15000.0);
		Agriculter s6 = new Agriculter(6, "Sprayer", "Chemical Spraying", 3500.0);
		Agriculter s7 = new Agriculter(7, "Harvester", "Crop Harvesting", 950000.0);
		Agriculter s8 = new Agriculter(8, "Plough", "Soil Preparation", 12000.0);
		Agriculter s9 = new Agriculter(9, "Drip Irrigation", "Water Supply", 25000.0);
		Agriculter s10 = new Agriculter(10, "Cultivator", "Soil Cultivation", 45000.0);

		List<Agriculter> agri = new ArrayList<>();
		agri.add(s1);
		agri.add(s2);
		agri.add(s3);
		agri.add(s4);
		agri.add(s5);
		agri.add(s6);
		agri.add(s7);
		agri.add(s8);
		agri.add(s9);
		agri.add(s10);
		
		Collections.sort(agri);
		for(Agriculter a : agri) {
			System.out.println(a);
		}
	}
}
