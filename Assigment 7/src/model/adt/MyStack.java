package model.adt;

import exceptions.AdtException;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Generic Stack Implementation, wrapping Java's ArrayDeque.
 *
 * @param <T> The type of elements held in the stack.
 */
public class MyStack<T> implements MyIStack<T> {
    // A Deque (Double-Ended Queue) is used to implement a Stack.
    private final Deque<T> stack;

    public MyStack() {
        this.stack = new ArrayDeque<>();
    }

    @Override
    public T pop() throws AdtException {
        if (stack.isEmpty()) {
            throw new AdtException("Stack is empty. Cannot pop.");
        }
        return stack.pop();
    }

    @Override
    public void push(T v) {
        stack.push(v);
    }

    @Override
    public boolean isEmpty() {
        return stack.isEmpty();
    }

    @Override
    public String toString() {
        // We want to print the stack from top to bottom
        StringBuilder sb = new StringBuilder();
        for (T item : stack) {
            sb.append(item.toString()).append("\n");
        }
        return sb.toString();
    }
}
