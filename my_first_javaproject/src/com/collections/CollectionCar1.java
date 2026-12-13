package com.collections;

import java.util.ArrayList;
import java.util.List;

public class CollectionCar1 {

	public static void main(String[] args) {
		
		CollectionCar c1 = new CollectionCar(1, "Suzuki", 200, 150000.0);
		CollectionCar c2 = new CollectionCar(2, "Hyundai", 180, 200000.0);
		CollectionCar c3 = new CollectionCar(3, "Honda", 190, 250000.0);
		CollectionCar c4 = new CollectionCar(4, "Toyota", 210, 300000.0);
		CollectionCar c5 = new CollectionCar(5, "Kia", 170, 180000.0);
		CollectionCar c6 = new CollectionCar(6, "Ford", 220, 350000.0);
		CollectionCar c7 = new CollectionCar(7, "BMW", 250, 500000.0);
		CollectionCar c8 = new CollectionCar(8, "Audi", 240, 550000.0);
		CollectionCar c9 = new CollectionCar(9, "Tesla", 260, 800000.0);
		CollectionCar c10 = new CollectionCar(10, "Mercedes", 245, 700000.0);
		
		List<CollectionCar> carList = new ArrayList<>();
		carList.add(c1);
		 carList.add(c2);
	     carList.add(c3);
	     carList.add(c4);
	     carList.add(c5);
	     carList.add(c6);
	     carList.add(c7);
	     carList.add(c8);
	     carList.add(c9);
	     carList.add(c10);
	     

	     for(CollectionCar car : carList) {
	    	 System.out.println(car);
	     }

	}

}
