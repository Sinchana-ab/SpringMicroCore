package java8_features;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
	/*
	 * HashMap can lose data due to race conditions, 
	 * while ConcurrentHashMap ensures thread safety using fine-grained 
	 * bucket-level locking.”*/
	/* HashMap is not thread-safe. If multiple threads access it at the 
	 * same time, data corruption can occur.
	ConcurrentHashMap is thread-safe and allows multiple threads to 
	operate without locking the entire map.
	-Earlier versions used segment locking (locking chunks of the map).
	-Modern versions use bucket-level locking (fine-grained locks on
	 individual buckets), which improves concurrency.
	*/
	 public static void main(String[] args) throws InterruptedException {
			
	        Map<Integer, String> map = new ConcurrentHashMap<>();

	        Runnable task = () -> {
	            for (int i = 0; i < 1000; i++) {
	                map.put(i, "Value" + i);
	            }
	        };
	        Runnable task2 = () -> {
	            for (int i = 1000; i < 2000; i++) {
	                map.put(i, "Value" + i);
	            }
	        };

	        Thread t1 = new Thread(task);
	        Thread t2 = new Thread(task2);

	        t1.start();
	        t2.start();
	        t1.join();
	        t2.join();

	        System.out.println("Size of HashMap: " + map.size());
	    }

}
