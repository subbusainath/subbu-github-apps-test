package dsa.searching;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BinarySearchTest {
    @Test
    void emptyArray() {
        assertEquals(-1, BinarySearch.search(new int[] {}, 1));
    }

    @Test
    void singleElement() {
        assertEquals(0, BinarySearch.search(new int[] {5}, 5));
        assertEquals(-1, BinarySearch.search(new int[] {5}, 3));
    }

    @Test
    void findsFirstMiddleAndLast() {
        int[] nums = {1, 3, 5, 7, 9};
        assertEquals(0, BinarySearch.search(nums, 1));
        assertEquals(3, BinarySearch.search(nums, 7));
        assertEquals(4, BinarySearch.search(nums, 9));
    }

    @Test
    void missingTarget() {
        assertEquals(-1, BinarySearch.search(new int[] {1, 3, 5, 7, 9}, 4));
    }
}
