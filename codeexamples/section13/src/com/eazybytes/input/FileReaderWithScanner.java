package com.eazybytes.input;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileReaderWithScanner {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("/Users/suhailmemon/Downloads/quotes.txt");
        Scanner sc = new Scanner(file);
        String line;
        while(sc.hasNextLine()){
            System.out.println(sc.nextLine());
        }
        sc.close();
    }
}
