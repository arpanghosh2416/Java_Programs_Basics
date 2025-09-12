/*class A{
	public void test(){
		System.out.println("Hello from test from A class");
	}
}
class B{
	public void test1(){
		System.out.println("Hello from test1 from B class");
	}
}
class C extends A,B {
public static void main(String args[]){
	C c = new C();
	c.test();
	c.test1();
}
}
As its facing Diamond Paradox problem.
*/
//Non static and Non-abstract methods are not allowed.
//Static methods are allowed. (Just public keyword is added by default)
//Only static variables are allowed( by default public static and final is added)
//static methods cannot be abstract at all in any events.
//By default any non static methods are declared are public and abstract.(if they don't have a body)
//Any variable whether static or non-static, becomes by default "public static and final."
//Non-static variable cannot exist in an interface.
//Static blocks are not allowed in an interface
interface A{
	int a =10;
	static int b =10;
void test();
 //public abstract static void test2();//illegal combination of modifiers: abstract and static
static void test1(){
	System.out.println("Hello");
}
/*
public void test2(){
System.out.println("Hello");
}
*/
/* //initializers not allowed in interfaces
static {
	System.out.println("Static block");
}
*/
}