/*OOps completed in Java:
1)Polymorphism(Compile and Runtime)
2)Inheritance
3)Encapsulation
4)Data Abstraction-->Showing relevant data to the user --> 2 parts --> Generlization TO Specialization and data binding
*/

/*
Methods which don't have a body are needed to be declared as abstract.
The moment you declare any one method as abstract, then you also need to make that class as abstract.
So abstract class might contain Non-static methods and static methods.
Abstract class cannot have objects even after having a constructor.
Why? --> As abstract class will be the parent class and it will have atleast one abstract method so, Java obstructs the rule of creating an object so that we cannot call the abstract method. But, the child class which can be a non-abstract class must have the object class so, abstract class have a constructor to invoke the java.lang.Object class so that the subclass can have the objects as it extends the parent abstract class.
Abstract class can also have non-static and static variables.
That non-abstract child class needs to override atleast the abstract methods which is present and is being derived from the abstract parent class.
*/
abstract class Doctor //extends java.lang.Object
{ //Generalization
int a=10; // non-static  instance variables
static int  b = 20; //static  instance variables
/* JVM internally:
Doctor(){
	super(); --> Object class Constructor.
}
*/
Doctor(){
	super();
}
/*
Doctor(int a){
	this.a = a;
}
*/
	public abstract void doctorExam();
	public abstract void hosIntern();
	public abstract void mbbs();
	public abstract void generalFiveYears();
	public void hs(){
		//Non-static method without abstract
		System.out.println("HS --> Science should be greater than 80%");
	}
	static void hsBiology(){
		//Static method without abstract
		System.out.println("HS-Biology --> Must have a score more than 85% "+b);
	}
	static{
		System.out.println("Hello from Doctor");
	}
}
class Cardiologist extends Doctor{
/*JVM internally:
Cardiologist(){
	super();
	}
*/

	@Override
	public void doctorExam(){
		System.out.println("Doctor Exam should be given and score must be above 90%");
	}
	@Override
	public void hosIntern(){
	System.out.println("Doctor should intern atleast a small private hospital");
	}
	@Override
	public void mbbs(){
	System.out.println("Doctor should degree of atleast 5 years full time");
	}
	@Override
	public void generalFiveYears(){
	System.out.println("Doctor should have a experience of more than 3 years"); 
	}
	@Override
	public void hs(){
	System.out.println("HS --> Science should be greater than 85%");
	}
	public static void hsBiology(){
		System.out.println("HS-Biology --> Must have a score more than 90% for Cardiologist "+b);
	}
	public static void main(String args[])
	{
		//Doctor doc = new Doctor();//Doctor is abstract; cannot be instantiated
		Cardiologist doc = new Cardiologist();
		doc.hs();
		doc.doctorExam();
		doc.hosIntern();
		doc.mbbs();
		doc.generalFiveYears();
		doc.hs();
		//doc.hsBiology(); //--> wrong usage --> You are accessing a static method using an object.
		//Doctor.hsBiology();
		hsBiology();
		System.out.println(doc.a);
		System.out.println(b);
		
		//Cardiologist doc1 = new Doctor(10);
	}


}
