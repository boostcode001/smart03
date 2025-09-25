package com.smu.prectices.week03;

public class JavaOperators {
  public static void main(String[] args) {
    /*
    (1) Arithmetic Operators(산술 연산자)
    +,-,*,/,//,%(modulus operator),**

    Relationship(관계)<-->Relation(릴레이션:Table)<-->Relational
    ORM(Object-Relational Mapping)
    (2) Comparision Operators(비교 연산자/관계 연산자)
    ==,!=,>(gt: great then),<(lt: less then),>=,<=

    (3) Assignment Operators(할당 연산자)
    =,+=(a += b --> a = a + b), -=, *=, /=, //=, %=, **=, >>=, <<==
    (4) Logical Operator(논리 연산자)
    &&(AND),||(or),!(NOT)
    x&&y  TTT
          TFF
          FTF
          FFF
    x||y  TTT
          TFT
          FTT
          FFF
    //Time Compexity(시간 복잡도)
    [참고] Short-Circuit Evalution(단축평가)

    (5) Bitwise Logical Operators
    &(AND),|(OR),~(NOT),^(XOR)

    x&y   1 1 1
          1 0 0
          0 1 0
          0 0 0
    x|y   1 1 1
          1 0 1
          0 1 1
          0 0 0
    x^y   1 1 1
          1 0 1
          0 1 1
          0 0 0
    x&y   1 1 1
          1 0 0
          0 1 0
          0 0 1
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
