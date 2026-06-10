package utils;

import java.util.Stack;

public class StackSorter {
    public void sortStack(Stack<Integer> stack) {
   
        Stack<Integer> stack2 = new Stack<>();

        while (stack.isEmpty() == false) {
            
            int temp = stack.pop();

            while (stack2.isEmpty() == false) {
                if (stack2.peek() > temp) {
                    stack.push(stack2.pop());
                } else {
                    break; 
                }
            }

            stack2.push(temp);
        }
        while (stack2.isEmpty() == false) {
            stack.push(stack2.pop());
        }
    }

    
}
