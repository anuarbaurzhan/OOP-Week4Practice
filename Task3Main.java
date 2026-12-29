package task3;
public class Task3Main {

    public static void main(String[] args) {

        History history = new History();

        NumberStack stack1 = new NumberStack(history);
        NumberStack stack2 = new NumberStack(history);

        stack1.push(10);
        stack1.push(20);

        stack2.push(30);

        stack1.pop();
        stack2.pop();

        System.out.println("History count: " + history.getCount());
        System.out.println("Last operation: " + history.getLast());
    }
}
