package com.collections;

public class Agriculter implements Comparable<Agriculter>{

	int productId;
	String pName;
	String use;
	double price;
	
	
	
	@Override
	public String toString() {
		return "Aguriculter [productId=" + productId + ", pName=" + pName + ", use=" + use + ", price=" + price + "]";
	}

	public Agriculter(int productId, String pName, String use, double price) {
		super();
		this.productId = productId;
		this.pName = pName;
		this.use = use;
		this.price = price;
	}
	
	@Override
	public int compareTo(Agriculter o) {
//		if(this.price < o.price) {
//			return -1;
//		}
//		else if(this.price > o.price) {
//			return 1;
//		}
//		else {
//			return 0;
//		}
		
		return -this.pName.compareTo(o.pName);
		
	}

}
