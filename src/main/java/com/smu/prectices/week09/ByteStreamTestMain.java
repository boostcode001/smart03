package com.smu.prectices.week09;

import java.io.*;

public class ByteStreamTestMain {
  public static void main(String[] args) {
    //checked Exception
    FileInputStream oldIn = null;
    FileOutputStream oldOut = null;

    // {[1]}try ~ catch ~ Finally
    try {
      oldIn = new FileInputStream("./sre/main/java/com/smu/prectices/week09/data/test.txt");
      oldOut = new FileOutputStream("./sre/main/java/com/smu/prectices/week09/data/test-out.txt");

      int c;
      while ((c = oldIn.read()) != -1) { //-1 좀더 공부
        oldOut.write(c);
      }
      System.out.println("[1] FileInputStream / FileOutputStream Test");

    } catch (FileNotFoundException e) {
      e.printStackTrace();
    } finally {
      try {
        if (oldIn != null) {
          oldIn.close();
        }
        if (oldOut != null) {
          oldOut.close();
        }

      } catch (IOException e) {
        e.printStackTrace();
      }
    }

    System.out.println("------------------------------------------------------------------------");

    //{[2]}try ~ with ~ resource

    try (FileInputStream in = new FileInputStream("./sre/main/java/com/smu/prectices/week09/data/test.txt")) {
     // (FileOutputStream out = new FileOutputStream("./sre/main/java/com/smu/prectices/week09/data/test2.txt"))

      int c;
      while ((c = in.read()) != -1) {
        oldOut.write(c);
      }


    } catch (IOException e) {
      e.printStackTrace();
    }

    System.out.println("------------------------------------------------------------------------");

    //[3] Buffered I/O Stream
    try (
        BufferedInputStream in = new BufferedInputStream(
            new FileInputStream("./sre/main/java/com/smu/prectices/week09/data/test.txt"));
        BufferedOutputStream out = new BufferedOutputStream(new BufferedOutputStream("./sre/main/java/com/smu/prectices/week09/data/test2.txt"))
    )

  }catch.(
  IOException e)

  {
    e.printStackTrace();
  }

}
}
