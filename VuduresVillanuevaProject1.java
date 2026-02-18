import java.util.Scanner;

public class VuduresVillanuevaProject1 {
   //Creating a linked list
   static class Node {
      char data;
      Node next;

      Node(char data) {
         this.data = data;
         this.next = null;
      }
   }
   //Static values to edit & reference later
   static Node head = null;
   static Node tail = null;
   static Node top = null;

   public static void main (String args[]) {
      //Scanner object
      Scanner scan = new Scanner(System.in);
      //Prompting user
      System.out.println("infix expression");
      String input = scan.nextLine();
      //Calling populate method
      populateList(input);
      //Calling infix to postfix
      //inToPost();
      inToPre();
      print();
   }

   public static void populateList(String input) {
      //loops through each character in the input
      for(int i = 0; i < input.length(); i++) {
         //Creates a new element for each character
         Node newNode = new Node(input.charAt(i));
         //updating head & tail values
         if(head == null) {
            head = newNode;
            tail = newNode;
         } else {
            tail.next = newNode;
            tail = newNode;
         }
      }
   }
   //Push method
   public static void push(char data) {
      Node newNode = new Node(data);
      newNode.next = top;
      top = newNode;
   }
   //Pop method
   public static char pop() {
      if (top == null)
         return '\0';
      char data = top.data;
      top = top.next;
      return data;
   }
   //Peek method
   public static char peek() {
      if (top == null)
         return '\0';
      return top.data;
   }
   //Is empty method
   public static boolean isEmpty() {
      return top == null;
   }
   //Operator precedence for conversions
   public static int precedence(char op) {
      switch (op) {
         case '+':
         case '-':
            return 1;
         case '*':
         case '/':
            return 2;
         case '^':
            return 3;
      }
      return -1;
   }
   //Method that creates a new element
   public static void addNode(char data) {
      Node newNode = new Node(data);
      if (head == null) {
         head = newNode;
         tail = newNode;
      } else {
         tail.next = newNode;
         tail = newNode;
      }
   }
// Converts infix to prefix
public static void inToPre() {

   //Creating local variables
   Node prev = null;
   Node current = head;
   Node next;
   //Reversing the linked list
   while (current != null) {
      next = current.next;
      current.next = prev;
      prev = current;
      current = next;
   }
   head = prev;

   //Assigning current to head
   current = head;
   //Reversing all parenthesis in the list
   while (current != null) {
      if (current.data == '(')
         current.data = ')';
      else if (current.data == ')')
         current.data = '(';
      current = current.next;
   }

   //Assigning variables the same way as done in inToPost
   current = head;
   head = null;
   tail = null;
   top = null;
   //Looping through the linked list
   while (current != null) {
      //Gets the current character
      char ch = current.data;
      //Pushes if it's a letter or digit
      if (Character.isLetterOrDigit(ch)) {
         addNode(ch);
      }
      else if (ch == '(') {
         //Pushes if open parenthesis
         push(ch);
      }
      else if (ch == ')') {
         //Collapses parenthesis when closed
         while (!isEmpty() && peek() != '(') {
            addNode(pop());
         }
         pop();
      }
      else {
         //Evaluating operator precedence
         while (!isEmpty() &&
               (precedence(peek()) > precedence(ch) ||
               (precedence(peek()) == precedence(ch) && ch == '^'))) {
            addNode(pop());
         }
         push(ch);
      }
      //Next item
      current = current.next;
   }
   //Removes remaining items from the linked list
   while (!isEmpty()) {
      addNode(pop());
   }

   //Changing variables to reverse
   prev = null;
   current = head;
   //Reversing list order
   while (current != null) {
      next = current.next;
      current.next = prev;
      prev = current;
      current = next;
   }
   //Updating head
   head = prev;
}

   //Converts infix to postfix
   public static void inToPost() {
      //Getting front value
      Node current = head;
      head = null;
      tail = null;
      //looping through the linked list
      while (current != null) {
         //temp variable for current element
         char ch = current.data;
         //checks nature of the element
         if (Character.isLetterOrDigit(ch)) {
            //pushing element if char or digit
            addNode(ch);
         }
         else if (ch == '(') {
            //pushes if an open parenthesis
            push(ch);
         }
         else if (ch == ')') {
            //Collapsing the parenthesis from the stack
            while (!isEmpty() && peek() != '(') {
               addNode(pop());
            }
            pop();
         }
         else {
            //checking operator precedence
            while (!isEmpty() && 
                  (precedence(peek()) > precedence(ch) ||
                  (precedence(peek()) == precedence(ch) && ch != '^'))) {
               addNode(pop());
            }
            push(ch);
         }
         //next element
         current = current.next;
      }
      //Removes the remaining operators and adds them to the expression
      while (!isEmpty()) {
         addNode(pop());
      }
   }
   //Arbitrary printing node, remove later
   public static void print() {
      Node cur = head;
      while(cur != null) {
         System.out.print(cur.data);
         cur = cur.next;
      }
   }
}
