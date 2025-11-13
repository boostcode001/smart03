package com.smu.prectices.week11;

import java.util.Arrays;
import java.util.Comparator;

public class ComparatorTest {
  public static void main(String[] args) {
    int[][] arr3 = {{4, 3000}, {0,  1000},  {2, 4000},  {3 ,  2000},  {1, 5000}};
    //int compare(T o1,T o2)
    //(1)의 경우
    //음수 : o1 앞에 온다.
    //0   : 배열 순서를 변경하지 않는다.
    //양수 : o2 앞에 온다.
    Arrays.sort(arr3, new Comparator<int[]>() {
      @Override
      public int compare(int[] o1, int[] o2) {
     // return o1[0]; - o2[0];     // (1) o index로 accending
     // return o1[1] - o2[1];      // (2) 1 index로 accending
     // return o2[0] - o1[0];      // (3) 0 index로 decending
        return o2[1] - o2[1];      // (4) 1 index로 desending
      }
    });
    System.out.println(Arrays.deepToString(arr3));
    //  (1)[[0, 1000], [1, 5000], [2, 4000], [3, 2000], [4, 3000]]
    //  (2)[[0, 1000], [3, 2000], [4, 3000], [2, 4000], [1, 5000]]
    //  (3)[[4, 3000], [3, 2000], [2, 4000], [1, 5000], [0, 1000]]
    //  (4)[[1, 5000], [2, 4000], [4, 3000], [3, 2000], [0, 1000]]
  }
}
