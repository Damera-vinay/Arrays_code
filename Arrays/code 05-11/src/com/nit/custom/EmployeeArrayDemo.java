package com.nit.custom;

import java.util.Scanner;

public class EmployeeArrayDemo {
	public static void main(String[] args) {
//		System.out.println("main");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of array");
		int size = Integer.parseInt(sc.nextLine());
		Employee emp[] = new Employee[size];
		
		for(int i=0;i<emp.length;i++) {
			System.out.println("Enetr id :");
			int id = Integer.parseInt(sc.nextLine());
			
			System.out.println("Enetr name :");
			String name = sc.nextLine();
//			sc.nextLine();
			
			System.out.println("Enetr salary :");
			double salary = Double.parseDouble(sc.nextLine());
			emp[i]=new Employee(id, name, salary);
		}
		for(int i=0;i<size;i++) {
			System.out.println(emp[i]);
		}
		
	}

}

class EmployeeDemo{
	private int id;
	private String name;
	private double Sal;
	public EmployeeDemo(int id, String name, double sal) {
		super();
		this.id = id;
		this.name = name;
		Sal = sal;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", Sal=" + Sal + "]";
	}
	
}
