package com.smu.prectices.week05;

public class AnimalTest {
  public static void main(String[] args) {
    /*
    Lis Interface, LinkedList Class

    List list = new LinkedList();

     */
    Animal d = new Dog(); // Upcasting
    //Dog dd = (dog) new Animal(); //DownCasting -> 반드시 Casting 필요
    Animal c = new Cat();
    Animal l = new Lion();

    d.aFunc();
  }
}
