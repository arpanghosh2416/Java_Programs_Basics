class Aaddhar{
	int j = 10;
	int k = 30;
void displayName(String name){
System.out.println("Name: "+name);
}
void test(int i){
System.out.println(i);
}
}

class Deloitte extends Aaddhar {
int k=50;  // variable overriding
//j=20; wrong
void displayName(String name){
name="Arpan";
System.out.println("Name: "+name+" overriding");
}
void displayName(String name, int i){
System.out.println("Name: "+name+" and got selected in Deloitte"+i);
}

void displayName(){
System.out.println("Name: ");
}
}

class KP extends Deloitte{
	void displayName(String name){
		System.out.println(name+"@kp.org");
	}
	
}

class Main{
	public static void main(String ...args){
		Deloitte ed = new Deloitte();
		ed.displayName("Tridip");
		ed.displayName("Tridip",5);
		ed.displayName();
		ed.test(10);
		KP k = new KP();
		k.displayName("Arpan");
		System.out.println();
		ed.j = 20;
		System.out.println(ed.j);
		System.out.println();
		System.out.println(k.j);
		System.out.println(k.k);
	}
}

/*
What is the role of a local variable in inheritance?
--> Is method overriding inclueded?
If No --> Local variable is not a concern in inheritance.
If Yes, --> Local variable will act if the method is overriden as per the latest method in child class.

Instance Variable with Method Overriding:
1)In parent class if any instance variable is present and its changed by object of the child class, then it will be reflected only for that class not not in other child classes.
2)1)In parent class if any instance variable is present and its changed within the parameters of the child class directly, then it acts like a variable overriding and it gets totally changed in other child classes.
*/