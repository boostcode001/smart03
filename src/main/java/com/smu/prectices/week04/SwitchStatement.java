package com.smu.prectices.week04;

/*
  Java GUI (Graphical User Interface)
  --> JDK 1.1 : AWT (Abstaract Window Toolkit) ==> GUI Engine + Window Manager
  --> JDK 1.2 : AWT Engine + SWING

  [1]Java에서 Semicolone(;)의 의미
  (1) statement 뒤에는 반드시;
  (2) anonymous function (익명 함수)
  (3) SQL (Structure Query Language)
  ...

  [2] Java에서 (.)의미
  (0) DOS . --> current Directory-- (4-2 3:31)
  (1) package . --> directory
  (2) object 에서 field, method()를 reference 할 때(제일 많이 사용됨) 4-2 3:37

  [3] Java에서 (:)의미
  (1) case ,default 문 뒤에 사용한다.
 */

public class SwitchStatement {
  public static void main(String[] args) {
    int score = 90; //dummy data

    switch (score) { // (score)조건문이 아니라 value
      case 100:
      case 95:
        System.out.println("A+ 학점입니다.");
        break;
      case 94:
      case 90:
        System.out.println("A0 학점입니다.");
        break;
      case 89:
      case 85:
        System.out.println("B+ 학점입니다.");
        break;
      case 84:
      case 80:
        System.out.println("B0 학점입니다.");
        break;
      case 79:
      case 75:
        System.out.println("C+ 학점입니다.");
        break;
      case 74:
      case 70:
        System.out.println("C0 학점입니다.");
        break;
      case 69:
      case 65:
        System.out.println("D+ 학점입니다.");
        break;
      case 64:
      case 60:
        System.out.println("D0 학점입니다.");
        break;
      default:
        System.out.println("F 학점입니다.");
    }
  }
}
