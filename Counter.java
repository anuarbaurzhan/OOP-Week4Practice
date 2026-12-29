
package task4;

public class Counter {
    private int value;

    public Counter(int start) {
        value = start;
    }

    protected void add(int x) {
        value += x;
    }

    public void increment() {
        add(1);
    }

    public int getValue() {
        return value;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + value;
    }
}

