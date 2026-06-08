package com.basics;

public class JumpStatements {
    int a = 10;  //global variable
    public static void main(String[] args){
        //object: className objRefName=new ClassName();
        JumpStatements jstate = new JumpStatements();
        jstate.tnPopulation();
        System.out.println(jstate.tnPopulation());
    }

    public int tnPopulation(){ //int tnPopulation() = male;
        int male = 1000,female=800,child=650; // local variable: variable placed inside a method called as local variable
        int sum  = male+female+child;
        System.out.println("population of TN: "+sum);
        return male;
    }
}
