class Client{
	public static void projectAssign(){
		System.out.println("E-commerce model combined with Java and Python. Deadline 26/04/2024 at 11.00 am");
	}
}
class Boss extends Client{
public static void projectManagerAssign(){
System.out.println("E-commerce model combined with Java and Python asssigned to PM1 and PM2. Deadline 25/04/2024 at 11.00 am");
}
public static void projectDelivered(){
	System.out.println("Project delivered to client");
}
}
interface PM1{
	void pythonModel();
	void deadline();
}
interface PM2 extends PM1{
	void javaModel();
}
class Poulami implements PM2{
public void pythonModel(){
System.out.println("Python Model");
}
	public void deadline(){
		System.out.println("Deadline 25/04/2024 at 11.00 am. Project Submitted to PM2.");
	}
	public void javaModel(){
	System.out.println("Java Model");
	}
}
class Main
{
	public static void main(String args[]){
		Boss.projectAssign();
		Boss.projectManagerAssign();
		PM2 t = new Poulami();
		t.pythonModel();
		t.javaModel();
		t.deadline();
		Boss.projectDelivered();
	}
}