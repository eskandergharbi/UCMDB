package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.dimension.DimNode;

public abstract class PowerInstance extends Followed
		implements DimNode, EntryWithObjectId, TelecomNodeBean<PowerInstance> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	// Constructors
	/** default constructor */
	public PowerInstance() {
	}

	/** minimal constructor */
	public PowerInstance(String id) {
		this.id = id;
	}

	protected String warranty;
	protected String elemetAdditionalInfo;
	protected String site;

	protected String objectId;
	protected String instanceType;
	protected String name;
	protected String tag;
	protected String SerialNumber;
	protected LocalDateTime lastCheckUpdate;
	protected String lastComment;
	protected String versionId;

	public String getWarranty() {
		return warranty;
	}

	public void setWarranty(String warranty) {
		this.warranty = warranty;
	}

	public String getElemetAdditionalInfo() {
		return elemetAdditionalInfo;
	}

	public void setElemetAdditionalInfo(String elemetAdditionalInfo) {
		this.elemetAdditionalInfo = elemetAdditionalInfo;
	}

	public String getSite() {
		return site;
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

	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}

	public String getSerialNumber() {
		return SerialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		SerialNumber = serialNumber;
	}

	public LocalDateTime getLastCheckUpdate() {
		return lastCheckUpdate;
	}

	public void setLastCheckUpdate(LocalDateTime lastCheckUpdate) {
		this.lastCheckUpdate = lastCheckUpdate;
	}

	public String getLastComment() {
		return lastComment;
	}

	public void setLastComment(String lastComment) {
		this.lastComment = lastComment;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Override
	public TrafficNode getTrafficNode() {
		// TODO Auto-generated method stub
		return null;
	}

	// =============== Functions from Bean

	@Override
	public String toString() {
		return getName();
	}

	public Object cloneTelNode() {
		return super.clone();
	}

	 

	/**
	 * exist only to manage the @XmlTransient and to not return null for old
	 * processing issue
	 */
	@Override
	@XmlTransient
	@Transient
	public Boolean isRoutingTableEnabled() {
		Boolean flag = getRoutingTableAbility();		
		return flag == null ? false : flag;
	}
	
	/** exist only to manage the @XmlTransient and to not return null for old processing issue*/
	@XmlTransient
	@Transient
	public Boolean getRoutingTableAbility() {
		return null;
	}

 
	/**
	 * exist only to manage the @XmlTransient and to not return null for old
	 * processing issue
	 */
	@XmlTransient
	@Transient
	public Boolean getIsAutoCreated() {
		return null;
	}

	@XmlTransient
	@Transient
	public Boolean isPseudoWNode() {
		Boolean flag = isPwNode();
		return flag == null ? false : flag;
	}

	/**
	 * exist only to manage the @XmlTransient and to not return null for old
	 * processing issue
	 */
	@XmlTransient
	@Transient
	public Boolean isPwNode() {
		return null;
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Transient
	public String getNptName() {
		return getName();
	}
	@Override
	public void setNeType(PossibleNodeType nodeType) {
		 
	}
	@Override
    public int compareTo(Object o) {
		if(o != null)
			return toString().compareTo(o.toString());
		return -1;
    }
	@Override
	@Transient
	@XmlTransient
	public PowerInstance getNptView() {
		return this;
	}
}
