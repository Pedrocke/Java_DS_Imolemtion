class Queue {
    int[] arr;
    int front;
    int rear;
    int size;

    // Constructor
    Queue(int size) {
        this.size = size;
        arr = new int[size];
        front = 0;
        rear = -1;
    }

    // enqueue
    void enqueue(int value) {
        if (rear == size - 1) {
            System.out.println("Queue Overflow");
            return;
        }
        rear++;
        arr[rear] = value;
    }

    // dequeue
    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return -1;
        }
        int value = arr[front];
        front++;
        return value;
    }

    // top (peek)
    int top() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[front];
    }

    // isEmpty
    boolean isEmpty() {
        return front > rear;
    }
}
