package com.exception;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employe implements Serializable{
	
	String userName = "Prasad";
	String passWord = "null";
	
}


public class Filo_IoSerialization {

	public static void main(String[] args) throws IOException {
		
		System.out.println("Main Method Started");
		
		Employe e = new Employe();
		File f = new File("D:\\file\\prasad.ser");
		FileOutputStream fos = new FileOutputStream(f);
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(e);
	}

}
