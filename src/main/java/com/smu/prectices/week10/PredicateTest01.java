package com.smu.prectices.week10;

//[1] Predicate Interface

import java.util.ArrayList;
import java.util.Arrays;
import  java.util.List;
import java.util.function.Predicate;

public class PredicateTest01 {

  static int sum(Predicate<Integer> p,List<Integer> lst){
    int s = 0;
    // advanced for loop
    for(int a:lst){
      if(p.test(a)){ //여기가 중요
        s += a;
      }
    }
    return s;
  }

  public static void main(String[] args) {
    List<Integer> list = Arrays.asList(3,5,6,8,9);
    // (1) 짝수만 sum
    s = sum(n -> n%2==0,list);
    System.out.println("짝수의 합은: "+ s );

    // (2) 홀수만 sum
    s = sum(n -> n%2==1,list);
    System.out.println("홀수의 합은: "+ s );

  }
}
