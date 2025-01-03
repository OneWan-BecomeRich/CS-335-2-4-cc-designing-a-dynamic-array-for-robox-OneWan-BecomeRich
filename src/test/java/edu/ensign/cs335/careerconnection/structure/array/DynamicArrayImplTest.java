package edu.ensign.cs335.careerconnection.structure.array;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DynamicArrayImplTest extends Assertions {

    private static final int DEFAULT_CAPACITY = 15;

    private DynamicArray<String> stringDynamicArray;

    @BeforeEach
    void setup() {
        this.stringDynamicArray = new DynamicArrayImpl<>(DEFAULT_CAPACITY);
    }

    @Test
    public void testConstructorInvalidArgs1() {
        assertThrows(IllegalArgumentException.class, () -> new DynamicArrayImpl<String>(-1));
    }

    @Test
    public void testConstructorInvalidArgs2() {
        assertThrows(IllegalArgumentException.class, () -> new DynamicArrayImpl<String>(0));
    }

    @Test
    public void testConstructorValidArg() {
        assertNotNull(this.stringDynamicArray);
        assertEquals(DEFAULT_CAPACITY, this.stringDynamicArray.getCapacity());
        assertEquals(0, this.stringDynamicArray.getNonNullQuantity());
    }

    @Test
    public void testAddWithinCapacity() {
        populateArray(15);

        assertEquals(DEFAULT_CAPACITY, this.stringDynamicArray.getCapacity());
        assertEquals(15, this.stringDynamicArray.getNonNullQuantity());
    }

    @Test
    public void testAddWithExceedingCapacity() {
        populateArray(16);

        assertEquals(30, this.stringDynamicArray.getCapacity());
        assertEquals(16, this.stringDynamicArray.getNonNullQuantity());
    }

    @Test
    public void testRemoveWithInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> this.stringDynamicArray.remove(99));
    }

    @Test
    public void testRemoveWithValidIndex() {
        this.populateArray(15);
        assertEquals("5", this.stringDynamicArray.remove(5));
        assertEquals("14", this.stringDynamicArray.remove(13));
        assertEquals("2", this.stringDynamicArray.remove(2));
        assertEquals("7", this.stringDynamicArray.remove(5));
        assertEquals("1", this.stringDynamicArray.remove(1));
        assertEquals("0", this.stringDynamicArray.remove(0));
        assertEquals("6", this.stringDynamicArray.remove(2));
        assertEquals("4", this.stringDynamicArray.remove(1));
        assertEquals("3", this.stringDynamicArray.remove(0));
        assertEquals(6, this.stringDynamicArray.getNonNullQuantity());
        assertEquals(7, this.stringDynamicArray.getCapacity());
    }

    @Test
    public void testRemoveForAllElementsEnsureNonZeroSize() {
        this.populateArray(15);
        assertEquals("14", this.stringDynamicArray.remove(14));
        assertEquals("13", this.stringDynamicArray.remove(13));
        assertEquals("12", this.stringDynamicArray.remove(12));
        assertEquals("11", this.stringDynamicArray.remove(11));
        assertEquals("10", this.stringDynamicArray.remove(10));
        assertEquals("9", this.stringDynamicArray.remove(9));
        assertEquals("8", this.stringDynamicArray.remove(8));
        assertEquals("7", this.stringDynamicArray.remove(7));
        assertEquals("6", this.stringDynamicArray.remove(6));
        assertEquals("5", this.stringDynamicArray.remove(5));
        assertEquals("4", this.stringDynamicArray.remove(4));
        assertEquals("3", this.stringDynamicArray.remove(3));
        assertEquals("2", this.stringDynamicArray.remove(2));
        assertEquals("1", this.stringDynamicArray.remove(1));
        assertEquals("0", this.stringDynamicArray.remove(0));

        assertEquals(7, this.stringDynamicArray.getCapacity());
    }

    @Test
    public void testPutWithInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> this.stringDynamicArray.put(99, "1"));
        assertTrue(this.stringDynamicArray.isEmpty());
    }

    @Test void testPutWithValidIndex() {
        this.stringDynamicArray.put(4, "George");
        assertEquals(15, this.stringDynamicArray.getCapacity());
        assertEquals(1, this.stringDynamicArray.getNonNullQuantity());
        assertEquals("George", this.stringDynamicArray.get(4));
        assertFalse(this.stringDynamicArray.isEmpty());
    }

    @Test
    public void testGetWithInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> this.stringDynamicArray.get(99));
        assertTrue(this.stringDynamicArray.isEmpty());
    }

    @Test
    public void testGetWithValidIndexNullValue() {
        assertNull(this.stringDynamicArray.get(0));
        assertTrue(this.stringDynamicArray.isEmpty());
    }

    @Test
    public void testGetWithValidIndexNonNullValue() {
        this.populateArray(2);
        assertEquals("1", this.stringDynamicArray.get(1));
        assertEquals(2, this.stringDynamicArray.getNonNullQuantity());
        assertEquals(15, this.stringDynamicArray.getCapacity());
        assertFalse(this.stringDynamicArray.isEmpty());
    }

    @Test
    public void testToStringWithoutNulls() {
        this.populateArray(15);
        assertEquals(
                "0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> 10 -> 11 -> 12 -> 13 -> 14"
                , this.stringDynamicArray.toString());
    }

    @Test
    public void testToStringWithNulls() {
        this.populateArray(10);
        this.stringDynamicArray.put(12, "12");
        this.stringDynamicArray.put(14, "14");
        assertEquals(
                "0 -> 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7 -> 8 -> 9 -> null -> null -> 12 -> null -> 14"
                , this.stringDynamicArray.toString());
    }

    private void populateArray(int count) {

        for (int i = 0; i < count; i++) {
            this.stringDynamicArray.add(Integer.toString(i));
        }
    }
}