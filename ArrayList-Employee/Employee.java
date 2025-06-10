class Employee
{
	String name;
	int id;
	String address;
	String destination;
	String designation;

	Employee(String name, int id, String address, String destination,String designation)
	{
	this.name=name;
	this.id=id;
	this.address=address;
	this.destination=destination;
	this.designation=designation;
	}

	public String getName()
	{
		return this.name;
	}
	public int getId()
	{
		return this.id;
	}
	public String getAddress()
	{
		return this.address;
	}
	public String getDestination()
	{
		return this.destination;
	}
	public String getDesignation()
	{
		return this.designation;
	}
}