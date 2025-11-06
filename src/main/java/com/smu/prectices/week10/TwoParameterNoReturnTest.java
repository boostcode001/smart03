package com.smu.prectices.week10;

// [2] parameter 2개, return X
@FunctionalInterface
interface Calqulate{
  void cal(int a,int b);

}


public class TwoParameterNoReturnTest {
  public static void main(String[] args) {
    Calqulate c;

    c=(x,y) -> System.out.println(x+y);
    c.cal(10,20);
  }
}
