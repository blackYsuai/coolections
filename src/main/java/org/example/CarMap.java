package org.example;

import java.util.List;
import java.util.Set;

public interface CarMap<T, V> {
    void put(T key, V value);

    V get(T kee);

    Set<T> keySet();

    List<V> values();

    boolean remove(T key);

    int size();

    void clear();

    boolean containsKey(T key);

    boolean containsValue(V value);

    V replace(T key, V Entry);
}
