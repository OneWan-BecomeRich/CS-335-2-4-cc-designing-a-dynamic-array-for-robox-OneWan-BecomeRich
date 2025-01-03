package edu.ensign.cs335.careerconnection.structure.array;

/**
 * Interface declaring the methods to be implemented in the concrete instance of DynamicArray.
 * @param <T> The generic type to stored in a DynamicArray.
 */
public interface DynamicArray<T> {

    /**
     * Adds an element to the dynamic array at the next open position in the array.  If the array is full,
     *  resize the array with a capacity of double of the previous capacity.
     * @param element The element to add.
     * @return The position of the element within the array.
     */
    int add(final T element);

    /**
     * Removes an element from the array at the provided index and returns it.  NOTE: As the element at the index is removed,
     *  all subsequent values will be slide down one position in the backer array.  If the count of non-null values is less than
     *  1/2 of the capacity of the array, reduce the size by 1/2.
     * @param index The position in the array.  Be sure to watch and throw appropriate exception if it is outside the capacity.
     * @return The value of the element T at the given index OR null if nothing at the given index.
     */
    T remove(final int index);

    /**
     * Replace or add an element T at the specified index.  If there is already an element at the given index, overwrite the value.
     *  If the element is outside the size of the array, be sure to throw an appropriate exception.  This method does NOT
     *  resize the array.
     * @param index The position at which to place the element.
     * @param element The element T to place at the given index.
     */
    void put(final int index, T element);

    /**
     * Returns the element at the given index (but does not remove it from the Array).  If the index it outside the
     * array size, be sure to throw an appropriate exception.
     * @param index The index of the element to return.
     * @return The element T
     */
    T get(final int index);

    /**
     * Returns the total number of elements T currently contained in the dynamic array.
     * @return The quantity of elements in the dynamic array that are NOT null.
     */
    int getNonNullQuantity();

    /**
     * Returns the maximum number of potential elements T that can be held in the array.
     * @return The max count of positions (null or non-null) currently in the array.
     */
    int getCapacity();

    /**
     * Returns true if the size is 0.  ELse false.
     * @return True if the size is 0, else false.
     */
    boolean isEmpty();

    /**
     * Returns the String representation of the Array in the format of:
     * [Val1], [Val2], [Val3],..., [ValN]
     */
    String toString();
}