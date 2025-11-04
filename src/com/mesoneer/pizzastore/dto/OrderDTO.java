package com.mesoneer.pizzastore.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import pizza.store.OrderItemEntity;

public class OrderDTO {
	
	/**
	 * 
	 */
	private Integer id;
    private String status;
    private java.time.LocalDateTime createAt;
    private String customerName;
    private String phone;
    private String address;
    private List<OrderItemEntity> orderItems;
	private Double totalPrice;

	public OrderDTO(int id, String status, LocalDateTime createAt, String customerName, String phone,
			String address, List<OrderItemEntity> orderItems, double totalPrice) {
		super();
		this.id = id;
		this.status = status;
		this.createAt = createAt;
		this.customerName = customerName;
		this.phone = phone;
		this.address = address;
		this.orderItems = orderItems;
		this.totalPrice = totalPrice;
	}
	
	public OrderDTO(int id, String status, LocalDateTime createAt, String customerName, String phone,
			String address, double totalPrice) {
		super();
		this.id = id;
		this.status = status;
		this.createAt = createAt;
		this.customerName = customerName;
		this.phone = phone;
		this.address = address;
		this.orderItems = new ArrayList<>();
		this.totalPrice = totalPrice;
	}

	public OrderDTO() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public java.time.LocalDateTime getCreateAt() {
		return createAt;
	}

	public void setCreateAt(java.time.LocalDateTime createAt) {
		this.createAt = createAt;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public List<OrderItemEntity> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<OrderItemEntity> orderItems) {
		this.orderItems = orderItems;
	}
	
	

	
}
