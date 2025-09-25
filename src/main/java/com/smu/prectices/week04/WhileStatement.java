package com.smu.prectices.week04;

/*
  while문 사용할때 반드시 Infinite Loop 방지
  continue 문도 사용하는 예제
 */

import java.sql.SQLOutput;
import java.util.Scanner;

public class WhileStatement {
  public static void main(String[] args) {
    // 1부터 100까지 총합을 구하는 코드를 작성하세요.
    // 단, 3의 배수를 제외하시오
    // moduleus operator 사용 유무
    // for()문 사용
    // 총합(sum) 초기화
    int sum = 0;
    for(int i = 1; i<=100; i++){
      //3의 배수를 제외하는 로직
      if(i%3==0){
        //
        continue;
      }
      sum += i; // sum = sum + i
    }
    System.out.println("총합: " + sum);

    /*
      [Java print formatting]
      (1) Java % formatting (개발용)
      System.out.println();
      (2) Log Framework (배포용)
      Log4J --> Slf4J

      {Python Print formatting}
      (1) %formatting(5%)
      (2) {}formatting(25%)
      (3) f-string formatting(70%)

     */

    //[중간고사]
    //while문으로 작성하시오.
    System.out.println("-------------------------------------");
    // 2~9단 중에 입력을 받아 해당 구구단을 출력
    // break문을 사용해야한다.
    while (true){
      System.out.println("원하는 구구단을 입력하세요: ");
      Scanner sc = new Scanner(System.in);
      int dan = sc.nextInt();

      if(dan >= 2&&dan <= 9){ // OK
        for(int i=1; i<10; i++){
          System.out.printf("%d X %d = %d/n",dan,i,dan*i);
          break;
        }
      }else{  //NO
        System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
        break;
      }
      sc.close();
    }
  }
}
