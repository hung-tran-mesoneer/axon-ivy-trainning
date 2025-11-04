package com.mesoneer.pizzastore.shared;

public enum ProductCategory {
	PIZZA("1"),
    DRINK("2");

    private final String code;

    ProductCategory(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}