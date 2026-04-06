package driver;

import java.util.List;
import java.util.Scanner;

import entity.student;
import service.StudentService;

public class StudentDriver {

	
	public static void main(String[] args) {
		boolean flag=true;
		
		StudentService studentService = new StudentService();
		
		Scanner scn=new Scanner(System.in);
	
		while(flag) {
		System.out.println("enter 1 to save data");
		System.out.println("enter 2 to update data");
		System.out.println("enter 3 tofetch all data");
		System.out.println("enter 4 to delete data");
		System.out.println("enter 5 to exit");
		
		System.out.println("eneter your choice");
		int choice=scn.nextInt();
	
		switch (choice) {
		case 1:
			System.out.println("enter student id");
			int id=scn.nextInt();
			
			System.out.println("eneter student name");
			String name=scn.next();
			
			System.out.println("eneter stydent age");
			int age=scn.nextInt();
			
			student st=new student(id, name, age);
			
			st.setId(id);
			st.setSname(name);
			st.setAge(age);
			
			

			
			
			int res=studentService.save(st);
			
			if(res!=0)
			{
				System.out.println("data saved!!");
			}
			break;
			
		case 2:
		 System.out.println("enter stident id");
			 int  uid=scn.nextInt();
		 
		 System.out.println("enter new name");
		 String uname=scn.next();
		 
		 System.out.println("enter new age");
			 int uage=scn.nextInt();
			 
			 student ust=new student();
		 
			 ust.setId(uid);
			 ust.setSname(uname);
			 ust.setAge(uage);
		 
			 int ures=StudentService.update(ust);
			 
			 if(ures>0) {
			 System.out.println("data was updated");
			 }else {
				 System.out.println("data not updated");
			 }
			 break;
		case 3:
		List<student>li=   studentService.fetchAll();
			
			for(student s: li) {
			System.out.println(s);
			
		}
		    break;
		
		case 4:
			System.out.println("enter id to delete");
			int idd=scn.nextInt();
			if(idd!=0)
			{
				System.out.println("data deleted");
			}else {
				System.out.println("data not deleted");
			}
			break;
		case 5:
			if(studentService.exitss())
			{
				flag=false;
			}
			break;
		default:
			System.out.println("invalid data");
			break;
		
		}

	}

}
}

