package com.example.consumer;

public class Main {

    public static void main(String[] args)
    {

        Consumer<String>c=System.out::println;
//        Consumer<String>c=new Consumer<String>() {
//            @Override
//            public void accept(String text) {
//                System.out.println(text);
//            }
//        };
        c.accept("Karthik");
    }
}
