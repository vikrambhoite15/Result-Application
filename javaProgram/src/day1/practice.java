package day1;

public class practice {
	
	static int a=10;
	static int b=60;
	
	static int d=a*b;
	
	public void m1() {
		
		int a=10;
		int b=20;
		int c=a+b;
		
		System.out.println("Addition="+ c);
	}
	
	public void m2() {
		
		String Name="Vikram";
		String Location="Pune";
		char grade='C';
		
		System.out.println("Name="+ Name);
		System.out.println("Address="+ Location);
		
		
	}
	
	
	public static void main(String args[]) {
		
		System.out.println("welcome to java program");
		
		System.out.println(practice.d);
		
		practice p=new practice();
		
		p.m1();
		p.m2();
	
		
	}
			

}
