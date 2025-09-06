class A{
	int a;
	static void test1(){
		System.out.println("Test1 Method:");
		int a; //non static local variable
		a=10;
		System.out.println(a); 
		//static int b; //static local variable -->  error: illegal start of expression
		//b=20;
		//System.out.println(b); 
	}
	
	void test2(){
		//static int b;
		int a;
		//int a;//variable a is already defined in method test2()
		System.out.println("Test2 Method:");
		a=10;
		System.out.println(a); 
	}
}

class Main{
	public static void main(String ...args){
	A.test1();
	
	A a = new A();
	a.test2();
	}
}

/*
I) Inside a static method:
a)Local variable: Non-static local variable is allowed.
b)Local variable: Static local variable is not allowed.
II) Inside a non-static method:
a)Local variable: Non-static local variable is allowed.
b)Local variable: Static local variable is not allowed.
Note: Static local variable is never allowed inside a method. Why? Static is a class level memory and method is stored in stack memory which is temporary. Hence, there will be a memory conflict and we are not allowed to store any class memory OBJECTS or VARIABLES inside a stack memory.

Static keyword in short represents "per class one copy."
Static is stored in a class level memory.
*/