package java8_features;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class Map_sorting {
	
	public static void main(String[] args) {
		
		Map<Integer, String> map = new HashMap<>();
		map.put(1, "A");
		map.put(5, "abhi");
		map.put(0, "null");
		map.put(2, "sinchana");
		map.put(3, "nayana");
		
		System.out.println(map);
		Map<Integer, String> sortedMap = new TreeMap<Integer, String>(map);
		System.out.println(sortedMap);
		map.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);
	}
}
