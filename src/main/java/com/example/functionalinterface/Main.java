package com.example.functionalinterface;

public class Main {

    public static void main(String[]args)
    {
        Vehicle v=()->System.out.println("hi");
        v.start();
    }
}
