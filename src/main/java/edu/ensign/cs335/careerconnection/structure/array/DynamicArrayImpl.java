package edu.ensign.cs335.careerconnection.structure.array;

/**
 * Name:
 * Class: CS335
 *
 * @param <T>
 */
public class DynamicArrayImpl<T> implements DynamicArray<T> {

    private T[] array;

    public DynamicArrayImpl(int capacity) {
        // Make explicit cast to T for arrays.
        this.array = (T[])new Object[capacity];
    }

    @Override
    public int add(T element) {
        // TODO Implement this method.
        return -1;
    }

    @Override
    public T remove(int index) {

        // TODO Implement this method.

        return null;
    }

    @Override
    public void put(int index, T element) {
        // TODO Implement this method.
    }

    @Override
    public T get(int index) {

        // TODO Implement this method.

        return null;
    }

    @Override
    public int getNonNullQuantity() {

        // TODO Implement this method.

        return -1;
    }

    @Override
    public int getCapacity() {

        // TODO Implement this method.

        return -1;
    }

    @Override
    public boolean isEmpty() {

        // TODO Implement this method.

        return false;
    }

    @Override
    public String toString() {

        // TODO Implement this method.

        return null;
    }
}