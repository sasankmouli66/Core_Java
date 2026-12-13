package com.collections;

public class CollectionCar {

	int cId;
	String brand;
	int Hp;
	double price;
	
	
	
	@Override
	public String toString() {
		return "CollectionsCar [cId=" + cId + ", "
								+ "brand=" + brand + ", "
								+ "Hp=" + Hp + ", "
								+ "price=" + price + "]";
	}



	public CollectionCar(int cId, String brand, int hp, double price) {
		super();
		this.cId = cId;
		this.brand = brand;
		Hp = hp;
		this.price = price;
	} 
	
	

}

