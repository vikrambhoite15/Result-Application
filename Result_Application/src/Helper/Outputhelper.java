package Helper;

import Entity.Student;

public class Outputhelper {
	
	public static void printoutput(Student s) {
		
		
		System.out.println("First Name:- "+ s.fname);
		System.out.println("Last Name:- "+ s.lname);
		System.out.println("Student ID:- "+ s.id);
		System.out.println("Maths Marks:-" + s.mathsObtaioned);
		System.out.println("English Marks:-"+ s.englishObtained);
		System.out.println("Science Marks:-"+ s.scienceObtained);
		System.out.println("-----------------------------------");
	}

}
