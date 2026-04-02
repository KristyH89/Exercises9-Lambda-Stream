package com.lexicon;

import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Consumer;

public class Main {
     static void main() {

        List<Person> people = List.of(
                new Person("Amina", 22, "Stockholm", true),
                new Person("Erik", 17, "Uppsala", true),
                new Person("Noah", 34, "Stockholm", false),
                new Person("Sara", 29, "Gothenburg", true),
                new Person("Lina", 41, "Malmö", false),
                new Person("Omar", 19, "Stockholm", true),

                new Person("Jon Snow", 25, "Winterfell", true),
                new Person("Arya Stark", 17, "Winterfell", true),
                new Person("Tyrion Lannister", 39, "King's Landing", true),
                new Person("Daenerys Targaryen", 24, "Dragonstone", true),
                new Person("Cersei Lannister", 42, "King's Landing", false),
                new Person("Sandor Clegane", 40, "The Riverlands", false)
        );

        /* System.out.println("\n--- All people ---");
        people.forEach(System.out::println);

         */

        // Active persons filter
        Predicate<Person> isActive = p -> p.isActive();
                System.out.println("\n--- Active persons ---");
                for (Person p : people) {
                    if (isActive.test(p)) {
                        System.out.println(p.getName());
                    }
                }

        // Adult filter
        Predicate<Person> isAdult = p -> p.getAge() >= 18;
        System.out.println("\n--- Adults ---");
        for (Person p : people) {
            if (isAdult.test(p)) {
                System.out.println(p.getName());
            }
        }


        // Lives in Stockholm filter
        Predicate<Person> livesInStockholm = p -> p.getCity().equals("Stockholm");
        System.out.println("\n--- Lives in Stockholm ---");
        for (Person p : people) {
            if (livesInStockholm.test(p)) {
                System.out.println(p.getName());
            }
        }

        // Lives in Winterfell filter
        Predicate<Person> livesInWinterfell = person -> person.getCity().equals("Winterfell");
        System.out.println("\n--- Lives in Winterfell ---");
        for (Person p : people) {
            if (livesInWinterfell.test(p)) {
                System.out.println(p.getName());
            }
        }


        List<Person> adults = PersonProcessor.filterPeople(people, p -> p.getAge() >= 18);

       System.out.println("\n--- Adults (via PersonProcessor ---");
       for (Person p : adults) {
           System.out.println(p.getName());
       }




       System.out.println("\n--- Send email to ---");
        Consumer<Person> printName = p -> System.out.println(p.getName());
        Consumer<Person> sendEmail = p-> System.out.println("Send email to " + p.getName());
       for (Person p : people) {
            printName.accept(p);
            sendEmail.accept(p);
       };

        System.out.println("\n--- Active and Adult ---");
        Predicate<Person> activeAndAdult = p -> isActive.test(p) && isAdult.test(p);
    for (Person p : people) {
    if (activeAndAdult.test(p)) {
        System.out.println(p.getName());
    }
    }

        System.out.println("\n--- Adult or Stockholm ---");
        Predicate<Person> adultOrStockholm = p -> isAdult.test(p) || livesInStockholm.test(p);
       for (Person p : people) {
           if (adultOrStockholm.test(p)) {
               System.out.println(p.getName());
           }
       }

        System.out.println("\n--- Not active ---");
        Predicate<Person> notActive = p -> !isActive.test(p);
       for (Person p : people) {
           if (notActive.test(p)) {
               System.out.println(p.getName());
           }
       }

        System.out.println("\n--- Example: find people (minors) ---");
        Predicate<Person> isMinor = p -> p.getAge() < 18;
        List<Person> minors = PersonProcessor.filterPeople(people, isMinor);
        for (Person p : people) {
            if (isMinor.test(p))
            System.out.println(p.getName());
        }
        System.out.println("\n-------------------------------------------------");
        System.out.println("===== Part 2 Stream API =====");
        System.out.println("-------------------------------------------------");

        System.out.println("\n--- Active people with Stream ---");
        System.out.println();
        people.stream()
                .filter(p -> p.isActive())
                .map(p -> p.getName())
                .forEach(p -> System.out.println(p));

        System.out.println("\n--- Map all names ---");
        List<String> names = people.stream()
                .map(p -> p.getName())
                .toList();
        for (String name : names) {
            System.out.println(name);
        }

        System.out.println("\n--- Count adults ---");
        long adultCount = people.stream()
                .filter(p -> p.getAge() >= 18)
                .count();
        System.out.println("Number of Adults: " + adultCount);

        System.out.println("\n--- Sort by age ---");
        List<Person> sortedByAge = people.stream()
                .sorted((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()))
                .toList();
        for (Person p : sortedByAge) {
            System.out.println(p.getName() + " (" + p.getAge() + ")");
        }

        System.out.println("\n--- First active person in Stockholm ---");

        Optional<Person> firstActiveInStockholm = people.stream()
                .filter(p -> p.isActive())
                .filter(p -> p.getCity().equals("Stockholm"))
                .findFirst();
        if (firstActiveInStockholm.isPresent()) {
            Person p = firstActiveInStockholm.get();
            System.out.println(p.getName() + " (" + p.getCity() + ")");
        } else {
            System.out.println("No active person found in Stockholm");
        }



    }
}
