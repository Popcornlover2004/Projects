// Name: Sierra Hardy
// Assignment: IntArray class (reverse engineering)

import java.util.Arrays;

public class IntArray {
    private int length;
    private int[] myArray;

    public IntArray(int l) {
        length = l;
        myArray = new int[length];
    }

    public void clear() {
        length = 0;
        myArray = new int[0];
    }

    public void fillRand() {
        for (int i = 0; i < length; i++) {
            myArray[i] = (int) (Math.random() * 6) + 1;
        }
    }

    public int get(int element) {
        return myArray[element];
    }

    public boolean isEmpty() {
        return length == 0;
    }

    public void set(int element, int newValue) {
        myArray[element] = newValue;
    }

    public int size() {
        return length;
    }

    public void sort() {
        Arrays.sort(myArray);
    }

    public String toString() {
        String result = "";
        for (int i = 0; i < length; i++) {
            result += myArray[i] + " ";
        }
        return result;
    }
}