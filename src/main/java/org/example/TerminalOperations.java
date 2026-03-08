package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TerminalOperations {

    public static void main(String[] args){

        List<Integer> list= Arrays.asList(1,2,3,4);

        //1.collect
        List<Integer>l1= list.stream().skip(1).collect(Collectors.toList());
        List<Integer>l2= list.stream().skip(2).toList();

        System.out.println(l1);
        System.out.println(l2);

        //2.forEach
        list.stream().forEach(x->System.out.println(x));

        //3.reduce

    }
}
