package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.OspParentType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Odf;

@Entity
@Table(name = "UCMDB_ODF_VW")
public class InvFiberDistributionFrame extends InvNode {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4234001682480325786L;
	private String code;
	private String code2;
	private Long maxPortCount;
	private String siteObjectId;
	private String workArea;
	private LocalDateTime workDate;
	private String workBy;
	private String exchangeCode;
	private String rxStrand;
	private String txStrand;
	private String parentId;
	private OspParentType parentType;
	private String zoneId;
	private String newOdf;
	private String parentName;

	@Id
	@Column(name = "odfid")
	@Override
	public String getId() {
		return super.getId();
	}

	@PropertyUI(displayName = "ID", order = 0)
	@Override
	public String getObjectId() {
		return super.getObjectId();
	}

	@PropertyUI(displayName = "Name", order = 1)
	@Override
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "Code", order = 2)
	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@PropertyUI(displayName = "Code2", order = 3)
	public String getCode2() {
		return code2;
	}

	public void setCode2(String code2) {
		this.code2 = code2;
	}

	@PropertyUI(displayName = "Category", order = 4)
	@Column(name = "category_type")
	@Override
	public String getTypeCategory() {
		return super.getTypeCategory();
	}

	@PropertyUI(displayName = "Max Ports Count", order = 6)
	@Column(name = "MAX_PORT_COUNT")
	public Long getMaxPortCount() {
		return maxPortCount;
	}

	public void setMaxPortCount(Long maxPortCount) {
		this.maxPortCount = maxPortCount;
	}

	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}

	@Override
	public void setSiteId(String siteId) {
		super.setSiteId(siteId);
	}
	@PropertyUI(displayName = "Site ID", order = 7)
	@Column(name = "SITE_OBJECTID", length = 100)
	public String getSiteObjectId() {
		return siteObjectId;
	}

	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}

	@PropertyUI(displayName = "Status", order = 8)
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
		return super.getNetStatusName();
	}

	@PropertyUI(displayName = "Parent Name", order = 9)
	@Column(name = "PARENTNAME")
	public String getParentName() {
		return parentName;
	}

	public void setParentName(String parentName) {
		this.parentName = parentName;
	}
	
	@Column(name = "PARENT_OBJECTID")
	@Override
	public String getParentNodeObjectId() {
 		return super.getParentNodeObjectId();
	}

	@PropertyUI(displayName = "Parent Type", order = 10)
	@Enumerated(EnumType.STRING)
	public OspParentType getParentType() {
		return parentType;
	}

	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}

	@PropertyUI(displayName = "Work Area", order = 11)
	@Column(name = "EXCH_WAREA")
	public String getWorkArea() {
		return workArea;
	}

	public void setWorkArea(String workArea) {
		this.workArea = workArea;
	}

	@Column(name = "WORK_DATE")
	public LocalDateTime getWorkDate() {
		return workDate;
	}

	public void setWorkDate(LocalDateTime workDate) {
		this.workDate = workDate;
	}

	@PropertyUI(displayName = "Work By", order = 12)
	@Column(name = "WORK_BY")
	public String getWorkBy() {
		return workBy;
	}

	public void setWorkBy(String workBy) {
		this.workBy = workBy;
	}

	@PropertyUI(displayName = "Exchange", order = 13)
	@Column(name = "EXC_CODE")
	public String getExchangeCode() {
		return exchangeCode;
	}

	public void setExchangeCode(String exchange) {
		this.exchangeCode = exchange;
	}

	@Override
	public LocalDateTime getInsertdate() {
		return super.getInsertdate();
	}

	@PropertyUI(displayName = "Inserted By", order = 14)
	@Override
	public String getInsertBy() {
		return super.getInsertBy();
	}

	@PropertyUI(displayName = "Changed By", order = 15)
	@Override
	public String getChangedby() {
		return super.getChangedby();
	}

	@Override
	public LocalDateTime getChangedate() {
		return super.getChangedate();
	}

	@Column(name = "RX_STRAND")
	public String getRxStrand() {
		return rxStrand;
	}

	public void setRxStrand(String rxStrand) {
		this.rxStrand = rxStrand;
	}

	@Column(name = "TX_STRAND")
	public String getTxStrand() {
		return txStrand;
	}

	public void setTxStrand(String txStrand) {
		this.txStrand = txStrand;
	}

	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}

	public void setParentType(OspParentType parentType) {
		this.parentType = parentType;
	}

	@Column(name = "ZONE_ID")
	public String getZoneId() {
		return zoneId;
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}

	@Column(name = "NEW_ODF")
	public String getNewOdf() {
		return newOdf;
	}

	public void setNewOdf(String newOdf) {
		this.newOdf = newOdf;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@PropertyUI(displayName = "Type", order = 5)
	@Column(name = "ODF_TYPE_NAME")
	@Override
	public String getTypeName() {
		return super.getTypeName();
	}

	@Override
	@Column(name = "ODFTYPEID")
	public String getTypeId() {
		return super.getTypeId();
	}

	@Override
	public void setTypeId(String typeId) {
		super.setTypeId(typeId);
	}

 	@Column(name = "SITE_LATITUDE")
	public Double getSiteLat() {
		return siteLat;
	}

 	@Column(name = "SITE_LONGITUDE")
	public Double getSiteLong() {
		return siteLong;
	}

	
	@Transient
	@Override
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.ODF;
	}

	@Override
	public void setNodeType(PossibleNodeType nodeType) {
		super.setNodeType(nodeType);
	}

	@Transient
	public Exchange getExchange() {
		Exchange exchange = new Exchange();
		exchange.setId(getExchangeCode());
		exchange.setName(getExchangeCode());
		return exchange;
	}

	public void setExchange(Exchange exchange) {
		setExchangeCode(exchange.getId());
	}

	@Transient
	public LightNode getParent() {
		LightNode LightNode = new LightNode();
		LightNode.setId(getParentId());
		LightNode.setName(getParentNodeObjectId());
		if (getParentType().equals(OspParentType.EXCHANGE))
			LightNode.setNodeType(PossibleNodeType.Site);
		else if (OspParentType.ODF.equals(getParentType()) || OspParentType.AP.equals(getParentType())) {
			LightNode.setNodeType(PossibleNodeType.ODF);
		} else {
			LightNode.setNodeType(PossibleNodeType.Optical_Splitter);
		}
		return LightNode;
	}

	public void setParent(LightNode LightNode) {
		setParentId(LightNode.getId());
		setParentName(LightNode.getName());
		if(PossibleNodeType.Site.equals(LightNode.getNodeType()))
		setParentType(OspParentType.EXCHANGE);
	}

	@Transient
	public FiberDistributionCategoryType getCategoryType() {
		return FiberDistributionCategoryType.valueOf(getTypeCategory());
	}

	public InvFiberDistributionFrame toInvFiberDistributionFrame(Odf entity) {
		InvFiberDistributionFrame invFiberDistributionFrame = new InvFiberDistributionFrame();
		invFiberDistributionFrame.setId(entity.getId());
		invFiberDistributionFrame.setName(entity.getName());
		invFiberDistributionFrame.setSubNetStatus(entity.getSubNetStatus());
		invFiberDistributionFrame.setNetStatus(entity.getNetStatus());
		invFiberDistributionFrame.setNetStatusName(entity.getNetStatus());
		invFiberDistributionFrame.setVersionId(entity.getVersionId());
		invFiberDistributionFrame.setTypeId(entity.getType());
		invFiberDistributionFrame.setExternalCode(entity.getExternalCode());
		invFiberDistributionFrame.setCode(entity.getCode());
		invFiberDistributionFrame.setCode2(entity.getCode2());
		invFiberDistributionFrame.setExchangeCode(entity.getExchangeCode());
		invFiberDistributionFrame.setSiteId(entity.getSite());
		invFiberDistributionFrame.setMaxPortCount(entity.getMaxPortCount().longValue());
		invFiberDistributionFrame.setNewOdf(entity.getNewOdf());
		invFiberDistributionFrame.setObjectId(entity.getObjectId());
		invFiberDistributionFrame.setOperatorId(entity.getOperator());
		invFiberDistributionFrame.setParentId(entity.getParentId());
		invFiberDistributionFrame.setParentType(entity.getParentType());
		invFiberDistributionFrame.setWorkArea(entity.getWorkArea());
		invFiberDistributionFrame.setWorkBy(entity.getWorkBy());
		invFiberDistributionFrame.setZoneId(entity.getZoneId());
		return invFiberDistributionFrame;
	}
}
