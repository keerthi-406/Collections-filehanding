

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Scanner;

public class CRUD {
	
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		HashMap<Integer,Employee>maps=new HashMap<>();
		CRUD obj=new CRUD();
		while(true)
		{
		System.out.println("-------------Employee Details-----------------\n");
		System.out.println("Select one option\n1.Create Data\n2.Updtae Data\n3.View all employees Data\n4.View Employee Data by id\n5.Delete details by id\n6.Delete all details\n7.Exit");
		System.out.print("Choose one:");
		int choice=sc.nextInt();
		if(choice==1)
		{
			System.out.print("Emp-id: ");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.print("Emp-Name: ");
			String Name=sc.nextLine();
			System.out.print("Emp-Salary: ");
			int salary=sc.nextInt();
			sc.nextLine();
			System.out.print("Emp-Dept: ");
			String Dept=sc.nextLine();
			Employee emp=new Employee(id,Name,salary,Dept);
			maps.put(id,emp);
		
		}
		else if(choice==2)
		{
			System.out.print("Enter id to update: ");
			int id=sc.nextInt();
			if(maps.containsKey(id))
			{
				Employee temp=maps.get(id);
				sc.nextLine();
				System.out.println("Enter new name: ");
				temp.name=sc.nextLine();
				System.out.println("Enter Salary: ");
				temp.salary=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter department: ");
				temp.dept=sc.nextLine();
				maps.put(id, temp);
				
			}
			
		}
		else if(choice==3)
		{
			if(maps.isEmpty())
			{
				System.out.println("Data Not Found!");
			}
			for(Employee emp:maps.values())
			{
				System.out.println("EmpId: "+emp.id+", EmpName: "+emp.name+", EmpDept: "+emp.dept+", EmpSalary: "+emp.salary);
				
			}
			
		}
		else if(choice==4)
		{
			System.out.print("Enter id to saw details: ");
			int id=sc.nextInt();
			if(maps.containsKey(id))
			{
				System.out.println(maps.get(id));
			}
			else
			{
				System.out.println("No data found!");
			}
			
		}
		else if(choice==5)
		{
		   System.out.print("Enter id to delete: ");
		   int id=sc.nextInt();
		   if(maps.containsKey(id))
		   {
			   maps.remove(id);
			   System.out.println("Deleted successfully!");
		   }
		   
		}
		else if(choice==6)
		{
			maps.clear();
			if(maps.isEmpty())
			{
				System.out.println("Data Deleted!");
			}
		}
		else if(choice==7)
		{
			System.out.println("You are exited!");
			break;
		}
			
		}
		String file="Employee.txt";
		try(BufferedWriter writer=new BufferedWriter(new FileWriter(file,true)))
		{
			for(Employee e:maps.values())
			{
			  writer.write(e.toString());
			  writer.newLine();
			}
			System.out.println("Data Saved Successfully!");
		}
		catch(IOException e)
		{
			System.out.println("Error occured while data is saving!");
			e.printStackTrace();
		}
	}

}
class Employee
{
	int id;
	String name;
	int salary;
	String dept;
	Employee(int id,String name,int salary,String dept)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
		this.dept=dept;
				
	}
	public String toString()
	{
		return "id: "+this.id+", Name: "+this.name+", Salary: "+this.salary+", Department: "+this.dept;
	}
}