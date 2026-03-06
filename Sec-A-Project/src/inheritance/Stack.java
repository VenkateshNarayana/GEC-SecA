package inheritance;

public final class Stack {
    private static int MAX = 5;
    private static int[] stack = new int[MAX];
    private static int top = -1;

    // operations - push,pop,peek,isEmpty,isFull,displayStack
    public static boolean isFull() {
        return (top == MAX - 1);
    }

    public static boolean isEmpty() {
        return (top == -1);
    }

    public static void push(int data) {
        if (!isFull()) {
            stack[++top] = data;
        } else {
            System.out.printf("\nStack is FULL!!!(OVERFLOW)");
        }
    }

    public static int pop() {
        if (!isEmpty()) {
            int popItem = stack[top--];
            return popItem;
        } else {
            System.out.printf("\nStack is Empty(UNDERFLOW)!!!!");
            return -1;
        }
    }

    public static int peek() {
        return stack[top];
    }

    public static void displayStack() {
        System.out.printf("\nMyStack(CAPACITY:%d,CURRENT:%d)[", MAX, top);
        for (int i = top; i >= 0; i--) {
            System.out.printf("<-%d", stack[i]);
        }
        System.out.printf("]");
    }

}
