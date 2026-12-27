package com.example.collections.queues.pq;

import java.util.PriorityQueue;
import java.util.Queue;

public class InbuiltPQ {
	public static void main(String[] args) {
		
		Queue<Integer> pq = new PriorityQueue<>();
		pq.offer(50);
		pq.offer(10);
		pq.offer(30);
		pq.offer(20);
		pq.offer(40);
		
		
		while(!pq.isEmpty())
			System.out.println(pq.poll());
		
	}
}
