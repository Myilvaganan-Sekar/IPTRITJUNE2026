package com.basics;

import java.util.Scanner;

public class InputConcepts {

    public static void main(String[] args) {
        /* To get the input from user or console we can we the pre-defined class from java called "Scanner"

         */
         Scanner scan = new Scanner(System.in);
        System.out.println("Enter your age: ");
        int age = scan.nextInt();
        System.out.println("Entered age: "+age);
        if (age > 0 && age <= 15) {
            System.out.println("Entry fee is free");
        } else {
            System.out.println("Please pay the entry fee");
        }
    }
}
