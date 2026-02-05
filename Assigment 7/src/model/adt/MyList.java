package model.adt;

import java.util.ArrayList;
import java.util.List;

/**
 * Generic List Implementation, wrapping Java's ArrayList.
 *
 * @param <T> The type of elements held in the list.
 */
public class MyList<T> implements MyIList<T> {
    private final List<T> list;


    public MyList() {
        this.list = new ArrayList<>();
    }


    @Override
    public void add(T v) {
        list.add(v);
    }

    // Assuming your internal list is named 'list' or 'output'
    @Override
    public List<T> getList() {
        return this.list;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (T item : list) {
            sb.append(item.toString()).append("\n");
        }
        return sb.toString();
    }
}
