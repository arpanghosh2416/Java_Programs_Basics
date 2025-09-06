sealed class Deloitte permits Naukri, IEM, LinkedIN{
	//Naukri, LinkedIN, IEM
	void job(){
System.out.println("Developer");
	}	
}
//(subclass Naukri must extend sealed class)
sealed class Naukri extends Deloitte //  this sealed class should have atleast one child class.
{
	void job(){
System.out.println("Developer from Naukri");
	}	
}

non-sealed class LinkedIN extends Deloitte{
	void job(){
System.out.println("Developer from LinkedIN");
	}	
}
sealed class A extends LinkedIN permits B{}
non-sealed class B extends A{}



final class IEM extends Deloitte{
	void job(){
System.out.println("Developer from IEM");
	}	
}

final class Monster //extends Deloitte //--> error: class is not allowed to extend sealed class: Deloitte (as it is not listed in its permits clause)
{
	void job(){
System.out.println("Developer from Monster but not from Deloitte policy");
	}	
}
//class Test extends IEM{} // error: cannot inherit from final IEM

non-sealed class Internshala extends Naukri{} //--> error: cannot inherit from final Naukri

class Main{
	public static void main(String args[]){
	Naukri n = new Naukri();
	n.job();
	
	
	LinkedIN l = new LinkedIN();
	l.job();
	
	IEM i = new IEM();
	i.job();
	
	
	Monster m = new Monster();
	m.job();
	}
}

/*
Advance Inheritance:

We will face today 4 new keywords: sealed...... permits; non-sealed; final
1) sealed keywords is always being followed by permits clause which is recommended but for sealed a subclass is neccessary. Please note that permits clause keyword is not neccessary in a sealed class.
2) non-sealed and final are individual keywords.
3) If the parent class is having these special sealed permissional keywords, then the child class should have one of these keywords(sealed;non-sealed;final)
4) If the class is not listed in permits clause, then that thief class cannot extend from the parent class.(Also multiple classes can be permited from the same permits clause.
4) By default the inherited related classes works as non-sealed only.
5)non-sealed keyword is used to cut out the sealed priviledges. So this is actually require to cut out the sealed label from the parent class. So basically any sealed parent class have a non-sealed child class just for inheritance purpose only or to cut off the sealed properties.
6) Sealed class can exist with / without permits clause.
7) Sealed class can have extends keyword and in addition to that we can have the permits keyword with it. So the extend keyword can be followed by permits keyword.

Rules:
Sealed class can be inherited by final class.
Sealed class can be inherited by non-sealed class.
Sealed class can be inherited by sealed class (along with the permits clause, if needed).


Final cannot be inherited by any of the special permissional keywords. In other words, final cannot be inherited at all.
Any child class cannot have these special permissional keywords unless and until the parent class have these special permissional keywords.

Non-sealed parent class can have sealed child class but that sealed child class should have one another child class(with permissional keywords).
Non-sealed parent class cannot have non-sealed child class.
Non-sealed parent class can have final child class.
*/
