package com.nettom.ace.ucmdb.ui;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.vaadin.flow.data.binder.Result;
import com.vaadin.flow.data.binder.ValueContext;
import com.vaadin.flow.data.converter.Converter;

public class LocalDateTimeToLocalDateConverter implements Converter<LocalDate, LocalDateTime> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public Result<LocalDateTime> convertToModel(LocalDate value, ValueContext context) {
		if(value==null)
			value=LocalDate.now();
		return Result.ok(LocalDateTime.of(value, LocalTime.now()));
	}

	@Override
	public LocalDate convertToPresentation(LocalDateTime value, ValueContext context) {
		  if(value==null)
			  return LocalDate.now();
		return LocalDate.of(value.getYear(), value.getMonth(), value.getDayOfMonth());
	}

}
