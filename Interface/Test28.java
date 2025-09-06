//Interface is a behavioural contract of the class.
interface College{
	int a=10;
	final int b = 10;
	void discipline();
	void exam();
	/*
	void test(){
		System.out.println("Read contract");
	}*/
	static void test(){
		System.out.println("Read contract");
	}
}

class A implements College{
	public void discipline(){
		System.out.println("Dress code");
	}
	public void exam(){
		System.out.println("No backlogs");
	}
	/*
	void test1(){
		System.out.println("No fees");
	}
	*/
	/*error: illegal static interface method call
	 static void test(){
		System.out.println("Contract Signed");
	}
	*/
	public static void test(){
		System.out.println("Contract Signed");
	}
}
class Main{
	public static void main(String ...args){
		//A a = new A();
		// data binding --> Interface <ref variable> = new ImplementedInterfaceClassCons();
		College a;
		a= new A();
		a.discipline();
		a.exam();
		System.out.println(a.a+" "+a.b);
		//a.test1();
		//a.test // via object calling of a static method is impossible.
		A.test();
		College.test();
		
	}
}

/*
Rules:
1) Any methods in interface, results into public and abstract by default.
2) Any variable declared in a interface, it is public static final by default.
3) Any non-static methods are not allowed in interface.
4) Any static methods are not allowed in interface.
5) static and abstract keywords ae anti
6)When overriding a static method, always add public in implemented Class.
6a) When calling overriden static method from main method, always keep in mind that we cannot call it via object but rather directly by class.(A.test()). Why?
Data binding --> Data type  note!! Data type is interface so calling of a method is impossible.
*/