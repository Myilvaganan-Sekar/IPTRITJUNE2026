package com.basics;

public class ConditionalStatements {

    public static void main(String[] args) {
    /*
    100-91  O
    90 - 81 A+
    80-71   A
    70 - 61 B+
    60-50   B
    <= 49   Try again
     */
        int mark = 100;
        if (mark >= 91 && mark <= 100) {
            System.out.println("Obtained grade for mark " + mark + " is O");
        }else if(mark >= 81 && mark <= 90){
            System.out.println("Obtained grade for mark " + mark + " is A+");
        }else if(mark >= 71 && mark <= 80){
            System.out.println("Obtained grade for mark " + mark + " is A");
        }else if(mark >= 61 && mark <= 70){
            System.out.println("Obtained grade for mark " + mark + " is B+");
        }else if(mark >= 50 && mark <= 60){
            System.out.println("Obtained grade for mark " + mark + " is B");
        }else if(mark >= 0 && mark <= 49){
            System.out.println("Obtained grade for mark " + mark + " Please try again");
        }else{
            System.out.println("Please entry the valid mark between 0 to 100");
        }
    }
}
