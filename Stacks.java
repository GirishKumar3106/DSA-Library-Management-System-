package dsaProject1;

public class Stacks {
	private String arr[];
    private int top;
    
    Stacks(int capacity)
    {
    	arr = new String[capacity];
        top = -1;
    }
    
    void push(String val) {
        if (top < arr.length - 1) {
            arr[++top] = val;
        }
    }

    String pop() {
        if (top >= 0) {
            return arr[top--];
        }
        return null;
    }
    
    String peek() {
        if (top >= 0) {
            return arr[top];
        }
        return null;
    }

    boolean isEmpty() {
        return top == -1;
    }

    void clear() {
        top = -1;
    }
	    


}
