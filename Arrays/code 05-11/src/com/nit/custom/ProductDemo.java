package com.nit.custom;

import java.util.Scanner;

public class ProductDemo {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter size :");
		int size = Integer.parseInt(sc.nextLine());
		Product arr[]=new Product[size];
		
		for(int i=0;i<arr.length;i++) {
			System.out.println("Enter details of product :"+(i+1));
			System.out.println("Enetr product id :");
			int id = Integer.parseInt(sc.nextLine());
			
			System.out.println("Enetr product name :");
			String name = sc.nextLine();
//			sc.nextLine();
			
			System.out.println("Enetr price :");
			double price = Double.parseDouble(sc.nextLine());
			arr[i]= new Product(id, name, price);

			
		     
		}
		System.out.println("Enter product id to search :");
		int pid=Integer.parseInt(sc.nextLine());
		boolean isFound=false;
		for(int i=0;i<size;i++) {
			if(pid == arr[i].getId()) {
				System.out.println(arr[i]);
			}
		}
	   if(isFound==false) {
		   System.out.println("Product with ID "+pid+" not found.");
	   }

	   
	   
	}

}








class Product{
	private int id;
	private String name;
	private double price;
	public Product(int id, String name, double price) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	}
//	 public Product(Product p) {
//		 
//	 }
	
	
	
	public int getId() {
		return id;
	}

	

	public void setId(int id) {
		this.id = id;
	}




	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
		
}

