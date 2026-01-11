package com.example.abstraction;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[]args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Vehicle v=new Vehicle()
        {
            @Override
            public void startEngine() {
                System.out.println("hi stared");
            }
            public void get()
            {
                System.out.println("hi get");
            }
            public String toString()
            {
                return "tostring";
            }
        };
        v.startEngine();
        v.print();
        System.out.println(v);
        v.getClass().getMethod("get").invoke(v);

        List<Integer> list=ArrayList::new;

    }

}
