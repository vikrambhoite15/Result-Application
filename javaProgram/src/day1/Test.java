package day1;

public class Test {
	
	static int x=40;
	int y=50;
	public void m1() {
		int x=70;
		System.out.println("m1 method runing");
		System.out.println(x);
		System.out.println(this.x);

	}
	
	public void m2() {
		
		System.out.println("m2 method runing");
		System.out.println(y);

		
	}
		
	public static void main(String[] args) {
		
		Test t=new Test();
		t.m1();
		t.m2();
		
		
		
	}

}
