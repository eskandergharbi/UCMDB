package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.catalog.transmission.SpliceModuleType;
import com.nettom.ace.ucmdb.domain.model.network.SpliceModule;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

@Entity
@Table(name = "SPLICE_MODULES_VW")
public class InvSpliceModules extends InvNode {

	private static final long serialVersionUID = -2903883829257340325L;

	private String spliceModuleTypeId;
	private Long shelfIndex;
	private Long nbOfSpliceEnclosures;
	private String smoduleType;

	@Id
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
	
	@Override
	@PropertyUI(displayName = "Splice Module", order = 0)
	public String getName() {
		// TODO Auto-generated method stub
		return super.getName();
	}

	@PropertyUI(displayName = "Site", order = 1)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}

	@PropertyUI(displayName = "Type", order = 2)
	@Column(name = "SMODULE_TYPE")
	public String getSmoduleType() {
		return smoduleType;
	}

	@PropertyUI(displayName = "Status", order = 3)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		return netStatusName;
	}

	@Override
	@PropertyUI(displayName = "Provisioned Date", order = 4)
	public LocalDateTime getProvisionedDate() {
		// TODO Auto-generated method stub
		return super.getProvisionedDate();
	}

	@Override
	@Column(name = "NET_STATUS")
	public String getNetStatus() {
		// TODO Auto-generated method stub
		return super.getNetStatus();
	}

	@Override
	public String getSubNetStatus() {
		// TODO Auto-generated method stub
		return super.getSubNetStatus();
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getSpliceModuleTypeId() {
		return spliceModuleTypeId;
	}

	public void setSpliceModuleTypeId(String spliceModuleTypeId) {
		this.spliceModuleTypeId = spliceModuleTypeId;
	}

	@Column(name = "SHELF_INDEX")
	public Long getShelfIndex() {
		return shelfIndex;
	}

	public void setShelfIndex(Long shelfIndex) {
		this.shelfIndex = shelfIndex;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	public Long getNbOfSpliceEnclosures() {
		return nbOfSpliceEnclosures;
	}

	public void setNbOfSpliceEnclosures(Long nbOfSpliceEnclosures) {
		this.nbOfSpliceEnclosures = nbOfSpliceEnclosures;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	public void setSmoduleType(String smoduleType) {
		this.smoduleType = smoduleType;
	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}
	
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}
	
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	@Transient
	public InvSite getInvSite() {
		if (getSiteName() == null)
			return null;
		InvSite site = new InvSite();
		site.setId(getSiteId());
		site.setObjectId(getSiteObjectId());
		site.setName(getSiteName());
		return site;
	}

	public void setInvSite(InvSite site) {
		setSiteId(site.getId());
		setSiteName(site.getName());
		setSiteObjectId(site.getObjectId());
	}
	
	@Transient
	public SpliceModuleType getSpliceModuleTypeValue() {
		if (getSpliceModuleTypeId() == null)
			return null;
		SpliceModuleType spliceModuleType = new SpliceModuleType();
		spliceModuleType.setId(getSpliceModuleTypeId());
		spliceModuleType.setName(getSmoduleType());
		return spliceModuleType;
	}

	public void setSpliceModuleTypeValue(SpliceModuleType spliceModuleType) {
		setSpliceModuleTypeId(spliceModuleType.getId());
		setSmoduleType(spliceModuleType.getName());
	}

	public SpliceModule toSpliceModule() {
		SpliceModule spliceModule = new SpliceModule();
		spliceModule.setId(getId());
		spliceModule.setVersionId(getVersionId());
		spliceModule.setChangedate(getChangedate());
		spliceModule.setChangedby(getChangedby());
		spliceModule.setExternalCode(getExternalCode());
		spliceModule.setInsertBy(getInsertBy());
		spliceModule.setInsertdate(getInsertdate());
		spliceModule.setName(getName());
		spliceModule.setNetStatus(getNetStatus());
		spliceModule.setObjectId(getObjectId());
		spliceModule.setOperator(getOperator());
		spliceModule.setProvisionedDate(getProvisionedDate());
		spliceModule.setSubNetStatus(getSubNetStatus());
		spliceModule.setType(getTypeId());
		spliceModule.setSite(getSiteId());
		return spliceModule;
	}
}
