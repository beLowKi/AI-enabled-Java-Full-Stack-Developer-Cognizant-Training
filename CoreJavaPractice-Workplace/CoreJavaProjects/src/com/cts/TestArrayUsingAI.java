package com.cts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.stream.Stream;

public class TestArrayUsingAI {

    public static void main(String[] args) {
        
    	// List stores the scores in a dynamic, ordered collection and supports indexed access.
    	List<Float> scores = new ArrayList<>();
    	
        scores.add(85.5f);
        scores.add(92.0f);
        scores.add(78.25f);
        scores.add(98.75f);

        // 1. Traditional for loop
        System.out.println("Traditional for loop:");
        for (int i = 0; i < scores.size(); i++) {
            System.out.println(scores.get(i));
        }

        // 2. Enhanced for loop
        System.out.println("\nEnhanced for loop:");
        for (Float score : scores) {
            System.out.println(score);
        }

        // 3. Iterator
        System.out.println("\nIterator:");
        Iterator<Float> iterator = scores.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 4. ListIterator forward traversal
        System.out.println("\nListIterator (forward):");
        
        // ListIterator traverses the list in both forward and backward directions,
        // unlike a basic Iterator, and can be used to modify or inspect elements.
        ListIterator<Float> listIterator = scores.listIterator();
        
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }

        // 5. ListIterator backward traversal
        System.out.println("\nListIterator (backward):");
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }

        // 6. Java Stream API
        System.out.println("\nStream API:");
        scores.stream().forEach(System.out::println);

        // 7. Stream.forEach with parallel stream
        System.out.println("\nParallel stream:");
        scores.parallelStream().forEach(System.out::println);
    }
}
