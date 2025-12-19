package java8_features;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {
	 public static void main(String[] args) throws InterruptedException {
	        
	        Map<Integer, String> map = new HashMap<>();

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
