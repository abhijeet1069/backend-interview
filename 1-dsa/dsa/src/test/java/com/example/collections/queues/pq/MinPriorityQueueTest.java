package com.example.collections.queues.pq;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MinPriorityQueueTest {

	@Test
	void min_priority_pq_has_smallest_element_at_root() {
		MinPriorityQueue q = new MinPriorityQueue();
		q.offer(23);
		q.offer(12);
		q.offer(10);
		q.offer(25);
		q.offer(110);
		
		assertEquals(10,q.poll());
		assertEquals(12,q.poll());
		assertEquals(23,q.poll());
		assertEquals(25,q.poll());
		assertEquals(110,q.poll());
		
		assertTrue(q.isEmpty());
	}

}
