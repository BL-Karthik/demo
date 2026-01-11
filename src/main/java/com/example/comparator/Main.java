package com.example.comparator;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[]args)
    {
        Comparator<Integer> comparator=Integer::compare;
        List<Integer> list=Arrays.asList(1,4,5,61,2,23);
        Collections.sort(list,comparator);
        System.out.println(list);

    }
}
