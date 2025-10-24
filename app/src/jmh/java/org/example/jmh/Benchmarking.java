package org.example.jmh;

import org.example.magazineThingy;
import org.openjdk.jmh.annotations.*;
import org.openjdk.jmh.infra.Blackhole;

//import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@State(Scope.Benchmark)
@Fork(value = 1, warmups = 2)
@Warmup(iterations = 2)
public class Benchmarking {
  @Benchmark
  @Timeout(time = 5, timeUnit = TimeUnit.SECONDS)
  public void sayHelloBenchmark(Blackhole bh) {
    magazineThingy generator = new magazineThingy();
    String[] text = {"hi"};
    Boolean output = generator.canCreateMessage("Pride of a Nation, a beast made of ", text, true);
    bh.consume(output);
  }
}
