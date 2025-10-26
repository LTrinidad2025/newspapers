package org.example.jmh;

import org.example.magazineThingy;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;
import java.util.*;
import java.io.File;
import java.io.FileNotFoundException;

//import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
@Fork(value = 1, warmups = 2)
@Warmup(iterations = 2)
public class Benchmarking {
  @Benchmark
  /*
  @Timeout(time = 5, timeUnit = TimeUnit.SECONDS)
  public void sayHelloBenchmark(Blackhole bh) {
    magazineThingy generator = new magazineThingy();
    String[] text = {"hi"};
    Boolean output = generator.canCreateMessage("Pride of a Nation, a beast made of steel. Bismarck in motion, the king of the ocean, he was made to rule the waves across the Seven seas!", text, true);
    bh.consume(output);
  }*/

  @Timeout(time = 5, timeUnit = TimeUnit.SECONDS)
  public void thisIsGonnaTakeTooLong(Blackhole bh) throws FileNotFoundException {
    File onePlay = new File("othello.txt");
    File otherPlay = new File("romeo_and_juliet.txt");
    Scanner scan1 = null;
    Scanner scan2 = null;
    try{
      scan1 = new Scanner(onePlay);
      scan2 = new Scanner(otherPlay);
      String othello = "";
      while(scan1.hasNextLine()){
        String txt = scan1.nextLine();
        othello = othello + txt;
      }
      ArrayList<String> raj = new ArrayList<String>();
      while(scan2.hasNextLine()){
        raj.add(scan2.nextLine());
      }
      magazineThingy generator = new magazineThingy();
      Boolean output = generator.canCreateMessage(othello, raj, true);
      bh.consume(output);
    }catch (FileNotFoundException e){
      System.err.println("Error: File not found. " + e.getMessage());
    }finally{
      if(scan1 !=  null){scan1.close();}
      if(scan2 !=  null){scan2.close();}
    }
  }
}
