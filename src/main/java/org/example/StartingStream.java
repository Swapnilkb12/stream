package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StartingStream {

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);
        //Stream<Integer> numberStream = numbers.stream();

        //Using Traditional Method
        for(int i: numbers){
            if(i%2==0){
                System.out.println(i);
            }
        }

        //Using Stream
        List<Integer> evenNumber = numbers.stream()
                                        .filter(x-> x%2 ==0).toList();
        System.out.println(evenNumber);

        //Creating Streams
        //1. From List
        List<String> names= Arrays.asList("a","b","c");
        Stream<String> streamOfName = names.stream();

        //2. From Array
        String[] animal={"ant","bug","fly"};
        Stream<String> streamOfAnimal = Arrays.stream(animal);

        //3. Using StreamOf
        Stream<String> stream3 = Stream.of(animal);

        //4. Infinite Stream
        Stream<Integer> nums= Stream.generate(()-> 1).limit(100);







    }

}
