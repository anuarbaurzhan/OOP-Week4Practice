package task3;

public class IntList {
    private int[] data = new int[100];
    private int size;

    public void add(int x) {
        data[size++] = x;
    }

    public int removeLast() {
        return data[--size];
    }

    public int size() {
        return size;
    }
}
