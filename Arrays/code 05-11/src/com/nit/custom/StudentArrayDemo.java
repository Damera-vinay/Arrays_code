package com.nit.custom;

import java.util.Scanner;


public class StudentArrayDemo{

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		Employee arr[]=new Employee[3];
		
		for(int i=0;i<3;i++) {
		System.out.println("Enetr id :");
		int id = Integer.parseInt(sc.nextLine());
		
		System.out.println("Enetr name :");
		String name = sc.nextLine();		
		
		System.out.println("Enetr marks :");
		double marks = Double.parseDouble(sc.nextLine());
		arr[i]=new Employee(id,name,marks);
		
		
		}
       for(int i=0;i<3;i++) {
    	   System.out.println(arr[i]);
       }		

	}

}

class Employee{
	private int id;
	private String name;
	private double marks;
	public Employee(int id, String name, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	
	
	
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}
	
	}
	

