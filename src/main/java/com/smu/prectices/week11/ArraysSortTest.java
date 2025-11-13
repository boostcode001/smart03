package com.smu.prectices.week11;

import java.util.Arrays;
import java.util.Collections;

public class ArraysSortTest {
  public static void main(String[] args) {
    //[1] 1차원 배열 정렬
    int [] arr = {3, 6, 1, 2, 7, 0, 4, 8, 5, 9};

    Arrays.sort(arr); // accending
    //[0,1,2,3,4,5,6,7,8,9]
    System.out.println(Arrays.toString(arr));

    // descending
    // static <T> void sort(T[] a, Comparator<? super T> c)
    // static <T> Comparator<T> reverseOrder()
    Integer [] arr01 = {3, 6, 1, 2, 7, 0, 4, 8, 5, 9};
    Arrays.sort(arr01,Collections.reverseOrder());
    System.out.println(Arrays.toString(arr01));

    //[2] 2차원 배열 정렬
    Integer [][] arr02 = { {1,4,2,6,3} , {9,8,7,0,5} };

    // (1) 배열 안에 배열을 지정해주는 방법 : accending
    Arrays.sort(arr02[0]);
    Arrays.sort(arr02[1]);

    System.out.println(Arrays.deepToString(arr02)); //  [[1,2,3,4,6],[0,5,6,8,9]]

    // (2) descending
    Arrays.sort(arr02[0],Collections.reverseOrder());
    Arrays.sort(arr02[1],Collections.reverseOrder());
    System.out.println(Arrays.deepToString(arr02));
  }
}
