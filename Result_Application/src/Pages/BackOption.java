package Pages;

import java.util.Scanner;

import Service.StudentService;

public class BackOption {
	
	public static void backoption() {
		
		// Scanner
				Scanner sc = new Scanner(System.in);
				System.err.println("!!!!.WELCOME TO RESULT APPLICATION.!!!!");
				
				
				
				System.out.println();
				System.out.println("Please Select Below Option");
				System.out.println("1. Get student details by name");
				System.out.println("2. Get All student details");
				System.out.println();
				System.out.println("Please Enter the option: ");
				int val = sc.nextInt();
				
				StudentService service = new StudentService();

				
					
				switch (val) {

				case 1: {
					// 1.get student details by name

					System.out.println("Enter Name Of Student: ");
					String name = sc.next();
					
					service.studentDetailsByName(name);
					break;
				}
				case 2: {

					// 2. get all student details
					
					service.getAllStudentDetails();
					break;
				}
				default:
					System.err.println("PLease Select correct option");

				}
				
				
				
	}

}
