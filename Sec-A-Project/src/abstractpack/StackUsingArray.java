package abstractpack;

public class StackUsingArray extends StackAbstract {
    private int maxSize;
    private int[] stackArray;
    private int top;

    public StackUsingArray(int size) {
        this.maxSize = size;
        this.stackArray = new int[maxSize];
        this.top = -1;
    }

    @Override
    public void push(int item) {
        if (!isFull()) {
            stackArray[++top] = item;
        } else {
            System.out.println("Stack Overflow");
        }
    }

    @Override
    public int pop() {
        if (!isEmpty()) {
            return stackArray[top--];
        } else {
            System.out.println("Stack Underflow");
            return -1; // Return -1 to indicate stack is empty
        }
    }

    @Override
    public void displayStack() {
        if (!isEmpty()) {
            System.out.print("Stack: ");
            for (int i = top; i >= 0; i--) {
                System.out.print(stackArray[i] + " ");
            }
            System.out.println();
        } else {
            System.out.println("Stack is empty");
        }
    }

    @Override
    public boolean isEmpty() {
        return (top == -1);
    }

    @Override
    public boolean isFull() {
        return (top == maxSize - 1);
    }

    @Override
    public int peek() {
        if (!isEmpty()) {
            return stackArray[top];
        } else {
            System.out.println("Stack is empty");
            return -1; // Return -1 to indicate stack is empty
        }
    }

}
