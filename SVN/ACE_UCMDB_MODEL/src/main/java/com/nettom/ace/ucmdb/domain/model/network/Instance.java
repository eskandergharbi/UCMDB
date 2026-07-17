package com.nettom.ace.ucmdb.domain.model.network;



import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.InstanceType;


/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
public class Instance extends Followed implements EntryWithObjectId , EntryWithInstanceType {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	
	protected String name;
	protected String objectId;
	protected String instanceType;
	protected String versionId;
	
	// Constructors
	
	/** Default Constructor */
	public Instance() {
		super();
	}
	
	/** Minimal Constructor */
	public Instance(String id) {
		super();
		this.id = id;
	}
	
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getObjectId() {
		return objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	public String toString() {
		return getName();
	}
	
	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	/*@Transient
	@Override
	public String getTransientInstanceType() {
		return instanceTypeId;
	}*/

	//@Override
	public void setTransientInstanceType(String instanceType) {
		this.instanceType = instanceType;
	}
	
	@Transient
	public static <T extends Instance> Map<String, T> getInstancesByUpperObjectId(List<T> instances) {
		Map<String, T> result = new HashMap<String, T>();
		if(instances != null && !instances.isEmpty())
		{
			for (T instance : instances)
				if(instance.getObjectId() != null)
					result.put(instance.getObjectId().toUpperCase(), instance);
		}
		return result;
	}

	/*@Override
	public String getTransientInstanceType() {
		// TODO Auto-generated method stub
		return null;
	}*/

	//@Override
	public void setTransientInstanceType(InstanceType instanceType) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public InstanceType getTransientInstanceType() {
		// TODO Auto-generated method stub
		return null;
	}
	
}

