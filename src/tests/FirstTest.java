package tests;

import static org.junit.Assert.*;
import org.junit.Test;

import sortingHW.SortableLinkedList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class FirstTest {
    public static final Random rand = new Random();

    @Test
    public void testEmptyList() {
        SortableLinkedList<Integer> list = new SortableLinkedList<Integer>();
        list.insertionSortList();

        String result = list.toString();
        String expectedResult = "";

        assertEquals("Empty list should be empty after sorting.", expectedResult, result);
    }

    @Test
    public void testSingleElementList() {
        SortableLinkedList<Integer> list = new SortableLinkedList<Integer>();
        list.add(42);
        list.insertionSortList();

        String result = list.toString();
        String expectedResult = "42";

        assertEquals("Single element list should remain unchanged after sorting.", expectedResult, result);
    }

    @Test 
    public void testInOrderList() {
        SortableLinkedList<Integer> list = new SortableLinkedList<Integer>();
        for (int i = 1; i <= 10; i++) {
            list.add(i);
        }
        list.insertionSortList();

        String result = list.toString();
        String expectedResult = "1 2 3 4 5 6 7 8 9 10";

        assertEquals("In-order list should remain unchanged after sorting.", expectedResult, result);
    }

    @Test
    public void testReverseOrderList() { 
        SortableLinkedList<Integer> list = new SortableLinkedList<Integer>();
        for (int i = 10; i >= 1; i--) {
            list.add(i);
        }
        list.insertionSortList();

        String result = list.toString();
        String expectedResult = "1 2 3 4 5 6 7 8 9 10";

        assertEquals("Reverse-order list should be sorted in ascending order.", expectedResult, result);
    }

    @Test
    public void testDuplicates() {
        SortableLinkedList<Integer> list = new SortableLinkedList<Integer>();
        list.add(2);
		list.add(3);
		list.add(1);
		list.add(2);
		list.add(2);
		list.add(3);
		list.add(1);

        list.insertionSortList();

        String result = list.toString();
        String expectedResult = "1 1 2 2 2 3 3";

        assertEquals("List with duplicates should be sorted correctly.", expectedResult, result);
    }

    @Test
    public void testRandomList() {
        for (int t=0; t<=100; t++) {
			StringBuffer buf = new StringBuffer();
			ArrayList<Integer> list = new ArrayList<Integer>();
			int len = rand.nextInt(1000);
			for (int i=0; i<len; i++) {
				list.add(i);
				buf.append(i + " ");
			}
			Collections.shuffle(list);

			SortableLinkedList<Integer> dllist = new SortableLinkedList<Integer>();
			for (int v : list) {
				dllist.add(v);
			}
			
			dllist.insertionSortList();
			
			String result = dllist.toString();
			String expResult = buf.toString().trim();
			
			assertEquals("Randomly generated list not properly sorted", expResult, result);
        }
    }
}