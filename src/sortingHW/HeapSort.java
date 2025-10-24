package sortingHW;

import java.util.Random;
import java.util.Arrays;

public class HeapSort {
    public static void heapSort(Integer[] values) {
        throw new UnsupportedOperationException("Not yet implemented.");
    }

    public static void main(String[] args) {
        int size = 20;
        Random rand = new Random();
        Integer[] list = new Integer[size];

        for(int i = 0; i < list.length; i++) {
            list[i] = rand.nextInt(100);
        }

        System.out.println("Unsorted list: " + Arrays.toString(list));
        heapSort(list);
        System.out.println("Sorted list: " + Arrays.toString(list));
    }
}
