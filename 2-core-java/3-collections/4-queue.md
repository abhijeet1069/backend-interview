# Queue

## Queue

### Implementation

```java
public class MyQueue {
	private class Node{
		int data;
		Node next;
		
		Node(int data){
			this.data = data;
		}
	}
	
	private Node front;
	private Node rear;
	private int size;
	
	public void offer(int value) {
		Node node = new Node(value);
		if(rear == null)
			front = rear = node;
		else {
			rear.next = node;
			rear = node;
		}
		size++;
	}
	
	public int poll() {
		if(front == null)
			throw new IllegalStateException("Queue is empty");
		
		int value = front.data;
		front = front.next;
		
		if(front == null)
			rear = null;
		
		size--;
		return value;
	}
	
	public int peek() {
		if(front == null)
			throw new IllegalStateException("Queue is empty");
		return front.data;
	}
	
	public boolean isEmpty() {
		return front == null;
	}
	
	public int size() {
		return size;
	}
}
```

## Dequeue

### Implementation

```java

public class MyDeque {

    private class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    // Insert at front
    public void offerFirst(int value) {
        Node node = new Node(value);

        if (front == null) {
            front = rear = node;
        } else {
            node.next = front;
            front.prev = node;
            front = node;
        }

        size++;
    }

    // Insert at rear
    public void offerLast(int value) {
        Node node = new Node(value);

        if (rear == null) {
            front = rear = node;
        } else {
            rear.next = node;
            node.prev = rear;
            rear = node;
        }

        size++;
    }

    // Remove from front
    public int pollFirst() {
        if (isEmpty())
            throw new IllegalStateException("Deque is empty");

        int value = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        } else {
            front.prev = null;
        }

        size--;
        return value;
    }

    // Remove from rear
    public int pollLast() {
        if (isEmpty())
            throw new IllegalStateException("Deque is empty");

        int value = rear.data;
        rear = rear.prev;

        if (rear == null) {
            front = null;
        } else {
            rear.next = null;
        }

        size--;
        return value;
    }

    public int peekFirst() {
        if (isEmpty())
            throw new IllegalStateException("Deque is empty");

        return front.data;
    }

    public int peekLast() {
        if (isEmpty())
            throw new IllegalStateException("Deque is empty");

        return rear.data;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}

```

## PriorityQueue

![Priority Queue](./res/priority-queue.pdf)

### Inbuilt

```java
Queue<Integer> pq = new PriorityQueue<>();
pq.offer(50);
pq.offer(10);
pq.offer(30);
pq.offer(20);
pq.offer(40);
			
// 10 20 30 40 50
while(!pq.isEmpty())
	System.out.println(pq.poll());
```

### Implementation

```java
class MinPriorityQueue {
	private final List<Integer> heap = new ArrayList<>();
	
	public void offer(int value) {
		heap.add(value);
		siftUp(heap.size()-1);
	}
	
	public int peek() {
		if(isEmpty())
			throw new IllegalStateException("Priority queue is empty");
		return heap.get(0);
	}
	
	public int poll() {
		if(isEmpty())
			throw new IllegalStateException("Priority queue is empty");
		int min = heap.get(0);
		int last = heap.remove(heap.size()-1);
		if(!isEmpty()) {
			heap.set(0, last);
			siftDown(0);
		}
		return min;
	}
	
	private void siftUp(int index) {
		while(index > 0) {
			int parent = (index-1)/2;
			if(heap.get(parent) <= heap.get(index))
				break;
			swap(parent,index);
			index = parent;
		}
	}
	
	private void siftDown(int index) {
		int size = heap.size();
		while(true) {
			int left = 2*index+1;
			int right = 2*index+2;
			int smallest = index;
			
			if(left < size && heap.get(left) < heap.get(smallest))
				smallest = left;
			
			if(right < size && heap.get(right) < heap.get(smallest))
				smallest = right;
			
			if(smallest == index)
				break;
			
			swap(index,smallest);
			index = smallest;
		}
	}
	
	private void swap(int i, int j) {
        int temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }
	
	public boolean isEmpty() {
        return heap.isEmpty();
    }
}

```