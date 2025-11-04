package com.mesoneer.pizzastore.shared;

import ch.ivyteam.ivy.environment.Ivy;

public class AppUtils {
	public static final String PERSISTENCE_UNIT = Ivy.var().get("Persistence_Unit");
}
