//Method Overriding
class Aaddhar{
void displayName(String name){
System.out.println("Name: "+name);
}
}

class Deloitte extends Aaddhar {

void displayName(String name){
System.out.println("Name: "+name+" overriding");
}
void displayName(String name, int i){
System.out.println("Name: "+name+" and got selected in Deloitte"+i);
}

void displayName(){
System.out.println("Name: ");
}
}

class Main{
	public static void main(String ...args){
		Deloitte ed = new Deloitte();
		ed.displayName("Tridip");
		ed.displayName("Tridip",5);
		ed.displayName();
	}
}


/*
Inheritance is a neccessity for method overriding, but its not a integral part to do method overriding. In other words, you may or may not use method overriding during inheritance.

Rules of method overriding:
1)  Return type is a mandatory
2) static or non-static is a mandatory part over here.
3) static cannot be a part of method overriding. Method overriding best solution goes with your non-static keyword.
4) method name must be same.
5) parameters should be exactly same as the method in the parent class.

method overloading rules + the first 3 rules.

In other words, child method should be exactly same with parent method.

Can we do both method overloading and overriding? --> Only method overloading is possible and its nots neccessity to have overriding along with that bcoz it will fetch the value from its parent property.
It is possible to do both.

*/