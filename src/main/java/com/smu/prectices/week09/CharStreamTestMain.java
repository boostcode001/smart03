package com.smu.prectices.week09;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

public class CharStreamTestMain {
  public static void main(String[] args) {


    // [1] InputStreamReader / OutputStreamWriter
    try(
        InputStreamReader in = new InputstreamReader(new FileInputStream("./sre/main/java/com/smu/prectices/week09/data2/smart-in.txt"));

        )

    }catch(IOException e){
    e.printStackTrace();
  }

  }
}
