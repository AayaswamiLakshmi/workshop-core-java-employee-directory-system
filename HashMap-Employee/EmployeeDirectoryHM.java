import java.util.Map;
import java.util.TreeMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Collections;

public class EmployeeDirectoryHM{
	Map<Integer,Employee> map = new TreeMap<>(new ComparatorImpl());

	public void addEmployee(Employee employee){
		map.put(employee.getId(),employee);
	}

	public void removeEmployee(int id){
		
		System.out.println("Employees Before Remove:"+map);
		map.remove(id);
		System.out.println("Employees After Remove:"+map);
		
	}

	public void sortEmployee(){
		System.out.println("Employee Details Before Swap: " +map);
        System.out.println(map);
        System.out.println("Employee Details After Swap: "+map);
	}
}