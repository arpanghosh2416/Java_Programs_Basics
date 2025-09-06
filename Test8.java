//Datatypes and Variables.
class A{
	int a; // Inside class but outside method --> Instance variable + Non-Static
	//static int b,d; // declaration; Instance
	//int d;
    //b=10; // initialization in instance variable(non-static) is impossible
	int c = 20; //declaration+initialization
	static void test(){
		int b; //Local Varaible 1) Local Variable has more priority than instance variable if present in the method
		//b=10;
	System.out.println(b);	
	}
}
class B{
	public static void main(String ...args){
		A.test();
	}
}

/*
Classification of data types:
I. Primitive Data type II. Non-Primitive/Class Defined Datatype III. User-defined Data type

1. Primitive Datatype:(8 types)
a)byte
b)short
c)int = 0
d)long = 0L
e)float = 0.0f
f)double = 0.0 --> till here, associated with Numeric.
g)boolean = false
h)char --> last two non-numeric

2. Non-Primitive/Class Defined Datatype:
a) Array b)ArrayList c)String d) Wrapper Classes

3. User-defined Data type:
a. Anything related with real time examples eg: Doctor, Student


Variable:
a)instance variable b) Local Variable.
Now these two classifications can be associated with:
a) static b)non-static c)final
*/