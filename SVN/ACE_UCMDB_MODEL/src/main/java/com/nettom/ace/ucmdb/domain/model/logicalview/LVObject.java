package com.nettom.ace.ucmdb.domain.model.logicalview;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;

@XmlAccessorType(XmlAccessType.PROPERTY)
public class LVObject implements Serializable {
	
	/** serialVersionUID */
    private static final long serialVersionUID = 1L;
    
	protected String objectId;
	private Map<String, String> properties;
	
	public LVObject() {
		
	}
	
	public LVObject(String objectId) {
		
		this.objectId = objectId;
		properties = new HashMap<String, String>();
	}
	
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((objectId == null) ? 0 : objectId.hashCode());
		return result;
	}
	
	public boolean equals(Object obj) {
		if(this == obj)
			return true;
		if(obj == null)
			return false;
		if(getClass() != obj.getClass())
			return false;
		LVObject other = (LVObject) obj;
		if(objectId == null)
		{
			if(other.objectId != null)
				return false;
		}
		else if(!objectId.equals(other.objectId))
			return false;
		return true;
	}
	
	public String getObjectId() {
		return objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	public void addProperty(String entryKey, String entryValue) {
		properties.put(entryKey, entryValue);
	}
	
	public Map<String, String> getProperties() {
		return properties;
	}
	
}
