public class NumberStack extends IntList {

    public void push(int x) {
        add(x);
    }

    public int pop() {
        return removeLast();
    }
}