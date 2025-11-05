package com.pluralsight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class theApp {
    public static void main(String[] args) {

        List<Person> myFamily = new ArrayList<Person>();

        myFamily.add( new Person("Dana", "Wyatt", 63) );
        myFamily.add( new Person("Zachary", "Westly", 31) );
        myFamily.add( new Person("Elisha", "Aslan", 14) );
        myFamily.add( new Person("Ian", "Auston", 16) );
        myFamily.add( new Person("Zephaniah", "Hughes", 9) );
        myFamily.add( new Person("Ezra", "Aiden", 17) );

        Collections.sort(myFamily);

        // loop over the family
        //treat each member as currentPerson
        //print out the details of each family member
        displayResults(myFamily);

        System.out.println("================reversed=====================");

        //reverse the order of our collection
        Collections.sort(myFamily, Comparator.reverseOrder());

        displayResults(myFamily);

        System.out.println("================by age=====================");

        Collections.sort(myFamily, Comparator.comparingInt(Person::getAge));


        displayResults(myFamily);

        System.out.println("================by last name without compareTo=====================");

        //case insensive comparison with Comparator
        Collections.sort(myFamily, Comparator.comparing(Person::getLastName, String.CASE_INSENSITIVE_ORDER));

        displayResults(myFamily);

        System.out.println("================Oldest Person=====================");

        Person oldestPerson = Collections.max(myFamily, Comparator.comparingInt(Person::getAge));

        System.out.println(oldestPerson.getLastName() +", " + oldestPerson.getFirstName()+ " - " + oldestPerson.getAge());

        System.out.println("================youngest Person=====================");

        Person youngestPerson = Collections.min(myFamily, Comparator.comparingInt(Person::getAge));

        System.out.println(youngestPerson.getLastName() +", " + youngestPerson.getFirstName()+ " - " + youngestPerson.getAge());

    }

    //help me loop through the results
    public static void displayResults(List<Person> family){
        for(Person currentPerson : family){
            System.out.println(currentPerson.getLastName() +", " + currentPerson.getFirstName()+ " - " + currentPerson.getAge());
        }
    }

}