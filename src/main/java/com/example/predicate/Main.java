package com.example.predicate;

public class Main {
    public static void main(String[] args)
    {
        Predicate<Integer> p=(number)->number%2==0;
        System.out.println(p.test(20));
    }
}
