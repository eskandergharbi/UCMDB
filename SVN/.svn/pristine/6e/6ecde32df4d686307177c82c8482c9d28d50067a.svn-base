package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathway;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspPathwayType;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;

@Entity
@Table(name = "UCMDB_OSP_PATHWAY_VW")
public class InvOspPathway extends InvNode{ // extends InvNode should be removed

	/**
	 * 
	 */
	private static final long serialVersionUID = -1492380935321712955L;
 	private String osppathwaytypeId;
	private String workOrder;
	private String site1Id;
	private String site2Id;
	private String opType;
	private LocalDateTime installDate;

	private String siteName1;
	private String siteName2;
	private Integer countOfInnerDucts;
	private String coordinates;

	
	@Id
	@Override
	@Column(name = "ID")
	public String getId() {
		return super.getId();
	}
	
	@Override
	@PropertyUI(displayName = "OSP Pathway", order = 0)
	public String getName() {
		return super.getName();
	}

	@PropertyUI(displayName = "From Site", order = 1)
	@Column(name = "SITE_OBJECTID1")
	public String getSite1Id() {
		return site1Id;
	}

	@PropertyUI(displayName = "To Site", order = 2)
	@Column(name = "SITE_OBJECTID2")
	public String getSite2Id() {
		return site2Id;
	}
	
	@PropertyUI(displayName = "Type", order = 3)
	@Column(name = "OP_TYPE")
	public String getOpType() {
		return opType;
	}
	
	@Column(name = "INSTALLDATE")
	public LocalDateTime getInstallDate() {
		return installDate;
	}
	
	@PropertyUI(displayName = "Work Order", order = 4)
	public String getWorkOrder() {
		return workOrder;
	}
	
	@Override
	@PropertyUI(displayName = "Operator", order = 5)
	@Column(name = "OPERATOR")
	public String getOperatorName() {
		return super.getOperatorName();
	}
	
	@PropertyUI(displayName = "Coordinate", order = 6)
	@Column(name = "COORDINATES")
	public String getCoordinates() {
		return coordinates;
	}

	public void setCoordinates(String coordinates) {
		this.coordinates = coordinates;
	}

	@Override
	@PropertyUI(displayName = "Status", order = 7)
	@Column(name = "NET_STATUS_NAME")
	public String getNetStatusName() {
		// TODO Auto-generated method stub
		return super.getNetStatusName();
	}	
	
	
	@Override
	public LocalDateTime getProvisionedDate() {
		return super.getProvisionedDate();
	}
	
	public void setInstallDate(LocalDateTime installDate) {
		this.installDate = installDate;
	}

	@Override
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return super.getVersionId();
	}

	public String getOsppathwaytypeId() {
		return osppathwaytypeId;
	}

	public void setOsppathwaytypeId(String osppathwaytypeId) {
		this.osppathwaytypeId = osppathwaytypeId;
	}


	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}

	public void setSite1Id(String site1Id) {
		this.site1Id = site1Id;
	}
	
	public void setSite2Id(String site2Id) {
		this.site2Id = site2Id;
	}

	public void setOpType(String opType) {
		this.opType = opType;
	}

	
	@Column(name = "SITE_NAME1")
	public String getSiteName1() {
		return siteName1;
	}

	public void setSiteName1(String siteName1) {
		this.siteName1 = siteName1;
	}

	@Column(name = "SITE_NAME2")
	public String getSiteName2() {
		return siteName2;
	}

	public void setSiteName2(String siteName2) {
		this.siteName2 = siteName2;
	}

	
	@Column(name = "COUNTOFINNERDUCTS")
	public Integer getCountOfInnerDucts() {
		return countOfInnerDucts;
	}
	
	public void setCountOfInnerDucts(Integer countOfInnerDucts) {
		this.countOfInnerDucts = countOfInnerDucts;
	}

	@Transient
	public OspPathwayType getOspPathwayType() {
		if(getOsppathwaytypeId()!=null) {

			OspPathwayType type = new OspPathwayType();
			type.setId(getOsppathwaytypeId());
			type.setName(getOpType());
			return type;
		}
		return null;
	}

	public void setOspPathwayType(OspPathwayType type) {
		if (type != null) {
			setOsppathwaytypeId(type.getId());
			setOpType(type.getName());
			
		}
	}
	
	@Transient
	public NetStatus getInvNetStatus() {
		if(getNetStatus()==null) return null;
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
	public InvSite getInvSite1() {
		InvSite invSite = new InvSite();
		invSite.setId(getSite1Id());
		invSite.setName(getSiteName1());
		return invSite;
	}

	public void setInvSite1(InvSite invSite) {
		if (invSite != null) {
			setSite1Id(invSite.getId());
			setSiteName1(invSite.getName());
		}
	}
	
	@Transient
	public InvSite getInvSite2() {
		InvSite invSite = new InvSite();
		invSite.setId(getSite2Id());
		invSite.setName(getSiteName2());
		return invSite;
	}

	public void setInvSite2(InvSite invSite) {
		if (invSite != null) {
			setSite2Id(invSite.getId());
			setSiteName2(invSite.getName());
		}
	}

	public InvOspPathway toInvOspPathway(OspPathway entity) {
		InvOspPathway invOspPathway = new InvOspPathway();
		invOspPathway.setId(entity.getId());
		invOspPathway.setName(entity.getName());
		invOspPathway.setSubNetStatus(entity.getSubNetStatus());
		invOspPathway.setNetStatus(entity.getNetStatus());
		invOspPathway.setNetStatusName(entity.getNetStatus());
		invOspPathway.setVersionId(entity.getVersionId());
		invOspPathway.setOpType(entity.getType());
		invOspPathway.setCoordinates(entity.getCoordinateSystem());
		invOspPathway.setSite1Id(entity.getSite1Id());
		invOspPathway.setWorkOrder(entity.getWorkOrder());
		invOspPathway.setOperatorId(entity.getOperator());
		return invOspPathway;
	}
}
