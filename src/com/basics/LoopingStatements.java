package com.basics;

public class LoopingStatements {

    public static void main(String[] args){
        System.out.println("********** for loop *****************");
        for(int i = 1;i<=5;i++){
            System.out.println(i);
        }

        System.out.println("********** while loop *****************");
        int a = 5;
        while(a >= 1){
            System.out.println(a);
            a--;
        }

        System.out.println("********** do-while loop *****************");
        int b = 6;
        do{
            System.out.println(b);
            b++;
        }while(b <= 5);
    }

}
