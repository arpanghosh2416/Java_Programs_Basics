//Data Type Casting
class A{
	public static void main(String ...args){
		test();
	}
	static void test(){
		int a=10;
		long b = a; //Implicit Casting
		System.out.println(((Object)b).getClass().getName());
		System.out.println(((Object)b).getClass().getSimpleName());
		long c = 10L;
		int d = (int)c; // Explicit type casting
		System.out.println(d);
		System.out.println(((Object)d).getClass().getName());
		System.out.println(((Object)d).getClass().getSimpleName());
		
		int e1 = 200; // auto conversion is possible in explicit casting only.
		byte f = (byte)e1; // incompatible types: possible lossy conversion from int to byte
		System.out.println(f);
		System.out.println(((Object)f).getClass().getName());
		System.out.println(((Object)f).getClass().getSimpleName());
		
		byte e = (byte)200; //direct auto conversion
		//int f = (int)e;
		System.out.println(e);
		System.out.println(((Object)e).getClass().getName());
		System.out.println(((Object)e).getClass().getSimpleName());
		
		int g = 33000;
		short h = (short)g;
		System.out.println(h);
		System.out.println(((Object)h).getClass().getName());
		System.out.println(((Object)h).getClass().getSimpleName());
		
		
		double a1= 2.2;
		float b1 = (float)a1;
		System.out.println(b1);
		System.out.println(((Object)b1).getClass().getName());
		System.out.println(((Object)b1).getClass().getSimpleName());
		
		
		double a2 = 3.2;
		long b2 = (long)a2;
		System.out.println(b2);
		System.out.println(((Object)b2).getClass().getName());
		System.out.println(((Object)b2).getClass().getSimpleName());
		
	}
}

/*
Precedence(low to high):
1. byte
2. short
3. int
4. long
5. float
6. double
JVM will automatically convert the low precedence data type into high precedence data type. --> Implicit Casting
For ex: int[low]  when assign in a long variable, it will automatically get converted into long[high]

When user forcefully, converts a high precedence data type into low precedence, this is explicit casting. ** There is a high chance of data loss.
*/