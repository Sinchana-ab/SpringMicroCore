package core_java;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student>{
	public int id;
	public String name;
	
	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]"+"\n";
	}

	@Override
	public int compareTo(Student o) {
		return this.id - o.id;
	}
}

class SortByName implements Comparator<Student>{
	@Override
	public int compare(Student o1, Student o2) {
		return o1.name.compareToIgnoreCase(o2.name);
	}
	
}
public class Comparable_comparator {
	public static void main(String[] args) {
		List<Student> list = new ArrayList<Student>();
		list.add(new Student(4, "abhi"));
		list.add(new Student(2, "Lavith"));
		list.add(new Student(3, "Sinchana"));
		list.add(new Student(1, "Shree"));
		
		Collections.sort(list);
		System.out.println("After sortig list is "+list.toString());
		Collections.sort(list,new SortByName());
		System.out.println("Sorted by Name");

		System.out.println(list.toString());
		
	}
}
