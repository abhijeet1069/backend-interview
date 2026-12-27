package com.example.collections.queues.pq;

import java.util.ArrayList;
import java.util.List;

class MinPriorityQueue{
	private List<Integer> heap = new ArrayList<>();
	
	public void offer(int val) {
		heap.add(val);
		siftUp(heap.size()-1);
	}
	
	public int peek() {
		if(heap.isEmpty())
			throw new IllegalStateException("list is empty");
		int min = heap.get(0);
		int last  = heap.remove(heap.size()-1);
		while(!heap.isEmpty()) {
			heap.set(0, last);
			siftDown(0);
		}
		return min;
	}
	
	public int poll() {
		if(heap.isEmpty())
			throw new IllegalStateException("list is empty");
		int min = heap.get(0);
		int last = heap.remove(heap.size()-1);
		if(!heap.isEmpty()) {
			heap.set(0, last);
			siftDown(0);
		}
		return min;
	}
	
	public boolean isEmpty() {
		return heap.isEmpty();
	}
	
	private void siftDown(int index) {
		int size = heap.size();
		while(true) {
			int left = 2*index+1;
			int right = 2*index+2;
			int smallest = index;
			if(left < size && heap.get(left) < heap.get(index))
				smallest = left;
			if(right < size && heap.get(right) < heap.get(index))
				smallest = right;
			if(smallest == index)
				break;
			swap(index,smallest);
			index = smallest;
		}
	}
	
	private void siftUp(int index) {
		while(index > 0) {
			int parent = (index-1)/2;
			if(heap.get(parent) <= heap.get(index))
				break;
			swap(index,parent);
			index = parent;
		}
	}
	
	private void swap(int i,int j) {
		int temp = heap.get(i);
		heap.set(i, heap.get(j));
		heap.set(j, temp);
	}
}
