/*
/*
WAP to an employee where employee id and their project id and their name is encapsulated. This program should be having a getter and setter method and implement it in Main class.
*/
//POJO &POJI
// POJO - Plain Old Java Objects
//POJI -  Plain Old Java Interface. --> Here will be your data binding.
//POJO - Here will be your encapsulation concepts

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Employee
{
	//This is your boiler plate code. Lombok reduces boiler plate codes by using some dependencies.
	//Business Logic
	private String empId;
	private String projectId;
	private String name;	
	
	/*
	public Employee(String empId, String projectId, String name)
	{
		this.empId=empId;
		this.projectId=projectId;
		this.name=name;
	}
	public Employee()
	{

	}
	*/
	
	//Getter
	/*
	public String getEmpId()
	{
		return empId;
	}
	
	//Setter
	public void setEmpId(String empId)
	{
		this.empId=empId;
	}
	//Getter
	public String getProjectId()
	{
		return projectId;
	}
	
	//Setter
	public void setProjectId(String projectId)
	{
		this.projectId=projectId;
	}
	//Getter
	public String getName()
	{
		return name;
	}
	
	//Setter
	public void setName(String name)
	{
		this.name=name;
	}
	*/
}
