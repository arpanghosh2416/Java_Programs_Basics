public class Base{
	public static void main(String args[]){
	Inherit4 ob1 = new Inherit4(); //Child ob = new Child();
	ob1.test(10);
	//ob1.test1();
	//ob1.test2();
	
	//Inherit4 ob12 = new Inherit4(10,20); //Child ob = new Child();
	System.out.println("-----------------------------------------");
	Inherit3 ob2 = new Inherit3(); // Parent ob = new Parent();
	ob2.test(10);
	//ob2.test1();
	
	//Inherit3 ob22 = new Inherit3(30,40); // Parent ob = new Parent();
	System.out.println("-----------------------------------------");
//	//Inherit4 ob = new Inherit3(); // Child ob = new Parent(); --> Logically impossible as it doesn't exist un realtime as well

	Inherit3 ob = new Inherit4(); // Parent ob = new Child();
	ob.test(10);
	//ob.test1();
//	//ob.test2();
	
	//Inherit3 ob23 = new Inherit4(50,60); // Parent ob = new Child();
	}
}