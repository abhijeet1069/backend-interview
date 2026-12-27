package com.example.collections.queues.queue;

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
