import java.util.ArrayList;
import java.util.Scanner;
public class ContactManager {

	Scanner sc=new Scanner(System.in);
	ArrayList<Contact> list=new ArrayList<>();
	public static void main(String[] args) 
	{
		ContactManager obj=new ContactManager();
		while(true)
		{
		System.out.println("Choose one: \n1. Add a contact\n2. View Details\n3. Exit");
		System.out.print("Choose: ");
		int choice=obj.sc.nextInt();
		if(choice==1)
		{
		    obj.AddContact();
		}
		else if(choice==2)
		{
			obj.ViewDetails();
		}
		else if(choice==3)
		{
			break;
		}
		else
		{
			System.out.println("Invalid!");
		}
		}
		
	}
	void AddContact()
	{
		
		System.out.print("Enter your name: ");
		sc.nextLine();
		String name=sc.nextLine();
		System.out.print("Enter Phone Number:");
		Long number=sc.nextLong();
		System.out.print("Enter Mailid: ");
		sc.nextLine();
		String Email=sc.nextLine();
		System.out.println("\nContact added!");
		list.add(new Contact(name,number,Email));
	}
	void ViewDetails()
	{
		if(list.isEmpty())
		{
			System.out.println("No contacts found!");
		}
		for(int i=0;i<list.size();i++)
		{
			Contact c=list.get(i);
			System.out.println((i+1)+" | "+c.name+" | "+c.number+" | "+c.Email);
		}
	}
	
	

}
class Contact
{
	String name;
	long number;
	String Email;
	Contact(String name,long number,String Email)
	{
		this.name=name;
		this.number=number;
		this.Email=Email;
	}
}
