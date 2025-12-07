

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class File_Store {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		ArrayList<Student1>students=new ArrayList<>();
		System.out.print("How many students do you want to add: ");
		int n=sc.nextInt();
		for(int i=1;i<=n;i++)
		{
			System.out.println("Enter Student"+i+" details:");
			System.out.print("id: ");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.print("Name: ");
			String name=sc.nextLine();
			System.out.print("Course: ");
			String course=sc.nextLine();
			Student1 s=new Student1(id,name,course);
			students.add(s);
		}
		String filename="Student.txt";
		try(BufferedWriter writer=new BufferedWriter(new FileWriter(filename,true)))
		{
			for(Student1 s:students)
			{
				writer.write(s.toString());
				writer.newLine();
			}
			System.out.println("Data saved successfully!");
			
		}
		catch(IOException e)
		{
			System.out.println("Error occured while data is saving!");
			e.printStackTrace();
		}
		

	}

}
class Student1
{
	int id;
	String name;
	String batch;
	Student1(int id,String name,String batch)
	{
		this.id=id;
		this.name=name;
		this.batch=batch;
	}
	public String toString()
	{
		return "id: "+id+", name: "+name+", batch: "+batch;
	}
}
