public class Inherit4 extends Inherit3{
	int a = 200;
	Inherit4()
	{
		//super
	super(); // by default present in times of inheritance. in default cons or param cons.
	System.out.println("I am from Default Constructor from Inherit4");
	}
	Inherit4(int a, int b)
	{
		super(20,30);
		//super(); //call to super must be first statement in constructor
		System.out.println("I am from Parameterized Constructor from Inherit4 "+a+" "+b);
	}
	
@Override
public void test(int a){
	super.test(10);
	super.test1();
	System.out.println(a);
	System.out.println(super.a+" "+super.a1);
	System.out.println("Hi, I am from Inherit4 from test");
	super.test1();
}
public void test2(){
	System.out.println("Hi, I am from Inherit4 from test2");
}
}
/*
super is applicable in constructor.
super keyword can only be the first statement in the constructor and cannot be repeated in the second line.
When a constructor is being associated with inheritance, the super() keyword is present by default and calls the default constructor of the parent class. It also does the same when we do it explicitly.
Super keyword can also call the parameterized constructor when we pass any arguments in that super() keyword... e.g. super(10,20)

Super can be used with instance variables when inheritance takes place.
super.variable provokes the parent instance variable only and the variable name should be the same as associatedwith super.variable. In this scenario, we can use multiple super.variable in the same or next lines.
super.variable can only be done with instance variable only.

Super can be associated with methods.
Super can be used with methods like this --> super.method(); and can be done multiple times and its not necessary to be in the first statement only. You can call this super method from any child methods.
You can also pass the param values if needed and present in the parent class method with parameter.
*/