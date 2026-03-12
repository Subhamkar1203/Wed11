package com.capgemini;

class Emp {
	private int id;
	private double salary;
	private String name;

	public Emp(int id, double salary, String name) {
		super();

		this.id = id;
		this.salary = salary;
		this.name = name;
	}

	void Display() {
		System.out.println(id);
		System.out.println(salary);
		System.out.println(name);

	}

}

class Dep extends Emp {

	private int depid;
	private String deptname;

	public Dep(int id, double salary, String name, int depid, String deptname) {
		super(id, salary, name);
		this.depid = depid;
		this.deptname = deptname;

	}
	
	void DisplayDept() {
		System.out.println(depid);
		System.out.println(deptname);
	}

}

public class Oops {
	public static void main(String[] args) {
	
		
		Dep emp = new Dep(1, 20000, "Subham", 1, "IT");
		emp.Display();
		emp.DisplayDept();
	}

}
