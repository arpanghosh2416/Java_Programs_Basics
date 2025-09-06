class A{
// A(); free gift constructor
// A constructor is an instantiation(representation) of an object.
int a; //instance variable
A(){
	System.out.println("Hello");
	//System.out.println(a);
}

A(String name, int a){
	a=a;
	System.out.println("Hello " + name);
	System.out.println(a);
}

void test(int a){
	System.out.println(a);
}
public static void main(String ...args){
	A a = new A("Tridip",10);
	A a1 = new A();
	System.out.println(a);
	System.out.println(a1);
	//a.test(10);
}

}

/*
Constructor Overloading rules are exactly similar to method overloading
Variables act the same way in constructor like methods.
static and non-static usage are not affected in constructor.
*/