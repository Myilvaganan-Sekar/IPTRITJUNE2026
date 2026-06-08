package com.basics;

public class Variables {
    int a;  //global or class or instance
    public static void main(String[] args) {
        int b; //local variable
        Variables var = new Variables();

        System.out.println("a: "+var.a); // default value will be fetched
        System.out.println("b : ");

        /* To store the data /information/literals
        Java is Strictly typed programming language -
        datatype variableName = data/information/literal;
         */

        /*
        Types of variable:
        1.Local Variable
        2.Global Variable or class or instance variable
         */

        /*
        1.Local Variable
           The variable which is declared and initialized inside the method
           It must be initialized before accessing it
           It is accessed or scope lies within the method
         */

        /*

        2.Global Variable:
          The variable present outside the method and inside the class
          It may be declared and accessed it
          It is accessed or scope lies throughout the class
                  */



    }
}
