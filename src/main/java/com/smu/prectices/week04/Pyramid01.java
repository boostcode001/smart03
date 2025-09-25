    package com.smu.prectices.week04;
    /*
    [1]
    01234   i
    4444*   0 1
    333**   1 2
    22***   2 3
    1****   3 4
    *****   4 5
 */

//기본 for 문의 조건식을 체크하는 문제
public class Pyramid01 {
  public static void main(String[] args) {
    int rows = 5;

    for (int i=1; i<=rows; i++) {

      //blank 출력
      for(int j=rows-1; j>=1; j++){
        System.out.print(" ");
      }

      // * 출력
      for(int k=1; k<=i; k++){}
        System.out.print("*");
    }
    System.out.println();

  }
}
// print 출력
// println  출력후 반환