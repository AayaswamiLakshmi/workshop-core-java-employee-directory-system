import java.util.*;
public class EmployeeDirectorySystem
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		EmployeeDirectory directory=new EmployeeDirectory();
		boolean isContinue=false;

		do{
			System.out.println("Employee Operation(ADD/REMOVE/SORT):");
			String operation=sc.next();
			operation=operation.toUpperCase();
			switch(operation)
			{
			case "ADD":

				System.out.println("Enter employee name:");
				String name=sc.next();

				System.out.println("Enter employee id:");
				int id=sc.nextInt();

				System.out.println("Enter employee depatment:");
				String department=sc.next();

				System.out.println("Enter employee destination:");
				String destination=sc.next();

				Employee emp=new Employee(name,id,department,destination);
				directory.addEmp(emp);
			
			break;
		case "REMOVE":
			System.out.println("remove employee:");

			System.out.println("empId:");
			int removeid=sc.nextInt();
			
			break;

		case "SORT":
			directory.employeeSort();
             break;

        default:
        	System.out.println("Operation invalid: " +operation);
        	System.exit(0);
        	break;

		}
		System.out.println("Do you want to continue ? (yes/no)");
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
