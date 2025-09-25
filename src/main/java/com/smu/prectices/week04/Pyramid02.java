package com.smu.prectices.week04;

//중간고사 문제
/*
    [2]
    01234   i
    *       0 1
    **      1 2
    ***     2 3
    ****    3 4
    *****   4 5
 */


    /*
    [3]
    01234   i
    *****   0 1
    ****    1 2
    ***     2 3
    **      3 4
    *       4 5
 */
/*
  Pyramid
  0123456789   i
4444*       0 1
333***      1 3
22*****     2 5
1*******    3 7
*********   4 9
 */


import java.util.Scanner;
/*
  [4] 완전한 역 Pyramid Tree를 만들고, 초기화하지 않고, 원하는 높이를 입력받아 코드작성



    *********   4 9
    1*******    3 7
    22*****     2 5
    333***      1 3
    4444*       0 1

    0123456789   i
    4444*       0 1
    333***      1 3
    22*****     2 5
    1*******    3 7
    *********   4 9
*/
//{Python}
/*
(1)import module_name
(2)from module_name import function_name
(3)import module_name as alias_name
import pandas as pd
import numpy as np
(4)from module_name import f1_name1 as f1_alias_name,f2_name1 as f2_alias_name


 */

/*
  [5] 완전한 Pyramid Tree를 만들고, 초기화하지 않고, 원하는 높이를 입력받아 코드작성

0123456789   i
4444*       0 1
333***      1 3
22*****     2 5
1*******    3 7
*********   4 9
1*******    5 7
22*****     6 5
333***      7 3
4444*       8 1
 */

public class Pyramid02 {
  public static void main(String[] args) {
    // Tree 높이(rows)를 입력받는 부분
    Scanner sc = new Scanner(System.in);
    System.out.print("원하는 높이를 입력하세요: ");
    int rows = sc.nextInt();

    //조건식 체크하는 문제
    //(1)상단 Tree Logic
      for (int i=1;i<=rows;i++){
          //blank 출력(1부터 시작, rows-1까지)
          for(int j=rows-i;j>0;j--){
            System.out.print(" ");
          }
          //* 출력
          for(int k=1;k<=k*2-1;k++){
            System.out.print("*");
          }
          System.out.println();
      }



    //(2)하단 Tree Logic
        for(int i=rows-1;i>=1;i--) {
          //blank 출력(1부터 시작, rows-i)
          for(int j=1;j<=rows-1;j++){
            System.out.print(" ");
          }
          //* 출력 (2*i-1 갯수만큼 출력)
          for(int k=1;k<=2*i-1;k++){
            System.out.print("*");
          }
          System.out.println();//줄바꿈
        }
        sc.close(); //반드시 사용한 object를
  }
}
