package com.smu.prectices.week04;

/*
    [Java] if statement
    (1) if{} else if{}.....else{}:조전이 3개 이하일때
    (2) 조건이 3개 이상일 경우 ---> switch ~ case ~문
    (3) advanced switch ~case 문 ---> Lambda Expression
    ----------------------------------------------------
    Functional Programming --> Iterable Interface
    --->Method Reference (::)

    {Python} if statement
    (1) default if: --> 저건 1개일 때
    (2) if: ~else: ~ --> 조건 2개일 때
    (3) if: ~elif ~ elif ~......else:

    ---> Walrus operator :=
     */


public class IfStatement {
  public static void main(String[] args) {
    //성적처리(A+,A0,B+,B0,C+,C0,D+,D0,F)
    //dummy data <--- DataBase 연결
    int score = 80;
    if (score >= 95) {
      System.out.println("A+학점입니다.");
    } else if (score >= 90) {
      System.out.println("A학점입니다.");
    } else if (score >= 85) {
      System.out.println("B+학점입니다.");
    } else if (score >= 80) {
      System.out.println("B학점입니다.");
    }
    else if (score >= 75) {
      System.out.println("C+학점입니다.");
    }
    else if (score >= 70) {
      System.out.println("C학점입니다.");
    }
    else if (score >= 65) {
      System.out.println("D+학점입니다.");
    }
    else if (score >= 60) {
      System.out.println("D학점입니다.");
    }
    else {
      System.out.println("F학점입니다.");
    }
  }
}