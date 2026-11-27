package com.exception;

import java.io.File;
import java.io.IOException;

public class file_IoException {

//	checked Exception 
	public static void main(String[] args) {
		
		System.out.println("main method started !!");
		
		File f = new File("D:\\file\\sai.txt");
		
		try {
			boolean status = f.createNewFile();
			
			if(status)
				System.out.println("File saved sucessfully ");
			
			else
				System.out.println("Somewent wrong");
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		System.out.println("main method end !!");
	}

}
