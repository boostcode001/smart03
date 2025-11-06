package com.smu.prectices.week07;

/*
  - this(Same Class)
  - super
  - this()
  - super()
 */
/*
// process vs thread
  [선행학습]
  (1) Thread (2가지 방법)
    -Thread Class
    -Runnable Interface
  ### Thread Life Cycle
  ### Asynchronous vs Synchronous
  ### Blocking <---> Non-Blocking
  (2) Lambda Experession(->)vs JavaScript(=>)
  (3) Exception Handling(예외 처리) <-- Error 정의 --> thows
  (4) Collection
  ----------------------------------------------
  [1] StringBuilder (Single Thread)
  [2] StringBuffer (Multi-Thread)
            [1]            [2]
  동기화: 동기화(X)        동기화(O)
  성능:    빠르다.      느리지만 안전하다.
  환경: Single-thread   multi-thread

 */

/*
Builder Pattern --> method Chaining
@builder
 */

public class StringTest {
  public static void main(String[] args) {
    //[2] StringBuffer (Multi-Thread)
    StringBuffer sf = new StringBuffer();   //default structor

    // Thread 1
    Thread thread1 = new Thread(()->{
      for(int i=0;i<100;i++){
        sf.append("SMU");

      }
    });

    // Thread 2
    Thread thread2 = new Thread(()->{
      for(int i=0;i<100;i++){
        sf.append("Smart");

      }
    });
    thread1.start();
    thread2.start();

    /*
    [1] try ~ catch ~ ...~ finally

    [2] try ~ resource
     */
    try{
      thread1.join();
      thread2.join();
    }catch (Exception e){
      e.printStackTrace();
    }
    System.out.println("최종 크기: "+ sf.length());


  }
}
