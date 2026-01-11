package com.example.supplier;

public class Main {
    public static void main(String[]args)
    {
        Suplier<Double>s=()->Math.floor(Math.random()*100);
//        Suplier<Double>s=new Suplier() {
//            @Override
//            public double get() {
//                return Math.floor(Math.random()*100);
//            }
//        };
        System.out.println(s.get());
    }
}
