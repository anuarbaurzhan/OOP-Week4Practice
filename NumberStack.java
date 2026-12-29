package task3;

public class NumberStack {

    private IntList list = new IntList();
    private History history;

    public NumberStack(History history) {
        this.history = history;
    }

    public void push(int x) {
        list.add(x);
        history.write("Pushed: " + x);
    }

    public int pop() {
        int value = list.removeLast();
        history.write("Popped: " + value);
        return value;
    }

    public int size() {
        return list.size();
    }
}