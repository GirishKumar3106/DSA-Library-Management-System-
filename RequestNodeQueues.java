package dsaProject1;

public class RequestNodeQueues {
	String memberId;
    String bookId;
    RequestNodeQueues link;

    RequestNodeQueues(String memberId, String bookId) {
        this.memberId = memberId;
        this.bookId = bookId;
        this.link = null;
    }

}

class RequestQueue {
    private RequestNodeQueues front, rear;

    public RequestQueue() {
        front = rear = null;
    }

    public void enqueue(String memberId, String bookId) {
        RequestNodeQueues t = new RequestNodeQueues(memberId, bookId);
        if (rear == null) {
            front = rear = t;
        } else {
            rear.link = t;
            rear = t;
        }
        System.out.println("Request added to queue for Book ID: " + bookId);
    }
    
    public void displayQueue() {
        RequestNodeQueues temp = front;
        int pos = 1;
        while (temp != null) {
            System.out.println(pos + ". 👤 Member ID: " + temp.memberId + " | 📖 Book ID: " + temp.bookId);
            temp = temp.link;
            pos++;
        }
    }
    
    public RequestNodeQueues getFront() {
        return front;
    }


    
    public RequestNodeQueues dequeue() {
        if (front == null) return null;
        RequestNodeQueues temp = front;
        front = front.link;
        if (front == null) rear = null;
        return temp;
    }

    public boolean isEmpty() {
        return front == null;
    }
}
