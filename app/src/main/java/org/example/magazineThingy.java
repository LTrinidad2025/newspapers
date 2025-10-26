package org.example;
import java.util.ArrayList;
import java.util.HashMap;
//import java.util.LinkedList;
//import java.util.Queue;
import java.util.Stack;


public class magazineThingy {
  // This is just an example class to demonstrate how everything works
  // You should delete this file when you implement your own solution

  public boolean canCreateMessage(String message, ArrayList<String> articles, boolean caseSeisitve){
    //if caseSensitive is false, then the function won't be picky on lower/upper case letters. (a = A)
    //If true, then it will be. (a =/= A)

    HashMap<String, String> words = new HashMap<String, String>(); //Creates the Hash Map
    Stack<String> articleWords1 = new Stack<>(); // All characters in "message" are put in
    //a stack, where each character will be removed from the list, starting with the last
    //element of the String.
    String temp;

    if(!caseSeisitve){
      temp = message.toLowerCase();
      message = temp;
    }

    if(articles.size() == 0){
      return false; //Obviously the function can't recreate the message from nothing, so the
      //Function ends early if this is the case.
    }//This is just an O(1) operation as it just detects if "articles" has anything or not.

    for(int i = 0; i < message.length(); i++){
      articleWords1.add(String.valueOf((message.charAt(i))));
    }//This is an O(n) operation since the text is being "chopped" into different elements.


    String longword = ""; //This will combine all the words in the "articles" array.

    for(int i = 0; i < articles.size(); i ++){
      longword = longword + articles.get(i);
    }//This is an O(n) operation as it combines every word in the array via iteraion.

    if(!caseSeisitve){
      temp = longword.toLowerCase();
      longword = temp;
    }

    //longword is then placed into an array list
    ArrayList<String> arr = new ArrayList<String>();
    for(int i = 0; i < longword.length(); i++){
      arr.add(String.valueOf(longword.charAt(i)));
    }//An O(n) operation as it iterates through "longword".

    //
    while(!articleWords1.isEmpty()){
      if(arr.indexOf(articleWords1.peek()) <= -1){
        return false;
      }else if(articleWords1.peek().equals(" ")){
        words.put(" ", articleWords1.pop());
      }else{
        words.put(arr.remove(arr.indexOf(articleWords1.peek())), articleWords1.pop());
      }
      //This entire process is an o(n) operation due to iteration, or an O(1) operation if there are
      //no characters that match with whatever is the message.
    }
    return true;
    //In total, this should be an O(n) function.
  }
}
