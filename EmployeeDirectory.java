import java.util.*;
public class EmployeeDirectory
{
	ArrayList<Employee> al=new ArrayList<>();
	public void addEmp(Employee employee)
	{
		al.add(employee);
		System.out.println(al);
	}

	public void removeEmp(int empId)
	{
		System.out.println("Employee Details Before Removal:");

		Iterator itr= al.iterator();

		while(itr.hasNext())
		{
			Employee value=(Employee)itr.next();
			if(value.getEmpId()==empId) {
				itr.remove();
			}
		}
		System.out.println("Employee Details After Removal");
	}
	public void employeeSort()
	{
		System.out.println("Employee Details Before Swap: " +al);
        Collections.sort(al);
        System.out.println("Employee Details After Swap: "+al);
     }
}

 