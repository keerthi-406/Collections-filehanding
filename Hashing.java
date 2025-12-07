


import java.util.HashMap;
import java.util.Scanner;

public class hashing {
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		HashMap<Integer,Student>map=new HashMap<>();

		hashing obj=new hashing();
	   System.out.println("\t\tStudent Details");
	   while(true)
	   {
	   System.out.println("Select one option\n1.Add details\n2.Updtae details\n3.View details by Id\n4.View all details\n5.Delete details by id\n6.Delete all details\n7.Exit");
	    System.out.print("\nEnter your choice: ");
	    int choice=sc.nextInt();
	    if(choice==1)
	    {
	    	
	    	System.out.print("ID: ");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.print("Name: ");
			String name=sc.nextLine();
			System.out.print("Course: ");
			String course=sc.nextLine();
			System.out.print("Phone: ");
			long phone=sc.nextLong();
	    	Student s=new Student(id,name,course,phone);
	    	map.put(id,s);
	    }
	    else if(choice==2)
	    {
	    	System.out.print("ente id to update: ");
	    	int update=sc.nextInt();
	    	sc.nextLine();
	    	if(map.containsKey(update))
	        {
	            Student temp = map.get(update); 

	            System.out.print("Enter new name: ");
	            temp.sname = sc.nextLine();
	            System.out.print("Enter new Course: ");
	            temp.course = sc.nextLine();
	            System.out.print("Enter new Phone: ");
	            temp.phone = sc.nextLong();

	            map.put(update, temp);

	            System.out.println("Updated successfully!");
	        }
	    	else
	    	{
	    		System.out.println("Data not found!");
	    	}
	    }
	    else if(choice==3)
	    {
	    	System.out.print("Enter your Id for your details: ");
	    	int ID=sc.nextInt();
	    	if(map.containsKey(ID))
	    	{
	    		System.out.println(map.get(ID));
	    	}
	    	
	    }
	    else if(choice==4)
	    {
	    	if(map.isEmpty())
	    	{
	    		System.out.println("No data found!");
	    	}
	    	for(Student s : map.values()) 
	    	{
	    		System.out.println("id: "+s.sid+", name: "+s.sname+", Course: "+s.course+", Phone: "+s.phone);
	    	}
	    }
	    else if(choice==5)
	    {
	    	System.out.print("Enter id to delete the details: ");
	    	int del=sc.nextInt();
	    	if(map.containsKey(del))
	    	{
	    		System.out.println(map.remove(del));
	    	}
	    }
	    else if(choice==6)
	    {
	    	map.clear();
	    	if(map.isEmpty())
	    	{
	    		System.out.println("All data has been deleted!");
	    	}
	    }
	    else if(choice==7)
	    {
	    	System.out.println("You are exited!");
	    	break;
	    }
	    else
	    {
	    	System.out.println("Invalid Input");
	    }
	}
	}
	
}
class Student
{
	int sid;
	String sname;
	String course;
	long phone;
	Student(int id,String name,String course,long mobile)
	{
		this.sid=id;
		this.sname=name;
		this.course=course;
		this.phone=mobile;
	}
	public String toString()
	{
		System.out.println();
		return "id: "+this.sid+", name: "+this.sname+", Course: "+this.course+", phone: "+this.phone;
		
	}
}