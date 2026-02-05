package model.adt;

import exceptions.AdtException;

/**
 * Generic Stack Interface (ADT).
 *
 * @param <T> The type of elements held in the stack.
 */
public interface MyIStack<T> {
    /**
     * Pops the top element from the stack.
     * @return The element from the top of the stack.
     * @throws AdtException if the stack is empty.
     */
    T pop() throws AdtException;

    /**
     * Pushes an element onto the top of the stack.
     * @param v The element to be pushed.
     */
    void push(T v);

    /**
     * Checks if the stack is empty.
     * @return true if the stack is empty, false otherwise.
     */
    boolean isEmpty();
}
