class A{
	//Method Overloading / Compile Time Polymorphism
	 int student(String subject,String grade){
		return 10;
	}
	static void student(String subject, int marks){
		
	}
	static void student(String subject, boolean state){
		
	}
	/*
	static void student(String subject, String grade){
		
	}
	*/
	static void student(int marks,String subject ){
		
	}
	String student(String marks, boolean state, String subject){
		return "Success";
	}
}

class Main{
	public static void main(String ...args){
		A a = new A();
		
		a.student("Java", "A");
		a.student("Python",95);
		a.student("SQL", true);
		a.student(90, "ReactJS");
		
	}
}

/*
Method Overloading:
Only thing matters is your method name and parameters(Method signature).
Method name should be same but parameters should be different.

Parameters + Method Name - Method Signature.

Note: Static keyword and method return type does not take part in method overloading.
Data type matters in the parameters and not the variable name.
1)Parameters needs to be different in these ways:
a)Quantity of the data types should not be same.
b)Sequence/order of the data types should not be same.
c)You can apply point a and b, i.e. you can change the sequnce and quantity of data type in a combined manner.
d) You can have different set of data types
*/