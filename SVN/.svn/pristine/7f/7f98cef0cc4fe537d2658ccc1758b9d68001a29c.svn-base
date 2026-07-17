package com.nettom.ace.ucmdb.domain.model.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.graphicalportmapping.EquipmentTypes;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

@Entity
@Table(name = "MISCTRAFFIC")
public class MiscTraffic extends Node<MiscTraffic> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private Boolean locked;
	private String boardType;
	private String model;

	// Constructors
	/** default constructor */
	public MiscTraffic() {
		setNeType(PossibleNodeType.SyncTraffic);
		 
	}

	public MiscTraffic(String id) {
		this();
		this.id = id;
	}

	/** minimal constructor */
//	public MiscTraffic(String versionId, String id) {
//		this(id);
//		setVersionId(versionId);
//	}

	// Property accessors
	@Id
	@Column(name = "TrafficSourceID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "SiteID")
	@XmlIDREF
	public String getSite() {
		return this.site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "Name", length = 100)
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "ISLOCKED")
	public Boolean isLocked() {
		return locked;
	}

	public void setLocked(Boolean locked) {
		this.locked = locked;
	}

	@Override
	@Column(name = "PROVISIONEDDATE")
	public LocalDateTime getProvisionedDate() {
		return provisionedDate;
	}

	@Transient
	public TrafficNode getTrafficNode() {
		return TrafficNode.MISC_TRAFFIC;
	}

	@Column(name = "boardtypeId")
	public String getBoardType() {
		return boardType;
	}

	public void setBoardType(String boardType) {
		this.boardType = boardType;
	}

	@Column(name = "Model")
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	@Transient
	@Override
	public PointElementType getFollowedElmentType() {
		return PointElementType.Misc_Traffic;
	}

	// ********************* Functions from Bean
	@Override
	public MiscTraffic copy() {
		MiscTraffic newInstance = new MiscTraffic(getId());
		newInstance.setName(getName());
		newInstance.setExternalCode(getExternalCode());
		newInstance.setObjectId(getObjectId());
		newInstance.setVersionId(getVersionId());
		newInstance.setSite(getSite());
		newInstance.setBoardType(getBoardType());
		newInstance.setModel(getModel());
 		newInstance.setRouteL1LinkIDsSeparatedwithColon(getRouteL1LinkIDsSeparatedwithColon());
		// copyConfigurationToNewNode(newInstance);

		return newInstance;
	}

	@Transient
	@XmlTransient
	public long getTypeID() {
		return 0;
	}

	@Override
	@Transient
	@XmlTransient
	public String getDefaultBoardType() {
		return getBoardType();
	}

	@Override
	public Boolean hasGenericModel() {
		return true;
	}

	@Override
	public Boolean hasBloackBoxModel() {
		String model = getModel();
		if (model != null && (model.equals(EquipmentTypes.NEP_Misc_10.toString())
				|| model.equals(EquipmentTypes.NEP_Misc_20.toString())
				|| model.equals(EquipmentTypes.NEP_Misc_40.toString())))
			return true;
		else
			return false;

	}

	@Override
	@Transient
	@XmlTransient
	public String getRouteL1LinkIDsSeparatedwithColon() {
		return null;
	}

	@Override
	public void setRouteL1LinkIDsSeparatedwithColon(String routeL1LinkIDsSeparatedwithColon) {
	}

	@Override
	@Transient
	public String getCatalogType() {
		return null;
	}

	@Override
	@Transient
	public MiscTraffic getNptView() {
		return this;
	}

}
