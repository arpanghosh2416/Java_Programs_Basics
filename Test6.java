class Student{
	
	void study(){
		System.out.println("Computer");
	}
	void exam(){
		System.out.println("Semester");
	}
}

class Main{
	public static void main(String ...args)
	{
		Student tridip = new Student();
		tridip.study();
		tridip.exam();
		Student arpan = new Student();
		arpan.study();
		arpan.exam();
	}
}