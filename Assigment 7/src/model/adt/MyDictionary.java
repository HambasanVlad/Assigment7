package model.adt;

import exceptions.AdtException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MyDictionary<K, V> implements MyIDictionary<K, V> {
    private final Map<K, V> map;

    public MyDictionary() {
        this.map = new HashMap<>();
    }

    @Override
    public boolean isDefined(K key) {
        return map.containsKey(key);
    }

    @Override
    public V lookup(K key) {
        return map.get(key);
    }

    @Override
    public void put(K key, V value) {
        map.put(key, value);
    }

    @Override
    public void update(K key, V value) throws AdtException {
        if (!map.containsKey(key)) {
            throw new AdtException("Key not found: " + key);
        }
        map.put(key, value);
    }

    @Override
    public void remove(K key) throws AdtException {
        if (!map.containsKey(key)) {
            throw new AdtException("Key not found: " + key);
        }
        map.remove(key);
    }

    @Override
    public Collection<V> values() {
        return map.values();
    }

    @Override
    public Set<K> keys() {
        return map.keySet();
    }

    @Override
    public Map<K, V> getContent() {
        return map;
    }

    @Override
    public MyIDictionary<K, V> deepCopy() {
        MyDictionary<K, V> newDict = new MyDictionary<>();
        for (K key : map.keySet()) {
            newDict.put(key, map.get(key));
        }
        return newDict;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (K key : map.keySet()) {
            sb.append(key.toString()).append(" --> ").append(map.get(key).toString()).append("\n");
        }
        return sb.toString();
    }
}