package com.example.collections.queues.queue;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MyQueueTest {

	@Test
	void poll_reduces_size_of_queue() {
		MyQueue q = new MyQueue();
		q.offer(12);
		q.offer(22);
		q.offer(33);
		q.offer(44);
		
		assertEquals(4, q.size());
		assertEquals(12, q.poll());
		assertEquals(3, q.size());
	}
	
	@Test
	void insertions_happen_at_back_deletions_at_front() {
		MyQueue q = new MyQueue();
		q.offer(12);
		q.offer(22);
		q.offer(33);
		q.offer(44);
	
		assertEquals(12, q.poll());
		assertEquals(22, q.peek());
	}

}
