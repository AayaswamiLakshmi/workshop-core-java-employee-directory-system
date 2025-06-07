class Employee implements Comparable<Employee>
{
	String empName;
	int empId;
	String department;
	String designation;

	public Employee(String empName,int empId,String department,String designation)
	{
		this.empName=empName;
		this.empId=empId;
		this.department=department;
		this.designation=designation;
	}

	public String getEmpName()
	{
		return this.empName;
	}
	public int getEmpId()
	{
		return this.empId;
	}
	public String getDepartment()
	{
		return this.department;
	}
	public String getDestination()
	{
		return this.designation;
	}

	public String toString()
	{
		return "[empName="+ empName + ", empId="+ empId + ", department=" + department + "designation= "+ designation +"]";
	}

	public int compareTo(Employee emp) {
    if (this.empId < emp.empId) {
        return -1;
    } else if (this.empId > emp.empId) {
        return 1;
    } else {
        return 0;
    }
}
}