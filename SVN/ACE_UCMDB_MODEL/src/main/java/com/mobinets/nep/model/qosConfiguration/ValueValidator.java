package com.mobinets.nep.model.qosConfiguration;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonSubTypes.Type;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeInfo.Id;

@JsonTypeInfo(use = Id.CLASS,
include = JsonTypeInfo.As.PROPERTY,
property = "type")
@JsonSubTypes({
@Type(value = ConstantValueValidator.class , name = "Constant"),
@Type(value = IntegerValueValidator.class , name = "Integer"),
@Type(value = FloatValueValidator.class , name = "Float"),
@Type(value = NodeInterfaceValueValidator.class , name ="NodeInterfaceBean"),
@Type(value = BoardValueValidator.class , name ="Board"),
@Type(value = RegexValidator.class , name = "Regex"),
@Type(value = Pointer.class , name = "Pointer")

})
public abstract class ValueValidator  implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private boolean isUniquePerNe;
	private boolean isUniquePerNetwork;
	private List<Pointer> pointers = new ArrayList<Pointer>();
		
	
	public ValueValidator() {
		
	}
	
	public boolean isUniquePerNe() {
		return isUniquePerNe;
	}

	public void setUniquePerNe(boolean isUniquePerNe) {
		this.isUniquePerNe = isUniquePerNe;
	}

	public boolean isUniquePerNetwork() {
		return isUniquePerNetwork;
	}

	public void setUniquePerNetwork(boolean isUniquePerNetwork) {
		this.isUniquePerNetwork = isUniquePerNetwork;
	}

	public List<Pointer> getPointers() {
		return pointers;
	}

	public void setPointers(List<Pointer> pointers) {
		this.pointers = pointers;
	}

	@JsonIgnore
	public boolean isValidFormat(String value) {
		return true;
	}
	

}
