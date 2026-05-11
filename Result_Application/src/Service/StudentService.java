package Service;

import Entity.Student;
import Helper.Outputhelper;
import Repository.StudentRepo;

public class StudentService {

	public void studentDetailsByName(String name) {

		
		
		switch (name.toLowerCase()) {
		
		case "ram": {
			
			Student ram = StudentRepo.ram_info();
			Outputhelper.printoutput(ram);
			break;
		}
			
		
		case "sham": {
			Student sham = StudentRepo.sham_info();
			Outputhelper.printoutput(sham);
			break;
		}
		case "akshay": {
			Student akshay = StudentRepo.akshay_info();
			Outputhelper.printoutput(akshay);
			break;

		}
		case "ajay": {
			Student ajay = StudentRepo.ajay_info();
			Outputhelper.printoutput(ajay);
			break;
		}
		case "vijay": {
			Student vijay = StudentRepo.vijay_info();
			Outputhelper.printoutput(vijay);
			break;

		}
		case "amar": {
			Student amar = StudentRepo.amar_info();
			Outputhelper.printoutput(amar);
			break;
		}
		case "aman": {
			Student aman = StudentRepo.aman_info();
			Outputhelper.printoutput(aman);
			break;

		}
		case "vikram": {
			Student vikram = StudentRepo.vikram_info();
			Outputhelper.printoutput(vikram);
			break;

		}
		case "sima": {
			Student sima = StudentRepo.sima_info();
			Outputhelper.printoutput(sima);
			break;
		}
		case "anu": {
			Student anu = StudentRepo.anu_info();
			Outputhelper.printoutput(anu);
			break;
		
		}
		default: {
			System.err.println("Student Details Not found");
		}
		}
		}

	
	
	public void getAllStudentDetails() {
		System.err.println("< All Student Records >");
		System.out.println();
		Outputhelper.printoutput(StudentRepo.ram_info());
		Outputhelper.printoutput(StudentRepo.sham_info());
		Outputhelper.printoutput(StudentRepo.akshay_info());
		Outputhelper.printoutput(StudentRepo.ajay_info());
		Outputhelper.printoutput(StudentRepo.vijay_info());
		Outputhelper.printoutput(StudentRepo.amar_info());
		Outputhelper.printoutput(StudentRepo.aman_info());
		Outputhelper.printoutput(StudentRepo.vikram_info());
		Outputhelper.printoutput(StudentRepo.sima_info());
		Outputhelper.printoutput(StudentRepo.anu_info());
		
		
	}

}
