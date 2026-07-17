package com.nettom.ace.ucmdb.domain.dto;

public class LightNodeInterface {

	private String id;
	private String nodeId;
	private String versionId;
	private String interfaceName;
	private String portCaption;

	public LightNodeInterface() {
	}

	public LightNodeInterface(String id, String nodeId, String versionId, String interfaceName,String portCaption) {
		super();
		this.id = id;
		this.nodeId = nodeId;
		this.versionId = versionId;
		this.interfaceName = interfaceName;
		this.portCaption = portCaption;
	}
	public LightNodeInterface(String id, String nodeId, String versionId, String interfaceName) {
		super();

        this.id = id;
        this.nodeId = nodeId;
        this.versionId = versionId;
        this.interfaceName = interfaceName;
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
	public String getInterfaceName() {
		return interfaceName;
	}
	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}
	

	public String getPortCaption() {
		return portCaption;
	}

	public void setPortCaption(String portCaption) {
		this.portCaption = portCaption;
	}

	@Override
	public boolean equals(Object obj) {

		if (obj == null)
			return false;

		else if (obj == this)
			return true;

		else if (obj instanceof LightNodeInterface) {
			LightNodeInterface npsObject = (LightNodeInterface) obj;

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
