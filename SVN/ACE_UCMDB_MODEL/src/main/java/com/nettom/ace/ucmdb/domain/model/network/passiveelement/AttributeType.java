package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({ 
	@Type(value = ActiveNeAttribute.class, name = "ActiveNe"), 
	@Type(value = BooleanAttribute.class, name = "Boolean"), 
	@Type(value = DateAttribute.class, name = "Date"),
    @Type(value = DecimalAttribute.class, name = "Decimal"), 
    @Type(value = EnumAttribute.class, name = "Enumeration"), 
    @Type(value = IntegerAttribute.class, name = "Integer"),
    @Type(value = TextAttribute.class, name = "Text"), })
public abstract class AttributeType implements Serializable, Cloneable {
	
	/** default serialVersionUID */
	private static final long serialVersionUID = 1L;

	@JsonIgnore
	public abstract String getQualifiedName();
	
	@JsonIgnore
	public abstract Class<?> getEquivalentJavaClass();
	
	@JsonIgnore
	public boolean isNumber() {
		return false;
	}
	
	public String toString() {
		return getQualifiedName();
	}
	
	@Override
	public AttributeType clone() {
		try
		{
			return (AttributeType) super.clone();
		}
		catch(Exception e)
		{
			return null;
		}
	}
	
	@Override
	public boolean equals(Object obj) {
		
		if(obj instanceof AttributeType)
			return getQualifiedName().equals(((AttributeType) obj).getQualifiedName());
		
		return false;
	}
}
