import java.util.Stack;

class SpecialStack {
    private Stack<Integer> mainStack;
    private Stack<Integer> minStack;
    private int capacity;

    // Constructor
    public SpecialStack(int capacity) {
        this.capacity = capacity;
        mainStack = new Stack<>();
        minStack = new Stack<>();
    }

    // Push operation
    public void push(int value) {

        if (isFull()) {
            System.out.println("Stack is full");
            return;
        }

        mainStack.push(value);

        // Push into minStack if empty or value <= current min
        if (minStack.isEmpty() || value <= minStack.peek()) {
            minStack.push(value);
        }
    }

    // Pop operation
    public int pop() {

        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        int removed = mainStack.pop();

        // Remove from minStack if needed
        if (removed == minStack.peek()) {
            minStack.pop();
        }

        return removed;
    }

    // minimum element in O(1)
    public int getMin() {

        if (minStack.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }

        return minStack.peek();
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return mainStack.isEmpty();
    }

    // Check if stack is full
    public boolean isFull() {
        return mainStack.size() == capacity;
    }
}


public class Question3 {
    public static void main(String[] args) {

        SpecialStack stack = new SpecialStack(5);

        stack.push(10);
        stack.push(20);
        stack.push(5);
        stack.push(15);

        System.out.println("Minimum element: " + stack.getMin());

        stack.pop();
        stack.pop();

        System.out.println("Minimum element after pops: " + stack.getMin());
    }
}
