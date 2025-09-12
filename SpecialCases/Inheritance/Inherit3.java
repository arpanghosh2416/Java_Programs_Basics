public class Inherit3{
	int a =100;
	int a1 =300;
	Inherit3(){
	System.out.println("I am from Default Constructor from Inherit3");
	}
	Inherit3(int a, int b)
	{
		System.out.println("I am from Parameterized Constructor from Inherit3 "+a+" "+b);
	}
public void test(int a){
	System.out.println("Hi, I am from Inherit3 from test");
}
public void test1(){
	System.out.println("Hi, I am from Inherit3 from test1");
}

public void test3(){
	System.out.println("Hi, I am from Inherit3 from test3");
}
}