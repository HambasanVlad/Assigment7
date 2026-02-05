package model.adt;

import model.value.Value;
import java.util.Map;

public interface MyIHeap {
    int allocate(Value val);
    Value get(int address);
    void put(int address, Value val);
    boolean contains(int address);
    void setContent(Map<Integer, Value> content);
    Map<Integer, Value> getContent();
}