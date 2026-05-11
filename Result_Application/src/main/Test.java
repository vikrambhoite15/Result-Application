package main;

import java.util.Scanner;

import Entity.Student;
import Helper.Outputhelper;
import Pages.BackOption;

import Repository.StudentRepo;
import Service.StudentService;

public class Test {

	public static void main(String[] args) {

		// Scanner
		Scanner sc = new Scanner(System.in);
		System.err.println("!!!!.WELCOME TO RESULT APPLICATION.!!!!");

		System.out.println();
		System.err.println("< Select an Option >");
		System.out.println();
		System.out.println("1. Get Student Details By Name");
		System.out.println("2. Get All Student Details");
		System.out.println();
		System.out.println("Enter Your Selection:");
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

			System.out.println();

			service.getAllStudentDetails();
			break;
		}
		default:
			System.err.println("PLease Select correct option");

		}
		while (true) {

			System.err.println("< Press 0 to Main Options >");

			int val2 = sc.nextInt();

			switch (val2) {

			case 0: {

				BackOption.backoption();
				break;
			}
			default: {

				System.err.println("Wrong Number Entered..");
			}

			}
		}

	}

}
