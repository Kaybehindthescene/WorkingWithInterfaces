package com.pluralsight;

public class Person implements Comparable<Person> {

    private String firstName;
    private String lastname;
    private int age;

    public Person(String firstName, String lastname, int age) {
        this.firstName = firstName;
        this.lastname = lastname;
        this.age = age;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastname() {
        return lastname;
    }

    public int getAge() {
        return age;
    }

    @Override
    public int compareTo(Person other){
        return this.getLastname().compareToIgnoreCase(other.getLastname());
    }

    @Override
    public String toString(){
        return firstName + " " + lastname + " ( " + age + " )";
    }


}
