package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
//@MappedSuperclass
public class InvNode extends Followed {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	protected String objectId;
	protected String name;

	protected String siteId;
	protected String siteName;
	protected String siteObjectId;
	protected Double siteLat;
	protected Double siteLong;

	protected String operatorId;
	protected String operatorName;
	protected String netStatusName;
	protected String versionId;

	protected String parentNodeId;
	protected String parentNodeObjectId;

	protected String typeId;
	protected String typeName;
	protected String typeModel;
	protected String manufacturerName;
	private String equipementModelFamily;
	private String typeCategory;
	private LocalDateTime provisionnedDate;
	protected PossibleNodeType nodeType;

    private Set<InvNode> serverNodes=new HashSet<InvNode>();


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

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	public void setSiteLat(Double siteLat) {
		this.siteLat = siteLat;
	}


	public void setSiteLong(Double siteLong) {
		this.siteLong = siteLong;
	}

	public String getTypeId() {
		return typeId;
	}

	public void setTypeId(String typeId) {
		this.typeId = typeId;
	}

	@Transient
	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public String getOperatorId() {
		return operatorId;
	}

	public void setOperatorId(String operatorId) {
		this.operatorId = operatorId;
	}

	public String getOperatorName() {
		return operatorName;
	}

	public void setOperatorName(String operatorName) {
		this.operatorName = operatorName;
	}

	public String getNetStatusName() {
		return netStatusName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

	public String getTypeModel() {
		return typeModel;
	}

	public void setTypeModel(String typeModel) {
		this.typeModel = typeModel;
	}

	public String getEquipementModelFamily() {
		return equipementModelFamily;
	}

	public void setEquipementModelFamily(String equipementModelFamily) {
		this.equipementModelFamily = equipementModelFamily;
	}

	@Transient
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	public String getSiteObjectId() {
		return siteObjectId;
	}
	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	public Double getSiteLat() {
		return this.siteLat;
	}

	public Double getSiteLong() {
		return this.siteLong;
	}
	@Override
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@Override
	public String getChangedby() {
		return super.getChangedby();
	}

	public void setType(NodeType type) {
		if(type!=null) {
			this.typeId = type.getId();
			this.typeName = type.getName();
		}
	}

	@Transient
	public NodeType getType() {
		if(getTypeId()!=null) {
		NodeType type = new NodeType();
		type.setId(getTypeId());
		type.setName(getTypeName());
		return type;
		}
		return null;
	}


	public void setParentNodeObjectId(String objId) {
		this.parentNodeObjectId = objId;
	}

	public void setParentNodeId(String id) {
		this.parentNodeId = id;

	}

	@Transient
	public InvNode getParentNode() {
		InvNode parentNode = new InvNode(getParentNodeId());
		parentNode.setObjectId(getParentNodeObjectId());
		return parentNode;
	}

	public void setParentNode(InvNode invNode) {
		if(invNode!=null) {
			setParentNodeId(invNode.getId());
			setParentNodeObjectId(invNode.getObjectId());
		}

	}

	public String getParentNodeObjectId() {
		return this.parentNodeObjectId;
	}

	public String getParentNodeId() {
		return this.parentNodeId;
	}

	@Transient
	public Operator getOperator() {
		Operator operator = new Operator();
		operator.setName(getOperatorName());
		operator.setId(getOperatorId());
		return operator;
	}

	@Transient
	public void setOperator(Operator operator) {
		if (operator != null) {
			setOperatorId(operator.getId());
			setOperatorName(operator.getName());
		}
	}

	@Transient
	public NetStatus getInvNetStatus() {
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getNetStatusName());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
		}
	}

	@Transient
	public SubNetStatus getInvSubNetStatus() {
		SubNetStatus netStatus = new SubNetStatus();
		netStatus.setId(getSubNetStatus());
		return netStatus;
	}

	public void setInvSubNetStatus(SubNetStatus netStatus) {
		if (netStatus != null) {
			setSubNetStatus(netStatus.getId());
		}
	}

	public String getVersionId() {
		return versionId;
	}
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	@Transient
	public InvSite getInvSite() {
		InvSite invSite = new InvSite();
		invSite.setId(getSiteId());
		invSite.setObjectId(getSiteObjectId());
		invSite.setName(getSiteName());
		return invSite;
	}

	public void setInvSite(InvSite invSite) {
		if (invSite != null) {
			setSiteId(invSite.getId());
			setSiteObjectId(invSite.getObjectId());
			setSiteName(invSite.getName());
			setSiteLong(invSite.getLongitude());
			setSiteLat(invSite.getLatitude());
		}
	}

	@Transient
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	public InvNode(String id,
			String objectId, String name, PossibleNodeType nodeType) {
		super(id);
		this.objectId = objectId;
		this.name = name;
		this.nodeType = nodeType;
	}
	public InvNode(String id) {
		super(id);

	}
	public InvNode() {
		super();
	}
	@Transient
	public Set<InvNode> getServerNodes() {
		return serverNodes;
	}
	public void setServerNodes(Set<InvNode> serverNodes) {
		this.serverNodes = serverNodes;
	}
}
