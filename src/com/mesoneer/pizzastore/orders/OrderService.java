package com.mesoneer.pizzastore.orders;

import java.util.List;

import javax.faces.context.FacesContext;
import javax.persistence.EntityManager;

import com.mesoneer.pizzastore.persistences.PersistenceService;
import com.mesoneer.pizzastore.shared.AppUtils;
import com.mesoneer.pizzastore.shared.MessageUtils;

import ch.ivyteam.ivy.environment.Ivy;
import pizza.store.OrderEntity;

public class OrderService extends PersistenceService {
	
	public List<OrderEntity> getAllOrder(String orderStatus, String phone, String customerName) {
	    EntityManager em = super.getEntityManager();
	    
	    String jpql =
	    	    "SELECT DISTINCT o " +
	    	    "FROM OrderEntity o " +
	    	    "JOIN FETCH o.orderItems oi " +
	    	    "JOIN FETCH oi.product p " +
	    	    "WHERE o.status = :status " +
	    	    "AND o.phone like :phone " +
	    	    "AND LOWER(o.customerName) like :customerName " +
	    	    "ORDER BY o.createAt ASC";

	    List<OrderEntity> orders = em.createQuery(jpql, OrderEntity.class)
	    	    .setParameter("status", orderStatus)
	    	    .setParameter("phone", "%" + phone + "%")
	    	    .setParameter("customerName", "%" + customerName.toLowerCase() + "%")
	    	    .getResultList();

	    // Calculate totalPrice manually
	    for (OrderEntity order : orders) {
	        double total = order.getOrderItems().stream()
	            .mapToDouble(item -> item.getQuantity() * item.getProduct().getPrice())
	            .sum();
	        order.setTotalPrice(total);
	    }
	    	    
	    return orders;
	}
	
	public void updateOrder(OrderEntity order, String orderStatus) {
		order.setStatus(orderStatus);
	    Ivy.persistence().get(AppUtils.PERSISTENCE_UNIT).merge(order);
	    
	    FacesContext ctx = FacesContext.getCurrentInstance();
		MessageUtils.showSuccess(ctx, "Order is updated successfully!");
	}
	
	public static double calculateTotalPrice(OrderEntity order) {
	    return order.getOrderItems().stream()
	        .mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity())
	        .sum();
	}
	
}
