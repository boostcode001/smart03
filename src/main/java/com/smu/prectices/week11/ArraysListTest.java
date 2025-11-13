package com.smu.prectices.week11;

import java.util.Arrays;
import java.util.List;

/*
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    Item    Arrays.asList()   List.of()
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    add            O              X
   remove          O              X
   update          O              X
 null(허용여부)    허용          허용불가
*/
public class ArraysListTest {
  public static void main(String[] args) {
    //[1] mutable / immutable
    //(1) Arrays.asList()로 return된 List는 mutable 가능하다.

    //                             index 0 1 2
    List<Integer> list01 = Arrays.asList(1,2,mull);
    list01.set(1,10);
    System.out.println(list01); //[1,10,null]

    //(2) List.of()로 return된  method는 immutable 하다.
    List<Integer> list02 = List.of(1,2,3);
    list02.set(1,10);
    System.out.println(list02); // UnsupportedOperationException

    //[2] null 허용여부 ---> NPE(NullPointerException)

    //(1) Arrays.asList()로 null을 허용한다.
    List<Integer> list03 = Arrays.asList(1,2,null);
    System.out.println(list03); // [1,2,null]


    //(2) List.of()로 내부적으로 parameter에 대한 null 체크를 하고, null X
    List<Integer> list04 = List.of(1,2,null);
    System.out.println(list04); //NullPointerException (NPE)

    //(3) contains() method
    List<Integer> list05 = Arrays.asList(1,2,3);
    System.out.println(list05.contains(5)); //false
    System.out.println(list05.contains(3)); //true

    // (4) List.of() contains() method
    List<Integer> list06 = Arrays.asList(1,2,3);
    System.out.println(list06.contains(null)); //false

    List<Integer> list07 = List.of(1,2,3);
    System.out.println(list07.contains(null)); //NullPointerException

    // [3] reference 유무
    // (1) Arrays.asList()의 object로 add(), remove() 구현할 수 있다.
    // 이유 : call by reference 이기 때문이다.
    // index            0 1 2
    Integer [] arr01 = {1,2,3};
    List<Integer> list001 = Arrays.asList(arr01);

    arr01[0] = 33;
    System.out.println(list001); // {33,2,3}

    //(2) List.of()의 결과는 value를 기반으로 독립적으로 objcet를 만들기 때문이다.
    Integer [] arr02 = {1,2,3};
    List<Integer> list002 = List.of(arr01);

    arr02[0] = 33;
    System.out.println(list002); // [1,2,3]
  }

}
