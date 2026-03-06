package inheritance;

public class TestStackFinal {
    public static void main(String[] args) {
        Stack.push(10);
        Stack.displayStack();// display all items
        Stack.push(20);
        Stack.displayStack();// display all items
        Stack.push(30);
        Stack.displayStack();// display all items
        Stack.push(40);
        Stack.displayStack();// display all items
        Stack.push(50);
        Stack.displayStack();// display all items
        Stack.push(60);// STACK OVERFLOW
        Stack.displayStack();
        Stack.pop();
        Stack.displayStack();// display all items
        Stack.pop();
        Stack.displayStack();// display all items
        Stack.pop();
        Stack.displayStack();// display all items
        Stack.pop();
        Stack.displayStack();// display all items
        Stack.pop();
        Stack.displayStack();// display all items
        Stack.pop();
        Stack.displayStack();// display all items
    }
}
