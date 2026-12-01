package com.exception;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Filo_IoDeserialize {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		System.out.println("Main Method started !!");
		
		Employe e = new Employe();
		File f = new File("D:\\file\\prasad.ser");
		FileInputStream fis = new FileInputStream(f);
		ObjectInputStream ois = new ObjectInputStream(fis);
		Employe emp = (Employe) ois.readObject();
		
		System.out.println(emp.userName);
		System.out.println(emp.passWord);
	}

}
