class Aaddhar{
void displayName(String name){
System.out.println("Name: "+name);
}
}

class EmployeeDeloitte extends Aaddhar {
@Override
void displayName(String name){
System.out.println("Name: "+name+" and got selected in Deloitte");
}
void exp(){
	System.out.println("3 yrs");
}
}
class EmployeeAcccenture extends Aaddhar {

}

class TCS extends EmployeeDeloitte{
	
	void displayName(String name){
System.out.println("Name: "+name+" and got selected in TCS");
}
	
	void exp(){
		System.out.println("3 years and going");
	}
}


class Main{
	public static void main(String ...args){
		EmployeeDeloitte ed = new EmployeeDeloitte();
		ed.displayName("Tridip");
		
		EmployeeAcccenture ea = new EmployeeAcccenture();
		ea.displayName("Tridip");
		TCS t = new TCS();
		t.displayName("Tridip");
		t.exp();
	}
}