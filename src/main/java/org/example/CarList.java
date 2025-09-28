package org.example;

public interface CarList<T> extends CarCollection<T>{
    T get(int index);

    boolean add(T car);

    boolean remove(T car);

    boolean removeAt(int index);

    int size();

    void clear();

    boolean contains(T car);

    boolean add(T car, int index);

    boolean isEmpty();

    int indexOf(T car);

    int lastIndexOf(T car);

    T set(int index, T car);
}

