//Non-Static and Static methods
//Combination of variables
//Object creation

class A{
	int a; //instance variable. --> Variable which are declared within the class but out of the methods.
	static void test1(){
		System.out.println("Test1 Method:");
		int a; // declaration
		//error: variable a might not have been initialized --> U can declare a local variable and can keep it unused. But the moment you use the variable, the variable needs to be initialized.(if initialization not done)
		//a=10; //initialization
		//a=a+0; // operation //error: variable a might not have been initialized(if initialization not done)
		System.out.println(a); // local variable gets more priority within the methods.
	}
	
	void test2(){
		System.out.println("Test2 Method:");
	}
}

class Main{
	public static void main(String ...args){
	A.test1(); //static method calling --> ClassName.static-method();
	
	// ClassName ref.var = new ClassName();
	A a = new A();
	a.test2();
	}
}