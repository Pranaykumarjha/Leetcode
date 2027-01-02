class MyStack {

    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }

    public void push(int x) {

        q1.offer(x);

        while (!q2.isEmpty()) {
            q1.offer(q2.poll());
        }

        while (!q1.isEmpty()) {
            q2.offer(q1.poll());
        }
    }

    public int pop() {
        return q2.poll();
    }

    public int top() {
        return q2.peek();
    }

    public boolean empty() {
        return q2.isEmpty();
    }
}