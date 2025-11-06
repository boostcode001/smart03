package com.smu.prectices.week10;

//[3] two parameter, return Type
@FunctionalInterface
interface Calculate2{
  int cal(int a,int b);
}


public class TwoParameterReturnTest {
  public static void main(String[] args) {
    Calculate2 c2;

    //(1) 축약없는 코드
    c2 = (x,y)->{
      return x+y;
    };
    System.out.println(c2.cal(20,10));

    //(2) 축약한 코드
    c2 = (x,y)->x+y;
    System.out.println(c2.cal(20,10));
  }
}
