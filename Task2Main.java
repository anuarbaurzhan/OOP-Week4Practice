package task2;

public class Task2Main {

    public static void main(String[] args) {

        NumberStack stack = new NumberStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack size: " + stack.size());

        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());
        System.out.println("Pop: " + stack.pop());

        System.out.println("Final size: " + stack.size());
    }
}
