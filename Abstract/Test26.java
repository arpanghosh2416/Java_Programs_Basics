//Generalization
/*
class Car{
	void brakes(){
		System.out.print("Brake testing done");
	}
	void engine(){
		System.out.print("Engine testing done");
	}
	void body(){
		System.out.print("Car Body testing done");
	}
}
*/
abstract class Car{
	abstract void brakes();
	abstract void engine();
	abstract void body();
}
//Audi, Bugatti, Lambo
abstract class Special extends Car{
	
}
//Specialization
class Audi extends Car{
	void brakes(){
		System.out.println("Special Brake testing done");
	}
	void engine(){
		System.out.println("V6 Engine testing done");
	}
	void body(){
		System.out.println("Lightweight Car Body testing done");
	}
	
	void test(){
		System.out.println("Lightweight Car Body testing done");
	}
}
class Bugatti extends Car{
	void brakes(){
		System.out.println("Vaccum Brake testing done");
	}
	void engine(){
		System.out.println("V12 Engine testing done");
	}
	void body(){
		System.out.println("Carbon Fibre Car Body testing done");
	}
}
class Lambo extends Car{
	void brakes(){
		System.out.println("Pump Brake testing done");
	}
	void engine(){
		System.out.println("V8 Engine testing done");
	}
	void body(){
		System.out.println("Special Carbon Alloy Car Body testing done");
	}
}

class Main{
	public static void main(String ...args){
		// Class ref var = new Class Cons(); A obj = new A();
		//Car c = new Car(); //Car is abstract; cannot be instantiated
		/*
		Audi a = new Audi();
		a.test();
		a.brakes();
		a.engine();
		a.body();
		
		Bugatti b = new Bugatti();
		b.brakes();
		b.engine();
		b.body();
		
		Lambo c = new Lambo();
		c.brakes();
		c.engine();
		c.body();
		*/
		
		//Dynamic Data Binding:
		// Parent Class <ref var> = new ExtendedChildClassCons();
		Car a;
		a = new Audi();
		a.brakes();
		a.engine();
		a.body();
		//a.test();
		
		a = new Bugatti();
		a.brakes();
		a.engine();
		a.body();
		
		a = new Lambo();
		a.brakes();
		a.engine();
		a.body();
	}
}