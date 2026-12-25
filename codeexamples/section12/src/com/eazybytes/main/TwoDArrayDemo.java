package com.eazybytes.main;

import java.util.Arrays;

public class TwoDArrayDemo {
    public static void main(String[] args) {
        int totalStudents = 3;
        int totalSubjects = 6;
        String[][] studentMarks = new String[totalStudents][totalSubjects+1]; //store student's name & 6 subjects marks for 3 students in this array
        //to print 2d error use deeptostring method
        System.out.println(Arrays.deepToString(studentMarks));
        for(int i=0; i<studentMarks.length; i++){
            for(int j=0; j<studentMarks[i].length; j++){
                System.out.println(studentMarks[i][j]);
            }
        }
    }
}
