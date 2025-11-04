package com.mesoneer.pizzastore.entities;

public class Pizza {
	private String name;
	
	private Double price;
	
	public Pizza(String name, Double price) {
		super();
		this.name = name;
		this.price = price;
	}

	public Pizza() {
		super();
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}	
	
	
	
}
