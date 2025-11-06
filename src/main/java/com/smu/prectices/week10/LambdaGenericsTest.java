package com.smu.prectices.week10;

// [4] Lambda Generics
@FunctionalInterface
interface Calculate<T>{
  T cal(T a, T b);
}


public class LambdaGenericsTest {
  public static void main(String[] args) {
    // (1) Integer --> int
    Calculate<Integer> cal = (x, y) -> x + y;
    System.out.println(ci.cal(20,10));

    // (2) Double --> double
    Calculate3<Double> cd = (x,y) -> x + y;
    System.out.println(cd.cal(20.04 10.08));
  }
}
