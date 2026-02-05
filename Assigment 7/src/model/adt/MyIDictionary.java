package model.adt;

import exceptions.AdtException;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public interface MyIDictionary<K, V> {
    boolean isDefined(K key);
    V lookup(K key);
    void put(K key, V value);
    void update(K key, V value) throws AdtException;
    void remove(K key) throws AdtException;
    Collection<V> values();
    Set<K> keys();
    Map<K, V> getContent();
    MyIDictionary<K, V> deepCopy();
    String toString();
}