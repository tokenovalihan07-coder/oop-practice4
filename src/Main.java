public class Main {
    static final int D = 7; // Replace with last digit of your student ID

    public static void main(String[] args) {
        History h = new History();
        NumberStack a = new NumberStack("A", h);
        NumberStack b = new NumberStack("B", h);
        a.push(D);
        a.push(D + 5);
        b.push(40);
        System.out.println(a.peek());
        System.out.println(a.size());
        System.out.println(b.size());
        System.out.println(h.getLast());
        b.push(a.pop());
        System.out.println(b.peek());
        System.out.println(h.getLast());
        System.out.println(h.getCount());
    }
}
