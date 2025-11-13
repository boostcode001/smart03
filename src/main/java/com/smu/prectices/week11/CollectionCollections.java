package com.smu.prectices.week11;

/*
 JDK 21 API Documentation
 [1] java.lang.* : 생략가능

 [2] java.util.*
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 (1) Collection : Interface

 (2) Collections Class : Java Collection Framework

 (3) Array(배열)
 -1차원 배열
 -2차원 배열

----------------------Ansi-SQL Hinernate-ORM - Java EE
Read (조회) Retrieve (RAG:Retrieval-Augmented Generator) (속도중요)
-전체조회 - SELETE*FROM table_name;
-한건조회 - SELETE*FROM table_name WHERE id;
~~~~~~~~~~~~~~~~~~
Create (추가) INSERT
Update (변경) UPDATE
Delete (삭제) DELETE
----------------------------------
[ Normalization : 정규화 ]
left join/right join/full join

~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    Item    Arrays.asList()   List.of()
~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
    add           X              X
  remove          X              X
  update          O              X
 null(허용여부)    허용          허용불가


// Arrays.asList()와 List.of() 차이점
** List.of()
static <E> List<E> of()

 (4) Arrays Class : java.util.*
 static <T> List<T> asList(T... a)

 *** Arrays.asList()
 1) Big Data,Dynamic data일 때 사용.
 2)

 *** List.of() ---> factory Pattern
 1) Small Data, immutable data을 사용.
 2) field 기반 구현,
 3)

 */

import java.util.Arrays;

public class CollectionCollections {
  public static void main(String[] args) {
    //[1] 1차원 배열
    int [] arr = {0,1,2,3,4,5,6,7,8,9};
    //System.out.println(arr);// [I@b4c966a
    System.out.println(Arrays.toString(arr));//[0,1,2,3,4,5,6,7,8,9]

    //[2] 2차원 배열(중요)
    int [][] arr2 = {{0,1,2,3},{5,6,7,8}};
    System.out.println(Arrays.toString(arr2));//[[I@b4c966a,[I@2f4d3709]

    //2차원 배열을 출력할 때
    //(1) 배열 안에 배열을 지정해 주는 방법
    System.out.println(Arrays.toString(arr2[0])); // [0,1,2,3]
    System.out.println(Arrays.toString(arr2[1])); // [5,6,7,8]

    //(2) deetToString() method를 사용해야 한다.
    System.out.println(Arrays.deepToString(arr2)); // [[0,1,2,3],[5,6,7,8]]

  }
}
