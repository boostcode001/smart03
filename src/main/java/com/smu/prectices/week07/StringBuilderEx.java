package com.smu.prectices.week07;

//Single Thread
// chapter 08 pp.318
public class StringBuilderEx {
  public static void main(String[] args) {
    //index                               0123456
    StringBuilder sb = new StringBuilder("Semyung"); // Constructor
    sb.append("SmartIT!");// Semyung SmartIT! --> string 추가
    sb.insert( 7,"Univ"); // Semyung Univ. SmartIT!
    //                                 0123456789012345678901
    //                   0123456789012345
    sb.delete(7, 12); // Semyung Univ. SmartIT!
    sb.replace(0,5,"Welcome");

    System.out.println(sb.toString());
  }
}
