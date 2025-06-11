import java.util.ArrayList;
import java.util.Iterator;
import java.util.Collections;

public class EmployeeDirectory
{
	ArrayList<Employee> employeedir=new ArrayList<>();

	public void addEmployee(Employee employee)
	{
		employeedir.add(employee);
	}

	public void removeEmployee(int id){
		
		System.out.println("Employees Before Remove:");

		Iterator iterator = employeedir.iterator();
		boolean found=false;

		while(iterator.hasNext()){
			Employee value=(Employee)iterator.next();

			if(value.getId()==id){
				iterator.remove();
				found=true;

			}
		}
	}

	public void sortEmployee()
	{
		System.out.println("Employee Details Before Swap: " +employeedir);
        Collections.sort(employeedir);
        System.out.println("Employee Details After Swap: "+employeedir);
	}
}