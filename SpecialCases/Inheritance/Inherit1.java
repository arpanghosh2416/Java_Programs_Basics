/*OOPs concept -->
1)Polymorphism --> Runtime and compile time(done)
2)Inheritance
3)Encapsulation(done)
4)Data Abstraction --> Abstract & Interface

1) Architecture --> Internal Structure; Sandbox Model; Thread; System Properties
2) Basic Java --> Data types; Variables(Local, Instance and including static and non-static); Static and Non-Static ; Operations; logical statements(if, while,do-while,switch(advanced and enhanced),for-loop,forEach**)
*/
/*
Object class is the only class that is possible without inheritance and its the root of the all classes even your user made classes inherits this class.
*/
//Inheritance: -

//import java.lang.*;
class A //extends Object
{
	int data1;// instance variables
	int data2=20;
	
	public void test(int a){
		System.out.println("Hello from A = "+a);
	}
	
}
//instance variables and methods get inherited from parent class to child class.
class B extends A{
	int data3; // this is only in class B and not in class A.
	public static void main(String args[])
	{
	B ob = new B(); //creation of object of class B.
	ob.data1=10; // instance variable
	ob.data3=30;
	//ob.data2 = 40;
	System.out.println(ob.data1);
	System.out.println(ob.data2);
	System.out.println(ob.data3);
	ob.test(100);
	}

}
class C extends B{
	public static void main(String args[])
	{
	C ob = new C();
	ob.data1=10;
	System.out.println(ob.data1);
	
	ob.test(50);
	ob.test("Arpan");
	String name = ob.test("Arpan", " Ghosh");
	System.out.println(name);
	String name1 = ob.test("Arpan", " Ghosh"," works in Deloitte.");
	System.out.println(name1);
	
	}
	//Method Overriding is one way. Once done will always make the change permanent.
	// The methods overriden in the subclass gets the most priority for being called.
	//In method overriding, return type should be same.
	//Parameters in overriding are not allowed to be changed and must be the same as it is.
	//Names can't be changed at all.
	@Override
	 public void test(int k){
	System.out.println("Hello from C = "+k);
	}
	//Method Overloading is being accepted. and return type doesn't matter.
	public void test(String k){
	System.out.println("Hello from C = "+k);
	}
	public String test(String k, String j){
	return k+j;
	}
	public String test(String k, String j,String com){
	return k+j+com;
	}
	
	
	// You cann't use method overloading at first in inheritance with the same method name which is present in the parent class.
	// So method overriding is must to have the same method of the parent class. Then method overloading is possible and it can as much as required.
}