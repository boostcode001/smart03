package com.smu.prectices.week10;


// [1] parameter X, return X
@FunctionalInterface
interface printable{
  void print(String s);
}


public class NoParameterNoReturnTest {
  public static void main(String[] args) {
    printable p;

    // (1) 축약이 없는 코드
    p=(String s) -> {
      System.out.println(s);
    };
    p.print("환영합니다.. Java Practice");

    // (2) {}를 생략
    p = (String s) -> System.out.println(s);
    p.print("환영합니다.. Java Practice!!");

    //(3) parameter type을 생략
    p=(s)


    //(4) parameter가 1개일 경우 ()를 생략
  }
}
