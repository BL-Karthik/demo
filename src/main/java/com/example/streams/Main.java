package com.example.streams;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

import static java.util.Arrays.stream;

public class Main {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,2,3,4,5,6);
        System.out.println(list.stream().map(n->n*2).toList());

        list.stream().map(n->n-1).forEach(n->System.out.println(n));

        list.stream().filter(n->n%2==0).forEach(n->System.out.print(n+" "));
        List<Integer>list1=List.of(10,20,30,40,50);
        list1.stream().map(n->n*2).forEach(n->System.out.println(n));
        Long l=list1.stream().filter(n->n%2==0).count();
        System.out.println(l);
        List<String> names = Arrays.asList("Karthik","Nani","Karthi");
        names.stream().map(n->n.toUpperCase()).forEach(s->System.out.println(s));
        Optional<Integer> optional=list1.stream().findFirst();
       Optional<String>optional1 =names.stream().findFirst();
        System.out.println(optional1.get());
        System.out.println(optional.get());
        System.out.println(list1);
        System.out.println( list1.stream().anyMatch(n -> n % 5 == 0));
        list.stream().sorted().forEach(n->System.out.println(n));
        List<Integer>list2=List.of(2,3,3,3,3,3);
        list2.stream().distinct().forEach(n->System.out.println(n));
        int s=list2.stream().mapToInt(n->n).sum();
        System.out.println(s);
        System.out.println(list1.stream().mapToInt(n->n).max().getAsInt());

        OptionalInt optional2=list1.stream().mapToInt(n->n).max();
        list.stream().skip(2).forEach(n-> System.out.println(n));

        String str="null";
        Optional<String> optionalS=Optional.of(str);
        Optional<String> optional3=Optional.of(str);
        System.out.println(
                optional3.orElse("kartik")
        );
        String str1=null;
        Optional<String>optionalS1=Optional.ofNullable(str1);
        System.out.println(optionalS1.orElse("Karthik"));
        System.out.println(optionalS1.orElseGet(()->"Nani"));












    }
}
