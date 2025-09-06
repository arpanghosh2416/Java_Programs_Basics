class A{
	void test(){
		System.out.println("test");
	}
	void test1(){
		System.out.println("test1");
	}
	void test2(){
		System.out.println("test2");
	}
	/*
	Test2.java:13: error: varargs notation not allowed on receiver parameter
        static public void main(String ....args){*/
	//main method --> main thread
	static public void main(String ...args){
		//A ob = new A();
		//ob.test1();
		System.out.println(Thread.currentThread().getName());
	}
}
//Compiler do: 1) Tries to send syntax error free code to jvm 2) Tries to check as much as possible in the code to make the code abide by the rules and policy of the Java.
//How to check the detailed compilation process: javac -verbose <Filename>.java
//How to check the java class : javap <ClassName>

/*
Test2.java:13: error: <identifier> expected --> when jvm does not find any kind of main thread signature.**
        static void public main(String[] args){
                   ^
Test2.java:13: error: '(' expected --> jvm expects to be this as normal method
        static void public main(String[] args){ --> static void public1(){}
                    ^
Test2.java:13: error: invalid method declaration; return type required --> void return type
        static void public main(String[] args){
                           ^
3 errors
*/

/*
JVM main thread signature policy file is written as:
1) public static void main(String args[])
2) public static void main(String []args)
3) public static void main(String ...args)
4) static public void main(String args[])
5) static public void main(String[] args)
6) static public void main(String ...args)
*/