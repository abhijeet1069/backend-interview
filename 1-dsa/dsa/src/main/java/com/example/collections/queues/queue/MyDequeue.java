package com.example.collections.queues.queue;

public class MyDequeue {
	private class Node{
		int data;
		Node prev;
		Node next;
		
		Node(int data){
			this.data = data;
		}
	}
	
	private Node front;
	private Node rear;
	private int size;
	
	// insert at front
	public void offerFirst(int value) {
		Node node = new Node(value);
		if(front == null)
			front = rear = node;
		else {
			node.next = front;
			front.prev = node;
			front = node;
		}
		size++;
	}
	
	//insert at last
	public void offerLast(int value) {
		Node node = new Node(value);
		if(rear == null)
			front = rear = node;
		else {
			rear.next = node;
			node.prev = rear;
			rear = node;
		}
		size++;
	}
	
	//remove from front
	public int pollFirst() {
		if(isEmpty())
			throw new IllegalStateException("Deque is empty");
		
		int value = front.data;
		front = front.next;
		
		if(front == null)
			rear = null;
		else
			front.prev = null;
		size--;
		return value;
	}
	
	//remove from rear
	public int pollLast() {
		if(isEmpty())
			throw new IllegalStateException("Deque is empty");
		
		int value = rear.data;
		rear = rear.prev;
		
		if(rear == null)
			front = null;
		else
			rear.next = null;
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
