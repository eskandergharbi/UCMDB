package com.nettom.ace.ucmdb.domain.model;
import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class BasicNptObject implements Serializable {

	private static final long serialVersionUID = -3325147411349342428L;

	protected String id;
	protected String name;
	protected String objectId;
	protected PossibleNodeType nodeType;	
	
	
	
	public BasicNptObject() {
		super();
	}

	public BasicNptObject(String id) {
		this.id = id;
	}
	
	public BasicNptObject(String id, String name, PossibleNodeType nodeType) {
		this.id = id;
		this.name = name;
		this.nodeType = nodeType;
	}
	
	public BasicNptObject(String id,String name,String objectId,PossibleNodeType nodeType) {
		this.id = id;
		this.objectId = objectId;
		this.name = name;
		this.nodeType = nodeType;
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

	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	
}
