package abstractpack;

public class TestStackAbstract {
    public static void main(String[] args) {
        // StackAbstract stack = new StackAbstract();//cannot instantiate the abstract
        // class
        StackAbstract stack = new StackUsingArray(5);
        stack.push(10);
        stack.displayStack();// display all items
        stack.push(20);
        stack.displayStack();// display all items
        stack.push(30);
        stack.displayStack();// display all items
        stack.push(40);
        stack.displayStack();// display all items
        stack.push(50);
        stack.displayStack();// display all items
        stack.push(60);// STACK OVERFLOW
        stack.displayStack();
        stack.pop();
        stack.displayStack();// display all items
        stack.pop();
        stack.displayStack();// display all items
        stack.pop();
        stack.displayStack();// display all items
        stack.pop();
        stack.displayStack();// display all items
        stack.pop();
        stack.displayStack();// here stack is empty
        stack.pop();// this will cause stack underflow
        stack.displayStack();// display all items
    }
}
