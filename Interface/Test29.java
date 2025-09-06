interface College{
	int a=10;
	final int b = 10;
	void discipline();
	void exam();
	static void test(){
		System.out.println("Read contract");
	}
}
class Test{
	static void demo(){
		System.out.println("Demo static");
	}
}
class Demo extends Test{
	static void demo(){
		System.out.println("Demo static from Demo class");
	}
	static void demo1(){
		System.out.println("Demo1 static from Demo class");
	}
}
class A extends Test implements College {
	public void discipline(){
		System.out.println("Dress code");
	}
	public void exam(){
		System.out.println("No backlogs");
	}
	public static void test(){
		System.out.println("Contract Signed");
	}
	static void demo(){
		System.out.println("Demo static overriden from A");
	}
}
class Demo1 extends A{
	static void demo(){
		System.out.println("Demo static from Demo1 class");
	}
}
class Main{
	public static void main(String ...args){
		College a;
		a= new A();
		a.discipline();
		a.exam();
		System.out.println(a.a+" "+a.b);
		A.test();
		College.test();
		A.demo();
		
		System.out.println("-------------------");
		A a1 = new Demo1();
		a1.demo();
		Demo1 d1 = new Demo1();
		d1.demo();
		System.out.println("-------------------");
		Demo d= new Demo();
		d.demo();
		d.demo1();
		Test t = new Demo();
		t.demo();
		//t.demo1();
		
	}
}
