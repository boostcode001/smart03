package com.smu.prectices.week09;
import

public class GenericsTest {
  public static void main(String[] args) {
    //[1] Generics을 사용하지 않을 경우
    SimpleBox box = new SimpleBox();
    box.setObject(33);

    //Wrapper Method
    //Promotion : Integer --> Object
    //Type Casting : Object --> Integer
    Integer n1 = (Integer) box.getObject;

    box.setObject("Semyung");
    String str1 = (String) box.getObject();

    System.out.println(n1);
    System.out.println(str1);

    //[2] Generics을 사용하는 경우
    Box<Integer> integerBox = new Box<Integer>();
    //Box<Integer> integerBox = new Box<integer>();





  }
}
