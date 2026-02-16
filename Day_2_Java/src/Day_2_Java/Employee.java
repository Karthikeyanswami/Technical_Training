package Day_2_Java;

import java.util.List;

public class Employee{

	private int empcode;

	private String empname;

	private int salary;
	private List<String> skills;

	public Employee() {

	}

	public Employee(int empcode,String empname,int salary, List<String> skills) {

		this.empcode=empcode;

		this.empname=empname;

		this.salary=salary;
		this.skills = skills;

	}

	public int getEmpcode() {

		return empcode;

	}

	public void setEmpcode(int empcode) {

		this.empcode = empcode;

	}

	public String getEmpname() {

		return empname;

	}

	public void setEmpname(String empname) {

		this.empname = empname;

	}

	public int getSalary() {

		return salary;

	}

	public void setSalary(int salary) {

		this.salary = salary;

	}
	
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}

	public List<String> getSkills() {
		return skills;
	}
	

}

 
