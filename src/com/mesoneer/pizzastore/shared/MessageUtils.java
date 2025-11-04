package com.mesoneer.pizzastore.shared;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

public class MessageUtils {

	public static void showSuccess(FacesContext ctx, String message) {
	    ctx.addMessage(null, 
	        new FacesMessage(FacesMessage.SEVERITY_INFO, "Success", message));
	}
	
}
