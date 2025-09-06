class A{
	 //instance variable --> if not initialized  but only declared, the default value is used up.
	int a1; //non-static
	static int b1;
	static void test1(){
		System.out.println("Test1 Method:");
		int a; //non static local variable
		a=10;
		System.out.println(a); 
		//System.out.println(a1); // non-static variable a1 cannot be referenced from a static context
		System.out.println(b1); 
		
	}
	
	void test2(){
		int a;
		System.out.println("Test2 Method:");
		a=10;
		System.out.println(a); 
		System.out.println(a1); 
		System.out.println(b1); 
	}
}

class Main{
	int b1;
	public static void main(String ...args){
	A.test1();
	
	A a = new A();
	System.out.println(a);
	a.test2();
	Main m = new Main();
	System.out.println(m);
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


I) Inside a static method:
a)Instance variable: Non-static instance variable is not allowed.
b)Instance variable: Static instance variable is  allowed.
II) Inside a non-static method:
a)Instance variable: Non-static instance variable is allowed.
b)Instance variable: Static instance variable is not allowed.

Static keyword in short represents "per class one copy."
Static is stored in a class level memory.
*/