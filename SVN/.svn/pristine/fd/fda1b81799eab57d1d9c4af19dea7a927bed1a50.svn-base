package com.nettom.ace.ucmdb.domain.model;


import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;


public class Attribute implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	String key;
	String name;
	int col;
	List<String> descriptions;
	String propertyName;
	private Class<?> clazz;
	private boolean isElementAdditionalInfo = false;
	private boolean isMandatory=false;
	
	public Attribute(String _name) {
		name = _name;
		propertyName =_name;
	}
	
	public Attribute(String _key, String _name, int _col) {
		key = _key;
		name = _name;
		col = _col;
	}
	public Attribute(String _key, String _name, int _col,String _propertyName) {
		key = _key;
		name = _name;
		col = _col;
		propertyName=_propertyName ;
	}
	public Attribute(String _key, String _name) {
		this(_key, _name, 0);
	}
	
	public String getName() {
		return name;
	}
	
	public String getKey() {
		return key;
	}
	
	public void setKey(String key) {
		this.key = key;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public int getCol() {
		return col;
	}
	
	public void setCol(int col) {
		this.col = col;
	}
	
	public void addDescription(String _desc) {
		if(descriptions == null)
		{
			descriptions = new LinkedList<String>();
		}
		descriptions.add(_desc);
	}
	
	public boolean hasDescription() {
		return descriptions != null && descriptions.size() > 0;
	}
	
	public String[] getDescriptions() {
		if(descriptions == null)
		{
			return new String[0];
		}
		else
		{
			return descriptions.toArray(new String[0]);
		}
	}

	public String getPropertyName() {
		return propertyName;
	}

	public void setPropertyName(String propertyName) {
		this.propertyName = propertyName;
	}

	public Class<?> getClazz() {
		return clazz;
	}

	public void setClazz(Class<?> clazz) {
		this.clazz = clazz;
	}

	public boolean isMandatory() {
		return isMandatory;
	}

	public void setMandatory(boolean isMandatory) {
		this.isMandatory = isMandatory;
	}

	@Override
	public String toString() {
		return name;
	}
	
	public boolean isElementAdditionalInfo() {
		return isElementAdditionalInfo;
	}

	public void setElementAdditionalInfo(boolean isElementAdditionalInfo) {
		this.isElementAdditionalInfo = isElementAdditionalInfo;
	}
	
}

