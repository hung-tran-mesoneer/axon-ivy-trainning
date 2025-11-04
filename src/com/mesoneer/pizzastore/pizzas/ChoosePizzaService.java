package com.mesoneer.pizzastore.pizzas;

import java.util.Arrays;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

import com.mesoneer.pizzastore.entities.Product;

import ch.ivyteam.ivy.environment.Ivy;
import pizza.store.ProductEntity;
import pizza.store.ChoosePizza.ChoosePizzaData;;

public class ChoosePizzaService {
	private List<Product> pizzas;
	private ChoosePizzaData data;

	public ChoosePizzaService() {
		super();
		this.pizzas = Arrays.asList(
			    new Product(1, "Margherita", 10.0),
			    new Product(2, "Pepperoni", 12.0),
			    new Product(3, "Hawaiian", 13.0),
			    new Product(4, "BBQ Chicken", 14.0),
			    new Product(5, "Veggie Supreme", 15.0)
			);
		
		data = new ChoosePizzaData();
	}
	
	public ChoosePizzaService(ChoosePizzaData data) {
	    this.data = data;
	  }
	
	public void selectPizza(ProductEntity pizzas) {
	    data.setSelectedPizza(pizzas);
	    data.setIsSelectedPizza(true);
	    Ivy.log().info("User clicked BACK – returning to Choose Pizza step. ", pizzas.getName(), pizzas);
	}

	public List<Product> getPizzas() {
		return pizzas;
	}

	public void setPizzas(List<Product> pizzas) {
		this.pizzas = pizzas;
	}
	
	public void log() {
		Ivy.log().info("User clicked BACK – returning to Choose Pizza step.");
	}
	
	public boolean isSelectedPizza() {
		if (data.getSelectedPizza() != null) {
			Ivy.log().info(data.getSelectedPizza().getId());
			data.setError(null);
			return true;
		} else {
			Ivy.log().info("Please select a pizza");
			data.setError("Please select a pizza");
			return false;
		}
	}
	
	public void setErrorMessage() {
		FacesContext.getCurrentInstance().addMessage(null, 
			    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Please select a pizza"));
	}
	
}
