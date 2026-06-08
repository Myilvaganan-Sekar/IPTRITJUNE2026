package com.basics;

public class SampleA {
    /*
    [10,20] - 5 + 1 = 6 * 100 = 600 | 4[combined the data + logic] +1*100 [calling] = 104
    [20,30]
    [30,40]
    [40,50]
    [50,60]

    1.Encapsulation: Combining the code and data into a single entity or unit
     */
    int a = 200;
    public void addOfTwoNumber(int num1,int num2){
        int sum = num1+num2;
        System.out.println("Sum of two numbers "+num1 +" + "+num2 +" = "+sum);
    }

    public static void main(String[] args) {
        SampleA sa= new SampleA();
        sa.addOfTwoNumber(10,20);
        sa.addOfTwoNumber(20,30);
        sa.addOfTwoNumber(30,40);
        sa.addOfTwoNumber(40,50);
        sa.addOfTwoNumber(50,60);
    }

}
