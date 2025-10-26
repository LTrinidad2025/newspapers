package org.example;

import java.util.*;

public class Driver {
    public static void main(String[] args) {
      magazineThingy generator = new magazineThingy();
      ArrayList<String> text = new ArrayList<String>();
      text.add("hi");
      System.out.println(generator.canCreateMessage("hi", text, false));
      System.out.println("'");
    }
}
