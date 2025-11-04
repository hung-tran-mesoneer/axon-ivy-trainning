package com.mesoneer.pizzastore.drinks;

import java.util.Arrays;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

import com.mesoneer.pizzastore.entities.Product;

import ch.ivyteam.ivy.environment.Ivy;
import pizza.store.ProductEntity;
import pizza.store.ChooseDrink.ChooseDrinkData;

public class ChooseDrinkService {
	private List<Product> drinks;
	private ChooseDrinkData data;
	public ChooseDrinkService() {
		super();
		
		this.drinks = Arrays.asList(
				new Product(6, "Coca", 6.0),
				new Product(7, "Pepsi", 6.0)
				
		);
		
		this.data = new ChooseDrinkData();
		
	}
	
	public void selectPizza(ProductEntity drink) {
	    data.setSelectedDrink(drink);
	    Ivy.log().info("Selected pizza: " + drink.getName());
	}

	public List<Product> getDrinks() {
		return drinks;
	}

	public void setDrinks(List<Product> drinks) {
		this.drinks = drinks;
	}
	
	public void selectDrink(ProductEntity product) {
	    data.setSelectedDrink(product);
	    Ivy.log().info("Selected pizza: " + product.getName());
	}
	
	public void setErrorMessage() {
		FacesContext.getCurrentInstance().addMessage(null, 
			    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Please select a drink"));
	}
	
}
