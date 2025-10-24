package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CodeTest {
  // This is just an example test file to demonstrate how everything works
  // You should delete this file when you implement your own solution

  @Test
  void textyText() {
    magazineThingy generator = new magazineThingy();
    String[] text = {"1iqh"};
    assertEquals(generator.canCreateMessage("hi1", text, true), true);
  }

  @Test
  void textyText2() {
    magazineThingy generator = new magazineThingy();
    String[] text = {"1Iqh"};
    assertEquals(generator.canCreateMessage("hi1", text, true), false);
  }

  @Test
  void textyText3() {
    magazineThingy generator = new magazineThingy();
    String[] text = {"1Iqh", "i"};
    assertEquals(generator.canCreateMessage("hi1", text, true), true);
  }

  @Test
  void textyText4() {
    magazineThingy generator = new magazineThingy();
    String[] text = {"1Iqh"};
    assertEquals(generator.canCreateMessage("hi1", text, false), true);
  }
}
