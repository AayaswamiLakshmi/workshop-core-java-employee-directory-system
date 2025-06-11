import java.util.Scanner;
class EmployeeDirectorySystem
{
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		EmployeeDirectory employeeDirectory=new EmployeeDirectory();

		boolean isContinue=false;

		do{
			System.out.println("Enter the Operation:(Add/Remove/Sort)");
			String operation=sc.next();
			operation=operation.toUpperCase();

		switch(operation)
		{
		case "ADD":
			System.out.println("Enter Employee Name:");
			String name=sc.next();

			System.out.println("Enter Employee Id:");
			int id = sc.nextInt();

			System.out.println("Enter Employee Address:" );
			String address = sc.next();

			System.out.println("Enter Employee Destination:");
			String destination = sc.next();

			System.out.println("Enter Employee Designation:");
			String designation = sc.next();

			Employee emp = new Employee(name,id,address,destination,designation);
			employeeDirectory.addEmployee(emp);

			break;

		case "REMOVE" :
			System.out.println("Enter Employee ID to Remove:"); 
			int removeId=sc.nextInt();
			employeeDirectory.removeEmployee(removeId);

			break;

		case "SORT" :

			
			employeeDirectory.sortEmployee();

			break;
		default:

			System.out.println("Operation Invalid!!!!!!!!!!!!!!!!!!!!" + operation);
			System.exit(0);
			break;

			
		}
		System.out.println("Do you want to continue? (yes/No)");
			String decision=sc.next();

			if(decision.equalsIgnoreCase("yes"))
			{
				isContinue=true;
			}
			else if(decision.equalsIgnoreCase("no"))
			{
				isContinue=false;
			}
		
	    }while(isContinue);
	}
		
}