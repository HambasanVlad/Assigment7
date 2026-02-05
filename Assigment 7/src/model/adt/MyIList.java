package model.adt;

import java.util.List;

/**
 * Generic List Interface (ADT).
 *
 * @param <T> The type of elements held in the list.
 */
public interface MyIList<T> {
    /**
     * Adds an element to the end of the list.
     * @param v The element to be added.
     */
    void add(T v);

    List<T> getList();

}
