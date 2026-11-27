
package com.exception;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class fileIORead {

    public static void main(String[] args) throws IOException {

        System.out.println("Main method Started !!!");
        File f = new File("D:\\file\\sai.txt");
        FileReader fr = new FileReader(f);
        int i = fr.read();
        while(i != -1) {
        	  System.out.print((char)i);
        	  i = fr.read();
        }
        fr.close();
    }
}

