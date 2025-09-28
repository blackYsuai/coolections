package org.example;

import java.util.*;

public class CarHashMap<T, V> implements CarMap<T, V> {
    private static final int INITIAL_CAPACITY = 16;
    private static final double LOAD_FACTOR = 0.75;

    private Object[] array = new Object[INITIAL_CAPACITY];
    private int size = 0;

    @Override
    public void put(T key, V value) {
        if (size >= array.length * LOAD_FACTOR) {
            increaseArray();
        }

        boolean put = put(key, value, array);
        if (put) {
            size++;
        }
    }

    private boolean put(T key, V value, Object[] dst) {
        int position = getElementPosition(key, dst.length);
        Entry existedElement = (Entry) dst[position];
        if (existedElement == null) {
            Entry entry = new Entry(key, value, null);
            dst[position] = entry;
            return true;
        } else {
            while (true) {
                if (existedElement.key.equals(key)) {
                    existedElement.value = value;
                    return false;
                }
                if (existedElement.next == null) {
                    existedElement.next = new Entry(key, value, null);
                    return true;
                }
                existedElement = existedElement.next;
            }
        }
    }

    @Override
    public V get(T key) {
        int position = getElementPosition(key, array.length);
        Entry exstedElement = (Entry) array[position];
        while (exstedElement != null) {
            if (exstedElement.key.equals(key)) {
                return exstedElement.value;
            }
            exstedElement = exstedElement.next;
        }
        return null;
    }

    @Override
    public Set<T> keySet() {
        Set<T> result = new HashSet<>();
        for (Object entry : array) {
            Entry existedElement = (Entry) entry;
            while (existedElement != null) {
                result.add(existedElement.key);
                existedElement = existedElement.next;
            }
        }
        return result;
    }

    @Override
    public List<V> values() {
        List<V> result = new ArrayList<>();
        for (Object entry : array) {
            Entry existedElement = (Entry) entry;
            while (existedElement != null) {
                result.add(existedElement.value);
                existedElement = existedElement.next;
            }
        }
        return result;
    }

    @Override
    public boolean remove(T key) {
        int position = getElementPosition(key, array.length);
        Entry exstedElement = (Entry) array[position];
        if (exstedElement != null && exstedElement.key.equals(key)) {
            array[position] = exstedElement.next;
            size--;
            return true;
        } else {
            while (exstedElement != null) {
                Entry nextElement = exstedElement.next;
                if (nextElement == null) {
                    return false;
                }
                if (nextElement.key.equals(key)) {
                    exstedElement.next = nextElement.next;
                    size--;
                    return true;
                }
                exstedElement = exstedElement.next;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        array = new Object[INITIAL_CAPACITY];
        size = 0;
    }

    @Override
    public boolean containsKey(T key) {
        int position = getElementPosition(key, array.length);
        Entry existedElement = (Entry) array[position];
        if (existedElement == null) {
            return false;
        } else {
            while (true) {
                if (existedElement.key.equals(key)) {
                    return true;
                }
                if (existedElement.next == null) {
                    return false;
                }
                existedElement = existedElement.next;
            }
        }
    }


    @Override
    public boolean containsValue(V value) {
        for (Object entry : array) {
            Entry existedElement = (Entry) entry;
            while (existedElement != null) {
                if (existedElement.value.equals(value)) {
                    return true;
                }
                existedElement = existedElement.next;
            }
        }
        return false;
    }

    @Override
    public V replace(T key, V Entry) {
        if (containsKey(key)) {
            V value = get(key);
            put(key,Entry);
            return value;
        }
        return null;
    }

    private int getElementPosition(T carOwner, int arrayLength) {
        return Math.abs(carOwner.hashCode() % arrayLength);
    }

    private void increaseArray() {
        Object[] newArray = new Object[array.length * 2];
        for (Object entry : array) {
            Entry existedElement = (Entry) entry;
            while (existedElement != null) {
                put(existedElement.key, existedElement.value, newArray);
                existedElement = existedElement.next;
            }
        }
        array = newArray;
    }

    private class Entry {
        private T key;
        private V value;
        private Entry next;

        public Entry(T key, V value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
