abstract class Car{
	int a;
	static int b;
	abstract void engine();
	//Non-static Method:
	void test_nonStatic(){
		int  a;
		System.out.println("Non-Static");
	}
	static void test_Static(){
	int a;
	System.out.println("Static");
	}
}

abstract class Special extends Car{
	static void test_Static(){
	System.out.println("Static overriden");
	}
}
class DemoSpecial extends Car{
	void engine(){
		System.out.println("Test");
	}
}
abstract class SpecialTest extends DemoSpecial{
	static void test_Static(){
	System.out.println("Static overriden");
	}
}

class Bugatti extends Car{
	void engine(){
		System.out.println("V12 Engine testing done");
	}
}
class Lambo extends Car{
	void engine(){
		System.out.println("V8 Engine testing done");
	}
}

class Main{
	public static void main(String ...args){
		Car a;
		a = new Bugatti();
		a.engine();

		a = new Lambo();
		a.engine();
	}
}

/*
Rules:
1) Abstract class can have abstract and non abstract methods(including non-static and static methods).
2)Any abstract methods must have a abstract class. Note: An abstract method should not have a body and must be terminated with a semi-colon and should have the abstract keyword.
3) An abstract class can inherit another abstract class.
a) First Scenario: Lets say a non-abstract child class inherited a abstract parent class, and that child class did not override the "abstract methods", then that child class must be declared as abstract.
b) Second Scenario - Lets say there is an abstract child class inheriting the abstract parent class, so all the properties including abstract and non-abstract methods will get inherited in that child class.
c) Third Scenario - A abstract child class can inherit a non-abstract parent class even if there is no abstract methods in the parent class.
4) An abstract class can be empty.
5) An abstract class can have no abstract methods at all and still it can be abstract class. But if a class contain even one abstract method, then that class must be declared as abstract as mandatory.
6) Methods rules combining with variable is similar to normal methods rule. Static and non-static instance variable are allowed.
7) Abstract class have constructors but as class is abstract so it cannot be instantiated for making objects.
*/