package org.example;

public class StringProcessor {

    public static String reverse(String str){

        return new StringBuilder(str).reverse().toString();
    }

    public static String toUpper(String str){

        return str.toUpperCase();
    }

    public static String removeSpaces(String str){

        return str.replace(" ", "");
    }
}
