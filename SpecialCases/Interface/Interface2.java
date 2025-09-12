interface A{
	int a =10;
	static int b =20;
void test();
void test1();
static void test2(){
	System.out.println("Hello from test1 from interface A");
}
}
//implements is a keyword to use the interface.
class Test implements A{

	//int a;
	@Override
	public void test(){
		//int a;
		System.out.println("Hello from test from class Test"+a);
	}
	@Override
	public void test1(){
		System.out.println("Hello from test1 from class Test"+b);
	}
	public void test3()
	{
		System.out.println("Hello from test3 from class Test");
	}
}
class Main
{
	public static void main(String args[]){
		//Test t = new Test();
		//data binding.
		A t = new Test(); // Interface ref-variable = new ImplementedInterfaceClass();
		t.test();
		t.test1();
		//t.test3();
		A.test2();
	}
}