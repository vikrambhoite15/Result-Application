package main;

import java.util.Scanner;

import Entity.Student;
import Helper.Outputhelper;
import Repository.StudentRepo;

public class Test {

	public static void main(String[] args) {
		//Scanner
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Name Of Student: ");
		String name= sc.next();
		sc.close();
		System.out.println("-----------------------");
		Outputhelper o= new Outputhelper();
		//StudentRepo repo= new StudentRepo();
		
		switch(name) {
		case "ram":{
			StudentRepo.ram_info();
			o.printoutput(StudentRepo.ram_info());
			break;
		}
		case "sham":{
			StudentRepo.sham_info();
			o.printoutput(StudentRepo.sham_info());
			break;
		}
		case "akshay":{
			StudentRepo.akshay_info();
			o.printoutput(StudentRepo.akshay_info());
			break;
			
		}
		case "ajay":{
			StudentRepo.ajay_info();
			o.printoutput(StudentRepo.ajay_info());
			break;
		}
		case "vijay":{
			StudentRepo.vijay_info();
			o.printoutput(StudentRepo.vijay_info());
			break;
			
		}
		case "amar":{
			StudentRepo.amar_info();
			o.printoutput(StudentRepo.amar_info());
			break;
		}
		case "aman":{
			StudentRepo.aman_info();
			o.printoutput(StudentRepo.aman_info());
			break;
			
		}
		case "vikram":{
			StudentRepo.vikram_info();
			o.printoutput(StudentRepo.vikram_info());
			break;
			
			
		}
		case "sima":{
			StudentRepo.sima_info();
			o.printoutput(StudentRepo.sima_info());
			break;
		}
		case "anu":{
			StudentRepo.anu_info();
			o.printoutput(StudentRepo.anu_info());
			break;
			
		}
		default:{
			System.err.println("Student Details Not found");
		}
		}

		
	}

}
