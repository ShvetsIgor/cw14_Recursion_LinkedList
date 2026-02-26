package lists;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListPerformanceTest {

    static void main(String[] args) {

        List<Integer> arList = new ArrayList<>();
        List<Integer> linList = new LinkedList<>();

        int size = 100_000;

        for (int i = 1; i <= size; i++) {
            arList.add(i);
            linList.add(i);
        }

        testAddAtIndex(arList, 0, 10, "array");
        testAddAtIndex(linList, 0, 10, "linked");

        testAddAtIndex(arList, size/2, 10, "array");
        testAddAtIndex(linList, size/2, 10, "linked");

        testAddAtIndex(arList, size, 10, "array");
        testAddAtIndex(linList, size, 10, "linked");


    }

    public static void testAddAtIndex(List<Integer> list, int index, int value, String name) {

        long start = System.nanoTime();

        list.add(index, value);
        System.out.println(name + " insert by index " + index + " - " + (System.nanoTime() - start));

    }
}
