public class Employee implements Comparable<Employee>{

	private String name;
	private int id;
	private String address;
	private String destination;
	private String designation;

	public Employee(String name, int id, String address, String destination,String designation){
	this.name=name;
	this.id=id;
	this.address=address;
	this.destination=destination;
	this.designation=designation;
	}

	public String getName(){
		return this.name;
	}

	public int getId(){
		return this.id;
	}

	public String getAddress(){
		return this.address;
	}

	public String getDestination(){
		return this.destination;
	}

	public String getDesignation(){
		return this.designation;
	}

	public String toString() {
    return "[name: " + name + ", id: " + id + ", address: " + address + ", destination: " + destination + ", designation: " + designation + "]";
    }

    public int compareTo(Employee other){
    	
    	return Integer.compare(this.id, other.id);
    }

}