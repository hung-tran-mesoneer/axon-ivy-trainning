package com.mesoneer.pizzastore.users;

import java.util.List;
import java.util.stream.Collectors;

import javax.faces.context.FacesContext;

import ch.ivyteam.ivy.environment.Ivy;
import ch.ivyteam.ivy.security.IRole;
import ch.ivyteam.ivy.security.IUser;
import pizza.store.Login.LoginData;

public class UserService {
	
	private LoginData loginData;

	public UserService() {
		super();
		this.loginData = new LoginData();
	}
	
	public static List<String> getRoleNames() {
		IUser user = Ivy.session().getSessionUser();

		// Extract role names as a List<String>
		List<String> roleNames = user.getRoles()
		                             .stream()
		                             .map(IRole::getName)
		                             .collect(Collectors.toList());
		
		return roleNames;

	}
	
	public boolean login(String username, String password) {
	    loginData.setSuccess(false);
	    loginData.setMessage("Username or password is not correct!");

	    try {
	        // Validate credentials and set session user
	        boolean loggedIn = Ivy.session().loginSessionUser(username, password);

	        if (!loggedIn) {
	            loginData.setMessage("Invalid username or password!");
	            return false;
	        }

	        loginData.setSuccess(true);
	        loginData.setMessage("Login successful!");
	        
	        // Fetch authenticated user from Ivy
	        IUser user = Ivy.security().users().find(username);
	        FacesContext.getCurrentInstance()
	            .getExternalContext()
	            .getSessionMap()
	            .put("user", user);
	
		    return true;

	    } catch (Exception e) {
	        Ivy.log().error("Login failed", e);
	        loginData.setMessage("Login error: " + e.getMessage());
	        return false;
	    }
	}
	
	public List<String> getRolesByUsername(String username) {
	    IUser user = Ivy.security().users().find(username);
	    if (user == null) {
	        return List.of(); // or throw exception
	    }

	    return user.getRoles()
	               .stream()
	               .map(IRole::getName)
	               .collect(Collectors.toList());
	}


	
}
