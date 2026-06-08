package com.basics;

import java.sql.SQLOutput;

public class NonPrimitive {
    /*Non primitive datatype:
      It is used to store more than one data in a single variableName
      It is reference based
      Ex: Array and String
     */
    public static void main(String[] args) {
        NonPrimitive npm = new NonPrimitive();
        npm.literalFormOfArray();


        System.out.println("*******************************************");
        /* Array:
          It is a non-primitive datatype
          It is used to store more than  one value in a single variable name
          It is index based [0 to length or size -1]
          It supports homogenous datatype
          It is fixed in size

          Types of Array:
          1.One Dimensional Array [Literal Form and Non -Literal]
          2.Two Dimensional Array [Literal Form and Non -Literal]
         */

         /* 1.One Dimensional Array [Non -Literal form]
            Syntax:
            datatype[] variableName = new datatype[size]; // declaration
            or
            datatype variableName[] = new datatype[size];

            variableName[index] = data; //assignment

            Accessing
            System.out.println(variableName[index]);
          */

        int arr[] = new int[5]; //index = 0 to 4 [20 byte]
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;

        System.out.println("position 2: "+arr[2]);
        // pre-defined variable from Array called -length
        System.out.println(arr.length);

        for(int a = 0; a<arr.length;a++){
            System.out.println("value stored at position "+ a +" : "+arr[a]);
        }

        //for each
        System.out.println("************* for each *****************");
        /*
        for(datatype refname:currentRefName){
        System.out.println((refname);
        }
         */
        for(int b:arr){
            System.out.println(b);
        }
    }


    public void literalFormOfArray(){
        /* 1.One Dimensional Array [Literal form]
         Syntax:
        datatype[] refName = {data1,data2,data3 etc...,}; // declaration and assignment
        accessing:
        System.out.println((refname[1]); //data2
         */

        float prices[] = {1.12f,2.12f,3.12f,4.12f};
        System.out.println(prices[2]);//3.12
        System.out.println("Length or size: "+prices.length);
        for(int a =0;a<prices.length;a++){
            System.out.println(prices[a]);
        }

        System.out.println("***********for each ****************");
        for(float price:prices){
            System.out.println(price);

        }
    }

}
