package solutions;

import java.util.Stack;

public class Solution5 {
    //Use  Collection Classes to store Integers .Create some methods for following functionalities.
    //a. Include functions for pushing elements onto the stack.
    //b. popping elements from the stack.
    //c.checking if the stack is empty.
    public static void main(String[] args) {
        classCreate();
    }

    //input - Integer
    //output - 10
    public static void classCreate() {
    }

    public static class IntegerStack {
        private Stack<Integer> stack;

        public IntegerStack() {
            this.stack = new Stack<>();
        }

        // Method to push an element onto the stack
        public void push(int element) {
            stack.push(element);
            System.out.println("Element pushed: " + element);
        }

        // Method to pop an element from the stack
        public void pop() {
            if (isEmpty()) {
                System.out.println("Stack is empty. Cannot pop element.");
            } else {
                int poppedElement = stack.pop();
                System.out.println("Popped element: " + poppedElement);
            }
        }

        // Method to check if the stack is empty
        public boolean isEmpty() {
            return stack.isEmpty();
        }

        // Method to display the stack elements
        public void display() {
            if (isEmpty()) {
                System.out.println("Stack is empty.");
            } else {
                System.out.println("Stack elements: " + stack);
            }
        }

        public static void main(String[] args) {
            IntegerStack integerStack = new IntegerStack();

            integerStack.push(10);
            integerStack.push(20);
            integerStack.push(30);

            integerStack.display();

            integerStack.pop();
            integerStack.pop();

            integerStack.display();

            integerStack.pop();
            integerStack.pop();
        }
    }
}
