package com.system.practise;

public class Order implements Comparable<Order>{

	private String orderName;
	private Double customerRating;

	public Order(String orderName, double customerRating) {
		this.orderName = orderName;
		this.customerRating = customerRating;
	}

	@Override
	public String toString() {
		return "Order Name: " + this.orderName + "Customer Rating: " + this.customerRating;
	}
	@Override
	public int compareTo(Order o) 
	{
	
		System.out.println("Comparing: "+ this.customerRating + " to " + o.customerRating);
		System.out.println("Result: "+ o.customerRating.compareTo(this.customerRating));
		return o.customerRating.compareTo(this.customerRating);
	}

}
