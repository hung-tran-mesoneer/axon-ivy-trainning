package com.mesoneer.pizzastore.products;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;

import com.mesoneer.pizzastore.persistences.PersistenceService;
import pizza.store.ProductEntity;

public class ProductService extends PersistenceService{

	public List<ProductEntity> getAllProductByCategory(String categoryId) {
	    EntityManager em = super.getEntityManager();
	    
	    String jpql = "SELECT o FROM ProductEntity o where o.categoryId = :categoryId";
	    
	    TypedQuery<ProductEntity> query = em.createQuery(jpql, ProductEntity.class);
	    query.setParameter("categoryId", categoryId);

	    return query.getResultList();
	}
	
}
