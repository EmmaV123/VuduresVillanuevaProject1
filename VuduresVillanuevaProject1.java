import java.util.Scanner;
public class VuduresVillanuevaProject1 {
//Creating Linked List
   static class Node {
      char data;
      Node next;
   
      Node(char data) {
         this.data = data;
         this.next = null;
      }
   }
   //Creating head and tail variables for later use
   static Node head = null;
   static Node tail = null;

   //Main Method; Handles user inputs & method calling
   public static void main (String args[]) {
      //Scanner Object
      Scanner scan = new Scanner(System.in);
      //Prompting user
      System.out.println("infix expression");
      String input = scan.nextLine();
      //Populating Linked List with response
      populateList(input);
      print();
   }  
   //Populates the linked list with input
   public static void populateList(String input) {
      for(int i = 0; i < input.length(); i++) {
         //Makes a node for each character
         Node newNode = new Node(input.charAt(i));
         //Updating head & tail variables
         if(head == null) {
            head = newNode;
            tail = newNode;
         } else {
            tail.next = newNode;
            tail = newNode;
         }
      }
   }
   public static void print() {
      Node cur = head;
      while(cur != null) {
         System.out.print(cur.data);
         cur = cur.next;
      }
   }
}