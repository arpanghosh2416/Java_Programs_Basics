class A{
static{
	System.out.println("Anonymous Method:");
}
	int a;
	//Method name and return type are co-exist with each other.
	static void test1(){
		System.out.println("Test1:");
		
	}
	
	void test2(){
		System.out.println("Test2:");
	}
	public static void main(String ...args){
		A a = new A();// first obj creation
		a.test2(); // non-static method calling done.
		System.out.println("Test1 called by obj creation:");
		a.test1();
		System.out.println("Test1 called by  no obj creation:");

		A.test1();
		
		test1();
	
		//a.test2();
	}
}

class Main{
	public static void main(String ...args){
		A a = new A();// first obj creation
		a.test2(); // non-static method calling done.
		System.out.println("Test1 called by obj creation:");
		a.test1();
		System.out.println("Test1 called by  no obj creation:");

		A.test1();
		
	
		//a.test2();
	}
}