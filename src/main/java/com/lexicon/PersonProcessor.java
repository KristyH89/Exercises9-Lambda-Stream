package com.lexicon;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Consumer;

public class PersonProcessor {

    public static List<Person> filterPeople(List<Person> people, Predicate<Person> rule) {
    List<Person> result = new ArrayList<>();

    for (Person p : people) {
        if (rule.test(p)) {
            result.add(p);
        }
    }
    return result;
    }

    public static void applyToMatching(List<Person> list, Predicate<Person> rule, Consumer<Person> action) {
        for (Person p : list) {
            if (rule.test(p)) {
                action.accept(p);
            }
        }
    }
}
