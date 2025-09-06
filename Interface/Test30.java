interface College{
	int fees=600000;
	int salary = 50000;
	static void feesStudent(){
		System.out.println("Read contract and pay fees = "+fees*1000);
	}
	static void salary(){
		System.out.println("Salary paid = "+salary*100);
	}
}
interface CollegeAccounts{
	void profit();
}
interface Students extends College{
	void discipline();
	void exam();
	static void feesStudent(){
		System.out.println("Contract Signed and paid fees = "+College.fees);
	}
}
interface Teacher extends College{
	void examCheck();
	static void salaryTeacher(){
		System.out.println("Salary received "+College.salary);
	}
}
class Audit implements CollegeAccounts, College{
	public static void feesStudent(){
		System.out.println("Total fees received = "+fees*1000);
	}
	public static void salary(){
		System.out.println("Total salary paid = "+salary*100);
	}
	public void profit(){
		int profit = College.fees*1000-College.salary*100;
		System.out.println("Profit Margin = "+profit);
	}
}
class StudentImpl implements Students{
	public void discipline(){
		System.out.println("Dress code and punctual");
	}
	public void exam(){
		System.out.println("No backlogs from exams or else no placement.");
	}
}
class TeacherImpl implements Teacher{
	public void examCheck(){
		System.out.println("500 papers checked");
	}
}

class Main{
	public static void main(String ...args){
		Students s;
		s= new StudentImpl();
		s.discipline();
		s.exam();
		Students.feesStudent();
		System.out.println("----------------");
		Teacher t = new TeacherImpl();
		t.examCheck();
		Teacher.salaryTeacher();
		System.out.println("----------------");
		CollegeAccounts iem = new Audit();
		iem.profit();
		
		//College iem1 = new Audit();
		Audit.feesStudent();
		Audit.salary();
		System.out.println("----------------");
		College.feesStudent();
		College.salary();
		
		
		
	}
}
