package com.mesoneer.pizzastore.entities;

import ch.ivyteam.ivy.business.data.store.context.BusinessCaseData;
import ch.ivyteam.ivy.scripting.objects.Date;

@BusinessCaseData
public class Order {
	
	public String id;
    public Date date;
    public String items;
    public String name;
    public String phone;
    public double price;
    public String status; // PENDING, CONFIRMED, COOKED, DELIVERED
    
	public Order(String id, Date date, String items, String name, String phone, double price, String status) {
		super();
		this.id = id;
		this.date = date;
		this.items = items;
		this.name = name;
		this.phone = phone;
		this.price = price;
		this.status = status;
	}

	public Order() {
		super();
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getItems() {
		return items;
	}

	public void setItems(String items) {
		this.items = items;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
    
    
}
