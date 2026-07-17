package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;
import java.util.Objects;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

public class LightNode implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String id;
	private String name;
	private String objectId;
	private PossibleNodeType nodeType;
	private String versionId;

	public LightNode() {
	}

	public LightNode(String id, String name, PossibleNodeType nodeType) {
		super();
		this.id = id;
		this.name = name;
		this.nodeType = nodeType;
	}
	public LightNode(String id, String name, String versionId) {
		super();
		this.id = id;
		this.name = name;
		this.versionId = versionId;
	}

	public LightNode(String id, String name, String objectId, PossibleNodeType nodeType) {
		super();
		this.id = id;
		this.name = name;
		this.objectId = objectId;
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

	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof LightNode)) return false;
		LightNode other = (LightNode) obj;
		return Objects.equals(this.id, other.id);
	}
	
	@Override
	public int hashCode() {
 		return super.hashCode();
	}

}
