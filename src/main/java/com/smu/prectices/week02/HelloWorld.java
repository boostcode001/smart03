package com.smu.prectices.week02;

// Java lang.* package 만 생략 가능

public class HelloWorld {
  public static void main(String[] args) {
    System.out.println("환영합니다... 자바실습!!!");
  }
}

/*
[1]Java의 comment는?
-1- 한줄 주석 --> //
-2- 멀티라인 주석 -->
-3- Java Docs 주석 -->

[2] package ? -->dot(.) notation
    UML : Package Diagram

[3] public ? -Access Modifier (접근 제어자)
  -UML 3가지
    (1)-:private --> Java에서 field는 반드시 private
    (2)+:public(www) --> Java에서 method는 반드시 private
                     --> Java에서 method는 반드시 camelCase 표시해야 한다.
    (3)#:Protected --> sharing

    * Java SE 5가지 --> Java ME(Firmware)
    (1) -
    (2) +
    (3) #
    (4) 생략(X)
    (5) private protected

[4] class ? --> Reserved Word
  1).Class Diagram
  2).
  3).


[5] HelloWorld ?
  ClassName --> 반드시 Pascal Case 표기를 해야한다.
            --> Java File Name과 반드시 같아야 한다.

  (*) 예시: 붕어빵 틀을 먹는다.(X)
    ->Class를 사용한다.(X)
    붕어빵 틀 == Class
  ==> Class(붕어빵 틀)는 반드시 Object(붕어빵)를 생성하여 사용한다.
  ->Java에서 Object를 만드는 방법
  (1) new Operation을 사용하는 방법
    ==>ClassName() : Default Constructor(기본 생성자)
    ==>ClassName(parameter...) : Constructor(기본 생성자)
    cf. parameter와 argument에 대하여 기술하시오.

    ClassName obj = new ClassName();
    //사용법
    obj.filed;
    obj.method()

  (2) String 만 new operation으로 사용하지 않고 object를 만들 수 있다.
  String str = "세명대학교";               -->(a1)
  String str = new String('세명대학교");   -->(a2)

  String str = new String("세명대학교");   -->(b)

  [중간고사 01] Java에서 String을 new operation을 사용하는 방법과 new operation을 사용하지 않는 방법의 차이점을 기술하시오


[6] static ?
// Java Memory Map
(1) stack memory --> {} --> memory에서 사라짐.gc()
(2) heap memory --> Object
(3) static memory --> memory에서 계속 존재

//Function Programming
[7] void ? --> Lambda Expression(람다 표현식)
// function()
  --------------------------->void를 함수 앞에 반드시 붙인다.
  (1)return X, parameter X      |
  (2)return X, parameter O      V
    --------------------------->
  (3)return O, parameter X
  (4)return O, parameter O

[8] main(string[] args) ?
//main method
(1) parameter에 type이 string Data Type이 붙는다.
(2) args --> arguments에 앞에 [] array 기호가 붙는다.
    이유는 제임스 고슬링이 다른 언어와 구별하기 위하여
    Java에서는 String[] args-> String args[]


[9] {}
// Java Life Cycle
  -->stateChart Diagram(UML) --> BM(Business Model)


[10] System ?
//Java lang.* package 에서 System Class를 나타낸다.

[11] out ?
//java.lang.* package에서 System Class에서  out field를 나타낸다.

[12] println() ?
CLI(console)에 출력하는 method이다.
실무에서 반드시 Log Framework를 사용해야한다.
LOG4J/Logback.SLF4J

[13] ;
// statements 가 끝날 때 반드시 ;을 입력해야 한다.
// Java의 Statement가 아니지만 ;을 붙이는 경우
//                                  JDK 1.2
// Java GUI --> AWT(Engine+GUI) -->AWT+SWING
(1) Anonymous Class인 경우
(2) DataBase SQL (인터페이스)
*/

/* Object-Oriented Language(OOP)
//Subscription Rules

  [1]Abstract(추상)
  [2]Inheritance(상속)
  [3]Encapsulation(캡슐화)
  [4]Polymorphism(다형성)-->{(중요)}
    -method overloading(중복 정의)
    -method overriding(재정의)
 */