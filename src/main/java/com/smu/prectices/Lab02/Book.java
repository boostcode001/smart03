package com.smu.prectices.Lab02;

public class Book implements Comparable<Book> {
  private int no;
  private String title;

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public int getNo() {
    return no;
  }

  public void setNo(int no) {
    this.no = no; //클래스 필드의 것
  }



  //

  //Book Constructor
  public Book(int no, String title) {
    this.no = no;
    this.title = title;
  }

  //나의 Business Logic 기술
  // no(번호) 내림차순(decending) 정렬, title(제목) 오름차순(accending) 정렬
  @Override
  public int compareTo(Book book) {
    int result = Integer.valueOf(no).compareTo(book.getNo())*-1;
    if (result == 0)
      result = title.compareTo(book.getTitle());
    return result;
  }
}
