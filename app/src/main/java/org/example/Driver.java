package org.example;

public class Driver {
    public static void main(String[] args) {
      magazineThingy generator = new magazineThingy();
      String[] text = {"hi"};
      System.out.println(generator.canCreateMessage("hi", text, false));
      System.out.println("'");
    }
}
