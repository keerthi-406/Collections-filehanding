import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.Scanner;

public class Simple_Diary {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		HashMap<Integer,Diary>map=new HashMap<>();
		while(true)
		{
		System.out.println("Select one:\n1.Add Entry\n2.View Entry\n3.Update Entry\n4.View by id\n5.Delete Entry\n6.Delete all entries\n7.Exit");
	    System.out.println("\nChoose one:");
	    int choice=sc.nextInt();
	    if(choice==1)
	    {
	    	System.out.print("Page: ");
	    	int page=sc.nextInt();
	    	sc.nextLine();
	    	System.out.print("Date: ");
	    	LocalDate D=LocalDate.now();
	    	sc.nextLine();
	    	System.out.print("Time: ");
	    	LocalTime t=LocalTime.now();
	    	sc.nextLine();
	    	System.out.print("Title: ");
	    	String title=sc.nextLine();
	    	System.out.print("Content: ");
	    	String content=sc.nextLine();
	    	Diary d=new Diary(page,D,t,title,content);
	    	map.put(page,d);
	    	System.out.println("Entry Added successfully!");
	    }
	    else if(choice==2)
	    {
	    	if(map.isEmpty())
	    	{
	    		System.out.println("No Entries!");
	    	}
	    	for(Diary D:map.values())
	    	{
	    		System.out.println("Page: "+D.page+", Date: "+D.date+", Time: "+D.time+", Title: "+D.title+", Content: "+D.content);
	    		
	    	}
	    }
	    else if(choice==3)
	    {
	    	System.out.print("Select page to change: ");
	    	int upage=sc.nextInt();
	    	sc.nextLine();
	    	if(map.containsKey(upage))
	    	{
	    		Diary temp=map.get(upage);
	    		System.out.print("Change your title: ");
	    		temp.title=sc.nextLine();
	    		System.out.print("Change your Content: ");
	    		temp.content=sc.nextLine();
	    		System.out.print("Date: ");
		    	temp.date=LocalDate.now();
		    	sc.nextLine();
		    	System.out.print("Time: ");
		    	temp.time=LocalTime.now();
		    	sc.nextLine();
	    		map.put(upage,temp);
	    		System.out.println("Updated Successfully!");
	    		
	    	}
	    	else
	    	{
	    		System.out.println("No entries found!");
	    	}
	    }
	    else if(choice==4)
	    {
	    	System.out.print("Enter page number to view: ");
	    	int page=sc.nextInt();
	    	if(map.containsKey(page))
	    	{
	    		System.out.println(map.get(page));
	    	}
	   
	    }
	    else if(choice==5)
	    {
	    	System.out.println("Enter page number to delete Entry: ");
	    	int page=sc.nextInt();
	    	if(map.containsKey(page))
	    	{
	    		System.out.println(map.remove(page));
	    	}
	    }
	    else if(choice==6)
	    {
	    	map.clear();
	    	if(map.isEmpty())
	    	{
	    		System.out.println("All entries are deleted!");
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
class Diary
{
	int page;
	LocalDate date;
	LocalTime time;
	String title,content;
	Diary(int page,LocalDate Date,LocalTime time,String title,String content)
	{
		this.page=page;
		this.date=Date;
		this.time=time;
		this.title=title;
		this.content=content;
	}
	public String toString()
	{
		return "Page: "+this.page+", Date: "+this.date+", Time: "+this.time+", Title: "+this.title+", Content: "+this.content;
	}
	
}