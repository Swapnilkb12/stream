package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class IntermediateOperations {

    public static void main(String[] args){

        //Intermediate Operations

        List<String> names = Arrays.asList("Swap","nil","Pop");

        //1.Filter
        long count= names.stream().filter(x->x.endsWith("p")).count();
        System.out.println(count);

        //2.map
        List<String> lowerCasename= names.stream().map(x->x.toLowerCase()).collect(Collectors.toList());
        System.out.println(lowerCasename);

        //3.sorted
        Stream<String> sortedStream = names.stream().sorted();
        System.out.println(sortedStream);

        //4. limit()

        //5.distinct()

        //6.skip()
        System.out.println(Stream.iterate(1,x->x+1).skip(10).limit(100).count());

    }
}
