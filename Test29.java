class A{
	final static int a = 10; //--> value must be assigned when you declare a final variable, immediately
	//final int b;// variable b not initialized in the default constructor
	//b=20;
	//a=20; final variable acts like a constant.
	public void test(){
		System.out.println("Method1");
}
 final public void test1(){
		System.out.println("Method2");
}
}

class B extends A{
	//A.a = 20;
	public void test(){
		System.out.println("Method1 from A");
}
//test1() in B cannot override test1() in A
/*
 final public void test1(){
		System.out.println("Method2 from A");
}
*/
}


class Main{
	public static void main(String ...args){
		B b = new B();
		//b.a = 10;//cannot assign a value to final variable a
		b.test();
		b.test1();
	}
	
}