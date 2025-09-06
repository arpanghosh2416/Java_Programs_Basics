class A{
//Parameters and return type:
static int a;
	static void test1(int a)// formal argument
	{
		int b = 30;
		//Yes Parameter is a subject to local variable.
		System.out.println("Test1:");
		System.out.println(a);
		System.out.println(b);
		
	}
	
	void test2(int a){
		int b = 40;
		System.out.println("Test2:");
	    System.out.println(a);
	    System.out.println(b);
	}
}

class Main{
	public static void main(String ...args){
		A.test1(20); // actual argument
		
		A a = new A();
		a.test2(10);
	}
}