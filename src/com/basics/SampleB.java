package com.basics;

public class SampleB extends SampleA{
    int b = 10;
    /* 2.Inheritance - Is A relationShip [parent and child]
    Keyword: extends [implement it on child class]
    Create an object for child class alone
    Types:
    1.Single Inheritance
    2.Multiple Inheritance
    3.Multilevel Inheritance
    4.Hyrerichiel Inheritance
    5.Hybride Inheritance
     */

    public void sampleB(){
        System.out.println("sample b methods");
    }

    //I need to access the method and variable from sampleA

    public static void main(String[] args) {
        SampleB sb = new SampleB();
        sb.sampleB();
        System.out.println("b: "+sb.b);
        sb.addOfTwoNumber(10,20);
        System.out.println("a: "+sb.a);
        System.out.println("new line");
    }
}
