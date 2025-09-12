//Advance Inheritance:
/*
We will face today 4 new keywords: sealed...... permits; non-sealed; final
1) sealed keywords is always being followed by permits.
2) non-sealed and final are individual keywords.
3) If the parent class is having these special permissional keywords, then the child class should have one of these keywords(sealed;non-sealed;final)
4) If the class is not listed in permits clause, then that thief class cannot extend from the parent class.(Also multiple classes can be permited from the same permits clause.
4) By default the inherited related classes works as non-sealed only.
5)non-sealed keyword is used to cut out the sealed priviledges. So this is actually require to cut out the sealed label from the parent class. So basically any sealed parent class have a non-sealed child class just for inheritance purpose only or to cut off the sealed properties.
6) Sealed class can exist with / without permits clause.
7) Sealed class can have extends keyword and in addition to that we can have the permits keyword with it.

*/
sealed class Accenture permits College1,College2{
	public void acc(){
	System.out.println("System Analyst - 20000");}
}
sealed class Deloitte permits Naukri{
	public void del(){
	System.out.println("Associate Analyst - 25000");}
}

class SAP{
	public void sap(){
	System.out.println("Scholar and MTech - 25000");}
}
final class Oracle{
	public static void main(String args[]){
	Oracle o = new Oracle();
	o.orc();
	}
	public void orc(){
	//Oracle o = new Oracle(); // Stack Memory is smaller and it gets StackOverflowError --> Exception in thread "main" java.lang.StackOverflowError
	//o.orc();
	System.out.println("MTech Senior Developer from Oracle Careers page only- 95000");}
}


final class College1 extends Accenture{ 
	public static void main(String args[]){
	College1 ob = new College1();
	ob.acc();}
}

sealed class Naukri extends Deloitte permits Internshala{
	public static void main(String args[]){
		
	Naukri ob = new Naukri();
	ob.del();
	}
}
non-sealed class College2 extends Accenture{ // These class is forbidden to be inherited.
	public static void main(String args[]){
	College2 ob = new College2();
	ob.acc();}
}


final class LinkedIn extends SAP{
	public static void main(String args[]){
	LinkedIn ob = new LinkedIn();
	ob.sap();}
}

non-sealed class Internshala extends Naukri{
	public static void main(String args[]){
		
	Internshala ob = new Internshala();
	ob.del();
	}
	public void del(){
	System.out.println("Associate Analyst - 25000 from Internshala via Naukri");
	}
	
}

 class CareerHunt {
 }
	

/*
Sealed class can be inherited by final class.
Sealed class can be inherited by non-sealed class.
Sealed class can be inherited by sealed class (along with the permits clause, if needed).


Final cannot be inherited by any of the special permissional keywords. In other words, final cannot be inherited at all.
Any child class cannot have these special permissional keywords unless and until the parent class have these special permissional keywords.

Non-sealed parent class cannot have sealed child class.
Non-sealed parent class cannot have non-sealed child class.
Non-sealed parent class cannot have final child class.
*/