package task3;

public class History {

    private int count = 0;
    private String last = "empty";

    public void write(String message) {
        count++;
        last = message;
    }

    public int getCount() {
        return count;
    }

    public String getLast() {
        return last;
    }
}
