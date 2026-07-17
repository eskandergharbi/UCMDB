package com.nettom.ace.ucmdb.support;

import java.sql.Date;
import java.time.LocalDateTime;
import java.time.LocalTime;

import javax.persistence.AttributeConverter;
import javax.persistence.Converter;

@Converter
public class LocalDateTimeConverter implements AttributeConverter<LocalDateTime, Date> {

	@Override
	public Date convertToDatabaseColumn(LocalDateTime entityValue) {
		if (entityValue == null) {
			return null;
		}
		return Date.valueOf(entityValue.toLocalDate());
	}

	@Override
	public LocalDateTime convertToEntityAttribute(Date databaseValue) {
		if (databaseValue == null) {
			return null;
		}
		return LocalDateTime.of(databaseValue.toLocalDate(), LocalTime.now());
	}
}
