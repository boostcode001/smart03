package com.smu.prectices.week07;

/*
[1] Java의 Array Declare(선언)과 Allocation(생성)
#[선언]
int[] scores

##[생성]
 = { }

(1)Type 1 : 초기화
int[] scores = {77,88,66,55,99};

(2)Type 2
int [] scores = new int[] {77,88,66,55,99};

(3)Type 3
int[] scores;
scores = new int[] {77,88,66,55,99};

(4)Type 4(X)
int[] scores;
scores={77,88,66,55,99};
 */


public class TwoDimArray {
  public static void main(String[] args) {
    /*
    { 77,88 }
    { 99,66 }
    { 85,73 }
     */
    //                  row  col
    int[][] arr = new int[3][2];
    arr[0][0] = 77;
    arr[0][1] = 88;
    arr[1][0] = 99;
    arr[1][1] = 66;
    arr[2][0] = 85;
    arr[2][1] = 73;

    System.out.println("학생별 국어,자바점수");
    System.out.println("-----------------");
    System.out.println("smart01:"+ arr[0][0] + "," + arr[0][1]);
    System.out.println("smart02:"+ arr[1][0] + "," + arr[1][1]);
    System.out.println("smart03:"+ arr[2][0] + "," + arr[2][1]);

    System.out.println("=================");
    // Type 1
    int[][] arr2 = {
        {77,88},
        {99,66},
        {85,73}

    };
    System.out.println("학생별 국어,자바점수");
    System.out.println("-----------------");
    System.out.printf("smart01 %d,%d %n", arr2[0][0], arr2[0][1]);
    System.out.printf("smart02 %d,%d %n", arr2[1][0], arr2[1][1]);
    System.out.printf("smart03 %d,%d %n", arr2[2][0], arr2[2][1]);

    System.out.println("=================");
    //3 Dimension
    int[][][] arr3 = {
        {
          {98,95},
          {80,97}
        },
        {
          {88,75},
          {85,92}
        }
    };
    System.out.println("반별 국어,자바점수");
    System.out.println("-----------------");
    System.out.printf("A반: "+arr3[0][0][0]+","+arr3[0][0][1]+"\n");


  }
}
