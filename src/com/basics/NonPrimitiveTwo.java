package com.basics;

public class NonPrimitiveTwo {
    /* String: Pre-defined class from Java
    It is a non primitive datatype
    It is index based
    Sequence of characters within the double quotes
    Example: "welcome" , "Welcome123" , "!#&T124", "ABD&&13"

    Types of String: 1.mutable String or Editable or Non Literal
    2.immutable String or Non Editable or Literal
     */

    /*
    2.immutable String or Non-Editable or Literal:
    Application: FirstName,lastName,email,Place
    a. Duplicates values will share the memory
    b. It won't allows to modify the string value, if we want to change it explicitly we have store in new variable
        */
/*
1.mutable String or Editable or Non-Literal:StringBuffer and StringBuilder
StringBuffer sb = new StringBuffer("Welcome");
StringBuffer sbOne = new StringBuffer("Welcome");
a.Duplicate value won't share the memory
b.It allows to modify and it will share the memory
\
 */
    public static void main(String[] args) {
        String place = "Chennai";
        String placeOne = "Coimbatore";
        String placeTwo = "Coimbatore";

        System.out.println(System.identityHashCode(place));
        System.out.println(System.identityHashCode(placeOne));
        System.out.println(System.identityHashCode(placeTwo));
        System.out.println("place two B: "+placeTwo);

        String placeFour = placeTwo.concat("Chennai");
        System.out.println("place two A: "+placeTwo);
        System.out.println("placeFour: "+placeFour);
        System.out.println(System.identityHashCode(placeFour));

        StringBuffer sb = new StringBuffer("Welcome");
        StringBuffer sbOne = new StringBuffer("Welcome");

        System.out.println(System.identityHashCode(sb));
        System.out.println(System.identityHashCode(sbOne));
        System.out.println("sb: "+sb);
        sb.append(" To Java");
        System.out.println("Sb a: "+sb);
        System.out.println(System.identityHashCode(sb));
    }
}

