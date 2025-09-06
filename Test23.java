class Aaddhar{
	int j=20;
	static int i; // this is not taking part in inheritance.
Aaddhar(){
int i = 10;
System.out.println(i);	
}
Aaddhar(int k){
System.out.println(k);	
}
void test(int z){
	int k = 100;
	System.out.println(k);
}
}

class Deloitte extends Aaddhar {
	int j1 = super.j;
	int j;
Deloitte(){
	super(30);	
	super.test(50);
	System.out.println(super.j);
}
void test1(){
	System.out.println(super.j);
	super.test(50);
}
void test(int i){
	super.test(50);
	System.out.println(j1);
}
}

class Main{
	public static void main(String ...args){
		Deloitte ed = new Deloitte();
		ed.test1();
		ed.test(0);
		
	}
}


/*
super keyword: It calls up the value or object from parent class.
Constructor:
1) It should be the first statement in constructor.
2)It can consist of parameters for calling parameter constructor or no parameters for default constructor.

Variable(Instance):
1)super.instance_variable can be called from constructor or method or you can use it in another instance variable.

Method(In constructor or different Method or within the Method Overriding:
a)super.method(if Parameters are there, give in this brackets) can be used in constructor, in other methods or in method overriding.


Why static doesn't take part in inheritance?
Static keyword is stored in heap memory, which is associated with your memory location. Now lets say, we allowed static to take part in inheritance and which means we also reuse the whole code. So, in that sense, I am reusing the static variable which in other terms we are reusing the memory location and or making another copy of the memory location and giving its access to child class. Now n this scenario, lets say I am calling the static variable present in child class. Now if I say child_class.static_variable_i, so which variable memory location will work as it will result an ambiguity. The memory location in parent and child class will be same if static have taken part in inheritance, so jvm will be confused which memory location to point to call the static variable.
So, to prevent this disaster/ambiguity, static doesn't take part in inheritance.
*/