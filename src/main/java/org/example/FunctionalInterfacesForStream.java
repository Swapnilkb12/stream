package org.example;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfacesForStream {

    public static void main(String[]args){

        // Predicate--- Functional interface ---- Boolean valued
        Predicate<Integer> isEven = (x)-> x % 2 == 0;
        System.out.println(isEven.test(4));

        Predicate<String> wordEndingWithA = (x)-> x.toLowerCase().endsWith("a");
        System.out.println(wordEndingWithA.test("DapplA"));

        // Similarly we have Function, Consumer, Supplier

        //Combined example is below

        Predicate<Integer> predicate= x->x%2==0;
        Function<Integer,Integer> function= x-> x*10;
        Consumer<Integer> consumer= x -> System.out.println(x);
        Supplier<Integer> supplier= ()-> 100;

        if(predicate.test(supplier.get())){
            consumer.accept(function.apply(supplier.get()));
        }



    }

}
