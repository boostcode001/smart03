package com.smu.prectices.week02;

public class JavaOperators {
  public static void main(String[] args) {
    /*
    (6)Increment/Decrement Operators
    ++,--
    (7)Ternary Operator(상형 연산자)
    {Syntax} ---> Python : (참일 때 값) if (조건식) else (거짓일 때 값)
    (조건식) ? 참일때 값 : 거짓일 때 값
     */
    // (1) 정수 양수 / 음수 판별
    // (1-1) conditional statement
    int num01 = 33;
    String result1;

    if(num01>0){
      result1 = "양수입니다.";
    }else {
      result1 = "음수입니다.";
    }
    System.out.println(result1);

    // (1-2) Ternary Operator(상형 연산자)
    int num02 = 33;
    String result2 = (num02>0) ?"양수입니다." :"음수입니다.";

    // (2) 합격/불합격 판별
    int score = 50;
    String grade = (score >= 60)?"합격입니다.":"불합격입니다.";
    System.out.println(grade);
  }
}
