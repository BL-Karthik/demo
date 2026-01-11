package com.example.runnable;

public class Main {
    public static void main(String[] args) {

        Runnable runnable=()->System.out.println("Hi");
//        Runnable runnable=new Runnable() {
//            @Override
//            public void run() {
//                System.out.println("hi");
//            }
//        };

        Thread th=new Thread(()->System.out.println("hi Karhtik"));
        th.start();


    }
}
