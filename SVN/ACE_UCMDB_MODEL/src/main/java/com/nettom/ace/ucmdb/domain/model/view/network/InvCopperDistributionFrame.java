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
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.network.Exchange;
import com.nettom.ace.ucmdb.domain.model.network.Mdf;

@Entity
@Table(name = "COPPER_DISTRIBUTION_FRAME_VW")
public class InvCopperDistributionFrame extends InvNode{

	private static final long serialVersionUID = 2769235235027300484L;
	
 	private OspParentType parentType;
	private String exchWarea;
	private LocalDateTime workDate;
	private String workBy;
	private String code;
	private String zoneId;
	private Long maxPortCount;
	private Long bswCount;
	private String code2;
 	private String exchangeCode;
	private String parentName;
	public InvCopperDistributionFrame(String id, String name, String siteObjectId, String parentId, OspParentType parentType, String versionId,String mdftype, String changedBy, String workArea, LocalDateTime work, String workBy,String code,String exchange, String status, String code2){
		 this.id = id;
		    this.name = name;
		    this.siteObjectId = siteObjectId;
		    this.parentNodeId = parentId;
		    this.parentType = parentType;
		    this.versionId = versionId;
		    this.typeId = mdftype;
		    this.changedby = changedBy;
		    this.exchWarea = workArea;
		    this.workDate = work;
		    this.workBy = workBy;
		    this.code = code;
		    this.exchangeCode = exchange;
		    this.netStatus = status;
		    this.code2 = code2;
	}

	public InvCopperDistributionFrame() {
		// TODO Auto-generated constructor stub
	}

	@Id
	@Column(name = "MDFID")
	@Override
	public String getId() {
 		return super.getId();
	}
	
	@PropertyUI(displayName = "Id", order = 0)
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
	
	@PropertyUI(displayName = "Code2", order = 3)
	public String getCode2() {
		return code2;
	}
	
	
	@PropertyUI(displayName = "Category", order = 4)
	@Column(name = "MDF_TYPE_CATEGORY")
	@Override
	public String getTypeCategory() {
 		return super.getTypeCategory();
	}
	

	
	@PropertyUI(displayName = "Max Ports Count", order = 6)
	@Column(name = "MAX_PORT_COUNT")
	public Long getMaxPortCount() {
		return maxPortCount;
	}
	
	@PropertyUI(displayName = "Site ID", order = 7)
	@Column(name = "SITE_OBJECTID")
	public String getSiteObjectId() {
		return siteObjectId;
	}
	

	@PropertyUI(displayName = "Status", order = 8)
	@Column(name = "NET_STATUS_NAME")
	@Override
	public String getNetStatusName() {
 		return super.getNetStatusName();
	}
	
	@Column(name = "PARENTID")
	@Override
	public String getParentNodeId() {
 		return super.getParentNodeId();
	}
	
	@PropertyUI(displayName = "Parent Name", order = 9)
	public String getParentName() {
		return parentName;
	}

	public void setParentName(String parentName) {
		this.parentName = parentName;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "ParentType")
	@PropertyUI(displayName = "Parent Type", order = 10)
	public OspParentType getParentType() {
		return parentType;
	}
	
	@Override
	public LocalDateTime getProvisionedDate() {
 		return super.getProvisionedDate();
	}
	
	@PropertyUI(displayName = "Work Area", order = 11)
	@Column(name = "EXCH_WAREA")
	public String getExchWarea() {
		return exchWarea;
	}

	
	@Column(name = "WORK_DATE")
	public LocalDateTime getWorkDate() {
		return workDate;
	}

	@PropertyUI(displayName = "Work By", order = 12)
	@Column(name = "WORK_BY")
	public String getWorkBy() {
		return workBy;
	}
	
	
	@PropertyUI(displayName = "Exchange", order = 13)
	@Column(name = "EXC_CODE")
	public String getExchangeCode() {
		return exchangeCode;
	}
	
	public void setExchangeCode(String exchangeCode) {
		this.exchangeCode = exchangeCode;
	}

	@PropertyUI(displayName = "BSW Count", order = 14)
	@Column(name = "BSW_COUNT")
	public Long getBswCount() {
		return bswCount;
	}
	
	
	@Override
	public LocalDateTime getInsertdate() {
 		return super.getInsertdate();
	}
	
	@PropertyUI(displayName = "Inserted By", order = 15)
	@Override
	public String getInsertBy() {
 		return super.getInsertBy();
	}
	
	
	@Override
	public LocalDateTime getChangedate() {
 		return super.getChangedate();
	}
	
	@PropertyUI(displayName = "Changed By", order = 16)
	@Override
	public String getChangedby() {
 		return super.getChangedby();
	}
	public void setExchange(String exchange) {
		this.exchangeCode = exchange;
	}

	
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	
	public void setParentType(OspParentType parentType) {
		this.parentType = parentType;
	}

