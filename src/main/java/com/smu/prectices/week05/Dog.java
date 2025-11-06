package com.smu.prectices.week05;

public class Dog extends Animal {
  @Override
  public void aFunc(){
    System.out.println("강아지 특성으로 행동!!!");
  }
  @Override
  public void bFunc(){
    System.out.println("강아지 같이 움직임...");
  }
  @Override
  public void cFunc(){
    System.out.println("강아지 같은 소리...");
  }
}
