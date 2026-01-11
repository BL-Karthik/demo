package com.example.functiion;

public class Main {
    public static void main(String[]args)
    {
   Function<String,Integer>f=String::length;
//  Function<String,Integer>f=new Function<String, Integer>() {
//      @Override
//      public Integer apply(String text) {
//          return text.length();
//      }
//  };
        System.out.println(f.apply("karthik"));
    }
}
