public class EmployeeMain
{
	//Main Class only.
	public static void main(String args[])
	{
	Employee emp1=new Employee();
	emp1.setEmpId("E1");
	emp1.setProjectId("Java");
	emp1.setName("Dipta Karar");
	System.out.println("EmployeeId : "+emp1.getEmpId()+" Project Id :"+emp1.getProjectId()+" Name : "+emp1.getName());
	Employee emp2=new Employee();
	emp2.setEmpId("E2");
	emp2.setProjectId("Iot and Python ML");
	emp2.setName("Poulami");
	System.out.println("EmployeeId : "+emp2.getEmpId()+" Project Id :"+emp2.getProjectId()+" Name : "+emp2.getName());
	//emp1.projectId="Python";
	//System.out.println(emp1.projectId);
	}
	
}