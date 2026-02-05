package model.adt;

import model.value.Value;
import java.util.HashMap;
import java.util.Map;

public class MyHeap implements MyIHeap {
    private Map<Integer, Value> map;
    private int freeLocation;

    public MyHeap() {
        this.map = new HashMap<>();
        this.freeLocation = 1;
    }

    @Override
    public int allocate(Value val) {
        int newLocation = freeLocation++;
        map.put(newLocation, val);
        return newLocation;
    }

    @Override
    public Value get(int address) {
        return map.get(address);
    }

    @Override
    public void put(int address, Value val) {
        map.put(address, val);
    }

    @Override
    public boolean contains(int address) {
        return map.containsKey(address);
    }

    @Override
    public void setContent(Map<Integer, Value> content) {
        this.map = content;
    }

    @Override
    public Map<Integer, Value> getContent() {
        return map;
    }

    @Override
    public String toString() {
        return map.toString();
    }
}