import java.util.HashMap;
import java.util.Scanner;

public class TodoList {

	public static void main(String[] args) 
	{
		HashMap<Integer,TODO>map=new HashMap<>();
		Scanner sc=new Scanner(System.in);
		while(true)
		{
		System.out.println("-------------------------");
		System.out.println("To-Do List Application");
		System.out.println("-------------------------");
		System.out.println("\nLoading tasks from file\nTasks are loaded!\nMenu");
		System.out.println("1.Add task\n2.View all tasks\n3.View task by id\n4.Mark as Completed\n5.Delete task by id\n6.Delete all tasks\n7.Exit");
		System.out.print("\nEnter your choice: ");
		int choice=sc.nextInt();
		if(choice==1)
		{
		   System.out.println("Enter your task id: ");
		   int id=sc.nextInt();
		   sc.nextLine();
		   System.out.print("Enter your task: ");
		   String task=sc.nextLine();
		   System.out.println("\nYour task added successfully!");
		   TODO td=new TODO(id,task);
		   map.put(id, td);
		   
		}
		else if(choice==2)
		{
		   if(map.isEmpty())
		   {
			   System.out.println("No tasks are found!");
		   }
		   for(TODO d:map.values())
		   {
			   System.out.println("Task id: "+d.id+" Task: "+d.task);
		   }  
		}
		else if(choice==3)
		{
			System.out.println("Enter id: ");
			int id=sc.nextInt();
			if(map.containsKey(id))
			{
				System.out.println(map.get(id));
			}
		}
		else if(choice==4)
		{
			System.out.print("Enter your id to mark as completed: ");
			int id=sc.nextInt();
			System.out.println("Marked as completed!");
		}
		else if(choice==5)
		{
			System.out.print("Enter id: ");
			int id=sc.nextInt();
			if(map.containsKey(id))
			{
				map.remove(id);
			}
		}
		else if(choice==6)
		{
			map.clear();
			if(map.isEmpty())
			{
				System.out.println("All tasks are deleted!");
			}
			
		}
		else if(choice==7)
		{
			break;
		}
		else
		{
			System.out.println("Invalid input!");
		}

	}
	}

}
class TODO
{
	int id;
	String task;
	TODO(int id,String task)
	{
		this.id=id;
		this.task=task;
	}
	public String toString()
	{
		return "id: "+this.id+" task: "+this.task;
	}
}
