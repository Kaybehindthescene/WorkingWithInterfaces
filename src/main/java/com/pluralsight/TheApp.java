package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TheApp {
    public static void main(String[] args) {
        List<Person> myFamily = new ArrayList<>();
        myFamily.add(new Person("Caleb", "Shufford", 22));
        myFamily.add( new Person("Dana", "Wyatt", 63) );
        myFamily.add( new Person("Zachary", "Westly", 31) );
        myFamily.add( new Person("Elisha", "Aslan", 14) );
        myFamily.add( new Person("Ian", "Auston", 16) );
        myFamily.add( new Person("Zephaniah", "Hughes", 9) );
        myFamily.add( new Person("Ezra", "Aiden", 17) );


        Collections.sort(myFamily);

        displayResults(myFamily);

        System.out.println("====================== reversed ===================================");
        Collections.sort(myFamily, Comparator.reverseOrder());

        displayResults(myFamily);

        System.out.println("===================== by age ========================================");
        Collections.sort(myFamily, Comparator.comparingInt(Person :: getAge));
        displayResults(myFamily);


    }
    static void displayResults(List<Person> family){
        for (Person currentPerson : family){
            System.out.println(currentPerson.getLastname() + ", "+ currentPerson.getFirstName()+ " - "
                    + currentPerson.getAge());
        }
    }
}
