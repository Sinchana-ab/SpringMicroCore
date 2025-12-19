package core_java;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

class Employee{
	public int id;

	public Employee(int id) {
		super();
		this.id = id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		Employee other = (Employee) obj;
		return id == other.id;
	}
	
	
}

public class HashMapTrick {
	public static void main(String[] args) {
		Map<Employee, String> map =  new HashMap<>();
		
		Employee emp = new Employee(101);
		map.put(emp, "sinchana");
		emp.id = 102;
		System.out.println(map.get(emp));
	}
}
