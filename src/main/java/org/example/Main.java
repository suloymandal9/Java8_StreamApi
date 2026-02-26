package org.example;
import java.util.*;
import java.util.stream.Collectors;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {

//        Fetch all number from list
//        filter

        List<Integer> number = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        List<Integer> result = number.stream()
                .filter(n -> n > 3)
                .collect(Collectors.toList());
//        System.out.println(result);

        number.stream()
                .filter(n -> n % 2 == 0);
//                .forEach(System.out::println);


//    map
//*Question:* Transform a list of strings into a list of their uppercase versions

        List<String> l = Arrays.asList("apple", "Bannana", "ram");
        List<String> r = l.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

//        System.out.println(r);

//`**flatMap**`
//*Question:* Given a list of lists of strings, flatten them into a single list of strings.

    List<List<String>> ll=Arrays.asList(
            Arrays.asList("a","b"),
            Arrays.asList("c","d")
    );
    ll.stream()
            .flatMap(list->list.stream())
            .forEach(System.out::println);


    //    `**distinct**`
    //     *Question:* Remove duplicates from a list of integers.

            List<Integer>ld=Arrays.asList(1,1,4,5,6,7,7,7,8);
            ld.stream()
                    .distinct();
//                    .forEach(i->System.out.print(i +" "));


    //`**sorted**`
    // *Question:* Sort a list of names in reverse alphabetical order.

    List<String> ls=Arrays.asList("ram","am","sam");
    ls.stream()
            .sorted(Comparator.reverseOrder());
//            .forEach(System.out::println);



    //`**peek**`
    // *Question:* Print each element in a list while converting them to uppercase.

    List<String>lq= Arrays.asList("aa","dfsc","hh");
    List<String>rr= lq.stream()
            .peek(i->System.out.println("original:"+i+" "))
            .map(String::toUpperCase)
            .collect(Collectors.toList());
//    System.out.print(rr);


    //  `**limit**`
    //  *Question:* Fetch the first 3 elements from a list of integers.

        List<Integer>nn=Arrays.asList(11,2,3,4,5,6);

        nn.stream()
                .limit(4);
//                .forEach(System.out::println);


    //            `**skip**`
    //            *Question:* Skip the first 4 elements and fetch the remaining elements from a list of integers.


        nn.stream()
                .skip(4);
//                .forEach(System.out::println);



//  `**reduce**`
//  *Question:* Compute the product of all numbers in a list.


        List<Integer> num = Arrays.asList(1, 2, 3, 4);

        Optional<Integer> product = num.stream()
                .reduce((a, b) -> a * b);

//        System.out.println(product.get());



//  `**allMatch**`
//   The `allMatch` method in Java Streams is used to check if all elements in the stream satisfy a given predicate. It returns `true` if every element in the stream matches the predicate, and `false` otherwise.
//
//  *Short-Circuiting:* The `allMatch` operation is short-circuiting, meaning it stops processing as soon as it finds the first element that does not match the predicate. If it finds such an element, it immediately returns `false`.

//  *Question:* Check if all numbers in a list are positive.

    List<Integer> numbers = Arrays.asList(2, 5, 7, 9);

    boolean allPositive = numbers.stream()
            .allMatch(n -> n > 0);

//    System.out.println(allPositive);


//`**anyMatch**`
//  The `anyMatch` method checks whether *at least one element* in the stream matches a given predicate. It returns `true` as soon as it finds an element that satisfies the predicate and stops further processing. If no elements match, it returns `false`
//`anyMatch` is short-circuiting, meaning it stops processing as soon as it finds the first element that matches the predicate, optimizing performance.

        List<Integer> nt = Arrays.asList(2, 5, -3, 7);

        boolean hasNegative = nt.stream()
                .anyMatch(n -> n < 0);

//        System.out.println(hasNegative);

//
//`**noneMatch**`
//
//
//        The `noneMatch` method in Java Streams is used to check if *no elements* in the stream match a given predicate. It returns `true` if none of the elements satisfy the predicate and `false` if at least one element does.
//
//                Like `allMatch` and `anyMatch`, `noneMatch` is short-circuiting. It stops processing as soon as it finds the first element that matches the predicate and immediately returns `false`


        List<String>lf= Arrays.asList("aaa","bg","ccs","bannana");
        Optional<String>rf= lf.stream()
                .filter(w->w.startsWith("b"))
                .findFirst();
        rf.ifPresent(System.out::println);

    }



}
