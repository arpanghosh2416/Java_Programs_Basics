/*
Classification of data types:
I. Primitive Data type II. Non-Primitive/Class Defined Datatype III. User-defined Data type

1. Primitive Datatype:(8 types){smaller to bigger in terms of numeric first 6}
a)byte  --> Range = -128 to 127 **
b)short --> Range = -32768 to 32767
c)int = 0  (32 bit)
d)long = 0L (64 bit)
e)float = 0.0f (32 bit with precsion 6 to 7 digits)
f)double = 0.0 (64 bit ; precision 14 to 15 digits)--> till here, associated with Numeric.
g)boolean = false
h)char --> last two non-numeric

2. Non-Primitive/Class Defined Datatype:
a) Array b)ArrayList c)String d) Wrapper Classes

3. User-defined Data type:
a. Anything related with real time examples eg: Doctor, Student
*/
class A{
	static void test(){
		//declaration of a variable represents(in java) with a datatype and a variable and no value.
		int a; // integer datatype
		short b;
		long c;
		float d;
		double e;
		byte f;
		//initialization:
		a= 10;//2147483648 or -2147483649 --> // integer number too large
		b= 20;//32770; --> // Short is the datatype where if you cross the range then it gets converted into integer. Hence error possible lossy conversion
		c=30; // Reason --> By default any number is integer.
		d=20.52222222222222222222F; // error: incompatible types: possible lossy conversion from double to float --> d=20.5; Reason: By default any decimal digit is double. Now double is bigger than float. Solution: Use Literal: Float --> f/F ; Long --> l/L.       
		e=30.55555555555555555555555555555555555555555555555555555555555555555555555555;
		f=127; // Byte is the datatype where if you cross the range then it gets converted into integer. . Hence error possible lossy conversion
		System.out.println(d); // 20.522223 --> Conversion of precision into 6 digits no matter how many numbers are there after float. So it follows your precision limit of java compiler.
		System.out.println(e); 
	}
	public static void main(String ...args){
		test();
	}
}