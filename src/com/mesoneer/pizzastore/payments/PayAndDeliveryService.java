package com.mesoneer.pizzastore.payments;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.faces.context.FacesContext;

import com.mesoneer.pizzastore.entities.Product;
import com.mesoneer.pizzastore.shared.AppUtils;
import com.mesoneer.pizzastore.shared.MessageUtils;
import com.mesoneer.pizzastore.shared.OrderStatus;

import ch.ivyteam.ivy.environment.Ivy;
import pizza.store.OrderEntity;
import pizza.store.OrderItemEntity;
import pizza.store.ProductEntity;

public class PayAndDeliveryService {
	private List<Product> selectProducts;
	
	public PayAndDeliveryService() {
		super();
		selectProducts = new ArrayList<>();
	}
	
	public void addProduct(Product product) {
		this.selectProducts.add(product);
		
		Ivy.log().info("Add to cart!");
	}
	
	public void addProduct(List<Product> products) {
		this.selectProducts.addAll(products);
		
		Ivy.log().info("Add to cart!");
	}

	public List<Product> getSelectProducts() {
		return selectProducts;
	}

	public void setSelectProducts(List<Product> selectProducts) {
		this.selectProducts = selectProducts;
	}
	
	public void confirmOrder(String name, String phone, String address, List<ProductEntity> products) {
		// Create new order
        OrderEntity order = new OrderEntity();
        order.setPhone(phone);
        order.setCustomerName(name);
        order.setAddress(address);
        order.setStatus(OrderStatus.PENDING.name());
        order.setCreateAt(new Timestamp(System.currentTimeMillis()));
        
        // Initialize an empty list for OrderItemEntity
        List<OrderItemEntity> orderItems = new ArrayList<>();

        // Map selectedProducts -> OrderItemEntity
        for (ProductEntity product : products) {
            OrderItemEntity item = new OrderItemEntity();
            
         // Find existing product from DB by ID
            ProductEntity productEntity = Ivy.persistence()
                .get(AppUtils.PERSISTENCE_UNIT)
                .find(ProductEntity.class, product.getId());
            
            if (productEntity == null) {
                throw new RuntimeException("Product not found with ID: " + product.getId());
            }

            item.setProduct(productEntity);
            
            item.setOrder(order);
            item.setQuantity(product.getQuantity());

            orderItems.add(item);
        }

        // Attach items to order
        order.setOrderItems(orderItems);

        Ivy.persistence().get(AppUtils.PERSISTENCE_UNIT).persist(order);
        
        FacesContext ctx = FacesContext.getCurrentInstance();
		MessageUtils.showSuccess(ctx, "Pizza added successfully!");
	}
	
	public List<ProductEntity> updateQuantity(List<ProductEntity> products, ProductEntity product) {
	    if (products == null || product == null || product.getId() == null) {
	        return products; // nothing to update
	    }

	    for (ProductEntity p : products) {
	        if (p.getId().equals(product.getId())) {
	            int newQuantity = product.getQuantity();

	            // enforce minimum quantity = 1
	            if (newQuantity < 1) {
	                newQuantity = 1;
	            }

	            p.setQuantity(newQuantity);
	            break;
	        }
	    }
	    
		return products;
	}	
	
	public void showSuccessOrder() {
		FacesContext ctx = FacesContext.getCurrentInstance();
		MessageUtils.showSuccess(ctx, "Pizza added successfully!");
	}
}
