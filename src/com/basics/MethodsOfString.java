package com.basics;

import java.util.Locale;

public class MethodsOfString {

    /* 1.Non-Literal form or mutable or Editable [Eg: StringBuffer and StringBuilder]
       2.Literal form or Immutable or Non editable [Eg: String]
     */

    // Methods of String

    public static void main(String[] args) {
        String s1 = "    welcome to java    ";
        String s2 = "Welcome to Java";  //ASCII Code a-1, A- 27
        int length = s1.length();
        System.out.println("length: "+length);

        String upperCase = s1.toUpperCase();
        System.out.println("upperCase: "+upperCase);


        String lowerCase = s1.toLowerCase();
        System.out.println("lowerCase: "+lowerCase);

        boolean equals = s1.equals(s2);
        System.out.println("equals: "+equals);

        boolean equalIgnorecase = s1.equalsIgnoreCase(s2);
        System.out.println("equalIgnorecase:"+equalIgnorecase);

        int e = s1.indexOf('a');
        System.out.println("a: "+e);

        int e1 = s1.lastIndexOf('e');
        System.out.println("e1: "+e1);

        char c = s1.charAt(4);
        System.out.println("c: "+c);

        boolean contains = s1.contains(" to");
        System.out.println("contains: "+contains);

        String replace = s1.replace('e', 'z');
        System.out.println("replace: "+replace);

        String concat = s1.concat(" Selenium");
        System.out.println("concat: "+concat);

        String t1 = s1.trim();
        System.out.println("s1: "+s1);
        System.out.println("t1: "+t1);

        String[] s = s2.split(" ");

        for(String ss:s){
            System.out.println(ss);
        }

        String s3 = ""; //length of s3 = 0
        String s4 = "  ";//length of s4 = 2 [blank]

        boolean blank = s3.isBlank();
        System.out.println("blank: "+blank);

        boolean empty = s3.isEmpty();
        System.out.println("empty: "+empty);

        boolean blank1 = s4.isBlank();
        System.out.println("blank1: "+blank1);

        boolean empty1 = s4.isEmpty();
        System.out.println("empty1: "+empty1);

        String substring = s1.substring(4, 7);
        System.out.println("substring: "+substring);
    }
}
