package com.smu.prectices.week10;


import java.util.function.*;

public class FunctionalProgremTest {
  public static void main(String[] args) {

    System.out.println("[1] Anonymous Class"); //
    Supplier<Integer> as = new Supplier<Integer>() {

      //Alt+Insert--->get()


      @Override
      public Integer get() {
        return (int) (Math.random()*10);//<영상 2:51>
      }
    };
    System.out.println(as.get());

    System.out.println("--------------------------------------");

    System.out.println("[2] Consumer Interface");//
    Consumer <Integer> c = i -> System.out.println(i);
    c.accept(33);

    System.out.println("---------------------------------------");

    System.out.println("[3] Supplier Interface"); //
    Supplier<Integer> s = () -> (int) (Math.random()*10);
    System.out.println(s.get());


    System.out.println("---------------------------------------");

    System.out.println("[4] Function Interface"); //
    Function<Integer, Double> f = i -> i / 2.0;
    System.out.println(f.apply(33));

    System.out.println("---------------------------------------");

    System.out.println("[5] Predicate Interface"); // return boolean
    Predicate<Integer> p1 = i -> i ==33;
    System.out.println(p1.test(33));

    Predicate<Integer> p2 = i -> i < 10;
    Predicate<Integer> p3 = i -> i < 20;
    Predicate<Integer> p4 = p1.or(p2.negate().and(p3));
    System.out.println(p4.test(33));

    System.out.println("[6] Unary Operator Interface"); //
    UnaryOperator<Integer> u = i -> i * 10;
    System.out.println(u.apply(5));

    System.out.println("--------------------------------------"); //
    System.out.println("[7] BiConsumer Interface"); //
    BiConsumer<String, Integer> bc1 = (str, i) -> System.out.println(str + ":" + i);
    bc1.accept("Semyung", 33);

    System.out.println("--------------------------------------"); //
    System.out.println("[8] BiFunction Interface"); //
    BiFunction<Integer, Integer, Double> bf = (bfi,bf2) -> bfi /(double) bf2;
    System.out.println(bf.apply(15, 2));

  }
}