	public void setExchWarea(String exchWarea) {
		this.exchWarea = exchWarea;
	}

	
	public void setWorkDate(LocalDateTime workDate) {
		this.workDate = workDate;
	}

	

	public void setWorkBy(String workBy) {
		this.workBy = workBy;
	}

	public void setCode(String code) {
		this.code = code;
	}

	@Column(name = "ZONE_ID")
	public String getZoneId() {
		return zoneId;
	}

	public void setZoneId(String zoneId) {
		this.zoneId = zoneId;
	}


	public void setMaxPortCount(Long maxPortCount) {
		this.maxPortCount = maxPortCount;
	}

	public void setBswCount(Long bswCount) {
		this.bswCount = bswCount;
	}


	public void setCode2(String code2) {
		this.code2 = code2;
	}

	public void setSiteObjectId(String siteObjectId) {
		this.siteObjectId = siteObjectId;
	}


	@Override
	@Column(name = "SITEID", length = 100)
	public String getSiteId() {
		return super.getSiteId();
	}
	
	@Column(name = "SITE_NAME")
	public String getSiteName() {
		return siteName;
	}
 
	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	@Override
	@Column(name = "MDFTYPEID")
	public String getTypeId() {
		return super.getTypeId();
	}
	
	@Override
	@PropertyUI(displayName = "Type", order = 5)
	@Column(name = "MDF_TYPE_NAME")
	public String getTypeName() {
		return super.getTypeName();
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
	public Exchange getExchange() {
		Exchange exchange = new Exchange();
		exchange.setId(getExchangeCode());
		exchange.setName(getExchangeCode());
		return exchange;
	}

	public void setExchange(Exchange exchange) {
		if(exchange!=null)
		setExchangeCode(exchange.getId());
	}

	@Transient
	public LightNode getParent() {
		LightNode LightNode = new LightNode();
		LightNode.setId(getParentNodeId());
		LightNode.setName(getParentNodeObjectId());
		if (OspParentType.MDU.equals(getParentType()))
			LightNode.setNodeType(PossibleNodeType.MDU);
		else if (OspParentType.ODF.equals(getParentType()) || OspParentType.AP.equals(getParentType())) {
			LightNode.setNodeType(PossibleNodeType.ODF);
		} else {
			LightNode.setNodeType(PossibleNodeType.Optical_Splitter);
		}
		return LightNode;
	}

	public void setParent(LightNode LightNode) {
		setParentNodeId(LightNode.getId());
		setParentName(LightNode.getName());
		if(PossibleNodeType.Site.equals(LightNode.getNodeType()))
		setParentType(OspParentType.EXCHANGE);
	}

	@Transient
	public CopperDistributionCategoryType getCategoryType() {
		if(getTypeCategory()!=null)
		return CopperDistributionCategoryType.valueOf(getTypeCategory());
		else
			return null ;
	}
	
	@Transient
	@Override
	public PossibleNodeType getNodeType() {
		return PossibleNodeType.MDF;
	}
	
	public InvCopperDistributionFrame toInvCopperDistributionFrame(Mdf entity) {
		InvCopperDistributionFrame invCopperDistributionFrame = new InvCopperDistributionFrame();
		invCopperDistributionFrame.setId(entity.getId());
		invCopperDistributionFrame.setName(entity.getName());
		invCopperDistributionFrame.setSubNetStatus(entity.getSubNetStatus());
		invCopperDistributionFrame.setNetStatus(entity.getNetStatus());
		invCopperDistributionFrame.setNetStatusName(entity.getNetStatus());
		invCopperDistributionFrame.setVersionId(entity.getVersionId());
		invCopperDistributionFrame.setTypeId(entity.getType());
		invCopperDistributionFrame.setExternalCode(entity.getExternalCode());
		invCopperDistributionFrame.setCode(entity.getCode());
		invCopperDistributionFrame.setCode2(entity.getCode2());
		invCopperDistributionFrame.setExchangeCode(entity.getExchangeCode());
		invCopperDistributionFrame.setSiteId(entity.getSite());
		invCopperDistributionFrame.setMaxPortCount(entity.getMaxPortCount().longValue());
		invCopperDistributionFrame.setObjectId(entity.getObjectId());
		invCopperDistributionFrame.setOperatorId(entity.getOperator());
		invCopperDistributionFrame.setParentNodeId(entity.getParentId());
		invCopperDistributionFrame.setParentType(entity.getParentType());
//		invCopperDistributionFrame.setWorkArea(entity.getWorkArea());
		invCopperDistributionFrame.setWorkBy(entity.getWorkBy());
		invCopperDistributionFrame.setZoneId(entity.getZoneId());
		return invCopperDistributionFrame;
	}
}
