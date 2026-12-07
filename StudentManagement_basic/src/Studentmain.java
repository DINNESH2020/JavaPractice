
 import java.util.Scanner;
public class Studentmain {

	public static void main(String[] args) {
		Student students[] = new Student[10];
		int choice=0;
		do{
		System.out.println("Welcome to student management system");
		System.out.println("Select from following options");
		System.out.println("1.Add Student");
		System.out.println("2.Delete Student");
		System.out.println("3.Update Student");
		System.out.println("4.Display all Students");
		System.out.println("5.Display particular Student");
		System.out.println("6.Total No.of students");
		System.out.println("7.Exit");
		
		Scanner sc =new Scanner(System.in);
		choice= sc.nextInt();
		switch (choice) {
		case 1:
		{ Student s = new Student();
		System.out.println("enter student id");
		s.stdid=sc.nextInt();
		System.out.println("Enter student name");
		s.stdname=sc.next();
		System.out.println("enter student mobile no:");
		s.stdmobileno=sc.nextLong();
		System.out.println("enter student emailid:");
		s.stdemailid=sc.next();
		
		System.out.println("enter m1,m2,m3 marks:");
		s.stdm1marks=sc.nextInt();
		s.stdm2marks=sc.nextInt();
		s.stdm3marks=sc.nextInt();
		
		int total=s.calcStdTotalMarks();
		s.stdtotalmarks=total;
		
		double percentage =s.calcPercentage(total);
		s.stdpercentage= percentage;
		s.assignGrade(percentage);
		students[Student.totalnoofstudents]=s;
		Student.incTotalNoOfStudents();
		System.out.println("Student added Sucessfully");
		
		break;
		}
			
		
		case 2:
		{
			System.out.println("Enter stdid");
			int id=sc.nextInt();
			boolean flag= false;
			for (int i = 0; i < Student.totalnoofstudents; i++) {
				if(id==students[i].stdid) {
						for(int j=i; j<Student.totalnoofstudents-1; j++) {
							students[j]=students[j+1];
						}
						flag=true;
						break;
				}
				
			}
			if(!flag) {
				System.out.println("Id not available");
			}else {
				Student.decTotalNoOfStudents();
			}
			break;
		}
		case 3:
		{
			System.out.println("Enter stdid");
			int id=sc.nextInt();
			boolean flag= false;
			for (int i = 0; i < Student.totalnoofstudents; i++) {
				if(id==students[i].stdid) {
					Student s= new Student();
					s.stdid=id;
					System.out.println("Enter student new name");
					s.stdname=sc.next();
					System.out.println("enter student new mobile no:");
					s.stdmobileno=sc.nextLong();
					System.out.println("enter student new emailid:");
					s.stdemailid=sc.next();
					
					System.out.println("enter new  m1,m2,m3 marks:");
					s.stdm1marks=sc.nextInt();
					s.stdm2marks=sc.nextInt();
					s.stdm3marks=sc.nextInt();
					
					int total=s.calcStdTotalMarks();
					s.stdtotalmarks=total;
					
					double percentage =s.calcPercentage(total);
					s.stdpercentage= percentage;
					s.assignGrade(percentage);
					students[i]=s;
						flag=true;
						break;
				}
				
			}
			if(!flag) {
				System.out.println("Id not available");
			}
			
			break;
		}
		
		case 4:
		{
			for (int i = 0; i < Student.totalnoofstudents; i++) {
				students[i].display();
				
			}
			break;
		}
		case 5:
		{
			System.out.println("Enter stdid");
			int id=sc.nextInt();
			boolean flag= false;
			for (int i = 0; i < Student.totalnoofstudents; i++) {
				if(id==students[i].stdid) {
						students[i].display();
						flag=true;
						break;
				}
				
			}
			if(!flag) {
				System.out.println("Id not available");
			}
			
			break;
		}
		case 6:
		{System.out.println("Total no of students ="+ Student.totalnoofstudents);
			break;
		}
		case 7:
		{System.out.println("Thankyou for using stmt");
			break;
		}

		default:
		{ System.out.println("Invalid choice, Reenter!");
			break;
		}
		}
		} while(choice!=7);
		
		
	
		}
	}
