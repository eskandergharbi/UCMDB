package com.nettom.ace.ucmdb.domain.model;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.UserDemandsTrafficTypes;

public class LightNptObject extends BasicNptObject implements Comparable<LightNptObject> {
	
	private static final long serialVersionUID = 1L;
	
	private String siteId;
	private String parentId;
	private String parentId2;
	private String elementNodeId;
	private String elementNodeName;
	private UserDemandsTrafficTypes trafficType = UserDemandsTrafficTypes.BTS_TRAFFIC;
	
	private boolean isNew;
	public String toString() {
		return name;
	}
	
	public LightNptObject(String id) {
		super(id);
	}
	
	public LightNptObject(String id, String name, PossibleNodeType nodeType) {
		super(id, name, nodeType);
	}
	
	public LightNptObject(String id,String name,String objectId,PossibleNodeType nodeType) {
		super(id, name, objectId, nodeType);
	}
	
	public String getID_NPT() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getObjectId() {
		return objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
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
	
	public String getSiteId() {
		return siteId;
	}
	
	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	
	public String getParentId() {
		return parentId;
	}
	
	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public String getParentId2() {
		return parentId2;
	}

	public void setParentId2(String parentId2) {
		this.parentId2 = parentId2;
	}

	@Override
    public int compareTo(LightNptObject o) {
	    return toString().compareToIgnoreCase(o.toString());
    }
	
	@Override
	public boolean equals(Object obj) {
		
		if(obj == null)
			return false;
		
		else if(obj instanceof LightNptObject)
		{
			LightNptObject npsObject = (LightNptObject) obj;
			
			if(npsObject.getID_NPT() != null)
				return npsObject.getID_NPT().equals(id);
			else
				return false;
		}
		else
			return false;
	}
	public boolean isNew() {
	    return isNew;
    }
	public void setNew(boolean isNew) {
	    this.isNew = isNew;
    }

	public UserDemandsTrafficTypes getTrafficType() {
	    return trafficType;
    }

	public void setTrafficType(UserDemandsTrafficTypes trafficType) {
	    this.trafficType = trafficType;
    }

	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}
	
	
	
	public String getElementNodeName() {
		return elementNodeName;
	}

	public void setElementNodeName(String elementNodeName) {
		this.elementNodeName = elementNodeName;
	}

	@Override
	public int hashCode() {
		if(this.getID_NPT() != null)
			return this.getID_NPT().hashCode();
		return super.hashCode();
	}

	public String getDisplayName() {
		return "[name: " + getName() + "] [ID: " + getObjectId() + "]";
	}
}
