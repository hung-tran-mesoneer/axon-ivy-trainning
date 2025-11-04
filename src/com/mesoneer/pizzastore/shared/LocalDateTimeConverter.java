package com.mesoneer.pizzastore.shared;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.FacesConverter;

@FacesConverter("localDateTimeConverter")
public class LocalDateTimeConverter implements Converter {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }

        LocalDateTime localDateTime = LocalDateTime.parse(value, FORMATTER);
        return java.sql.Timestamp.valueOf(localDateTime);
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value == null) {
            return "";
        }

        LocalDateTime localDateTime;

        if (value instanceof Timestamp) {
            localDateTime = ((Timestamp) value).toLocalDateTime();
        } else {
            localDateTime = (LocalDateTime) value;
        }

        return localDateTime.format(FORMATTER);
    }
}