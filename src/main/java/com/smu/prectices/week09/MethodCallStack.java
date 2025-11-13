package com.smu.prectices.week09;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class MethodCallStack {
  //[1] go() method에서 Exception Handling을 처리
  public void go(){
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
  }
}
