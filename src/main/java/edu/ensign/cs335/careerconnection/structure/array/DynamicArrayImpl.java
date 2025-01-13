package edu.ensign.cs335.careerconnection.structure.array;

import java.util.Arrays; // Import statement added

/**
 * Name: Wan
 * Class: CS335
 * Implementation of the DynamicArray interface.
 * @param <T> The generic type to store in a DynamicArray.
 */
public class DynamicArrayImpl<T> implements DynamicArray<T> {

    /** The underlying array for our dynamic structure. */
    private T[] array;
    /** The current number of elements in use (logical size). */
    private int size;

    /**
     * A divisor used to check whether the array is under 1/4 capacity.
     * This helps us avoid magic numbers.
     */
    private static final int QUARTER_DIVISOR = 4;

    /**
     * Constructor to initialize the dynamic array with the specified capacity.
     * @param capacity the initial capacity of the array
     */
    @SuppressWarnings("unchecked")
    public DynamicArrayImpl(final int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than zero.");
        }
        this.array = (T[]) new Object[capacity];
        this.size = 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int add(final T element) {
        // TODO Implement this method.
        if (size == array.length) {
            resize(array.length * 2);  // Double capacity
        }
        array[size] = element;
        size++;
        return size - 1;  // The index where we inserted
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public T remove(final int index) {
        // TODO Implement this method.
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of bounds.");
        }
        final T removed = array[index];
        // Shift elements left
        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        array[size - 1] = null; // Clear the last element
        size--; // Reduce the size

        // If size < 1/4 capacity, reduce capacity by half
        // (Use QUARTER_DIVISOR instead of raw '4' to fix the magic number warning)
        if (size > 0 && size < array.length / QUARTER_DIVISOR) {
            resize(Math.max(array.length / 2, 1));
        }
        return removed;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void put(final int index, final T element) {
        // TODO Implement this method.
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Index out of capacity bounds.");
        }
        // Per doc: if index >= size, bump size = index+1
        if (index > size) {
            size = index + 1;
        }
        array[index] = element;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public T get(final int index) {
        // TODO Implement this method.
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Index out of bounds.");
        }
        return array[index]; // Return the element at the index
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getNonNullQuantity() {
        // TODO Implement this method.
        int count = 0;
        for (T item : array) {
            if (item != null) {
                count++;
            }
        }
        return count;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getCapacity() {
        // TODO Implement this method.
        return array.length;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isEmpty() {
        // TODO Implement this method.
        // By doc: "Returns true if size is 0."
        return size == 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String toString() {
        // TODO Implement this method.
        final StringBuilder builder = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                builder.append(" -> ");
            }
            // Replace inline ternary with if/else to fix AvoidInlineConditionals
            if (array[i] == null) {
                builder.append("null");
            } else {
                builder.append(array[i].toString());
            }
        }
        return builder.toString();
    }

    /**
     * Resizes the internal array to the specified capacity.
     * @param newCapacity The new capacity of the array.
     */
    private void resize(final int newCapacity) {
        if (newCapacity < size) {
            throw new IllegalStateException("Resize capacity cannot be less than current size.");
        }
        array = Arrays.copyOf(array, newCapacity);
    }
}

