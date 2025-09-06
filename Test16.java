class Tridip{
	/*
	Parameter is done to reduce boilerplate code(refers to lengthy and bulky code which should be avoided).
	Parameter is done for the reusability purpose.
	Parameter is done to subjectify the concept of polymorphism.
	Parameter is associated with method
	*/
	//If the method is passed into stack memory jvm checks first with the parameter, if not passed, nothing will happen.
	static void travel(String mode)//formal argument is to represent a method.
	{
		//int a;
		System.out.println(mode);
		//System.out.println(a);
		
	}
	
	String student(String subject){
		//System.out.println(subject);
		return subject;
		//System.out.println(subject);// error: unreachable statement
	}
	
	static void adda(String cha){
		System.out.println(cha);
	}
	
}

class Main{
	public static void main(String ...args){
		//Tridip.travel("Bike"); // actual arguments means giving actual value
		Tridip t = new Tridip();
		System.out.println(t.student("Java"));
		String a = t.student("Java");
		System.out.println(a);
		if(a.equalsIgnoreCase("Java"))
			System.out.println("Currently learning");
		Tridip.adda("Ginger Tea");
		
		//Tridip.travel("Car");
		Tridip t1 = new Tridip();
		String b = t1.student("Python");
		System.out.println(b);
		Tridip.adda("Normal Tea");
		
	}
}