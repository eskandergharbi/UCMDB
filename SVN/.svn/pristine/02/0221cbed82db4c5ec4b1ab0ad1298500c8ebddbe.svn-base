package com.nettom.ace.ucmdb.domain.dto;

public class LightSubInterface {

	private String id;
	private String name;
	private String nodeId;
	private String versionId;
	private String nodeInterfaceId;

	public LightSubInterface() {
	}

	public LightSubInterface(String id, String name, String nodeId, String versionId,String nodeInterfaceId) {
		super();
		this.id = id;
		this.name=name;
		this.nodeId = nodeId;
		this.versionId = versionId;
		this.nodeInterfaceId = nodeInterfaceId;
	}

	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getNodeId() {
		return nodeId;
	}
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getNodeInterfaceId() {
		return nodeInterfaceId;
	}
	public void setNodeInterfaceId(String nodeInterfaceId) {
		this.nodeInterfaceId = nodeInterfaceId;
	}
	@Override
	public boolean equals(Object obj) {

		if (obj == null)
			return false;

		else if (obj == this)
			return true;

		else if (obj instanceof LightSubInterface) {
			LightSubInterface npsObject = (LightSubInterface) obj;

			if (npsObject.getId() != null)
				return npsObject.getId().equals(getId());
			else if (getId() == null)
				return super.equals(obj);
			else
				return false;
		} else
			return false;
	}

	@Override
	public int hashCode() {

		if (getId() == null)
			return 0;
		return getId().hashCode();
	}


}

