package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell.DuplexMode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;

@Entity
@Table(name = "UCMDB_FOURGCELL_VW")
//@PrimaryKeyJoinColumn(name = "CELLID", referencedColumnName = "CELLID")
public class InvLteCell extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

//	public enum DuplexMode {
//		TDD, FDD;
//	}

	private Long downlinkEarfcn;
//	private Long uplinkEarfcn;
	private String mimoConfiguration;
	private DuplexMode cellDuplexingMode;
//	private int pcid;
	private String eNodeBId;
	private String tacId;
	private String tacName;
	private String name;
	private String objectId;
	private CellTechnology cellTechnology;
	private String versionId;
	private String elementNodeId;
	private InvENodeB eNodeB;

	// Constructors

	/** default constructor */
	public InvLteCell() {
	}

	/** minimal constructor */
	@Id
	@Column(name = "CELLID")
	@Override
	public String getId() {
		return super.getId();
	}

	@Override
	public void setId(String id) {
		super.setId(id);
	}

	@Column(name = "EnodebID")
	@XmlIDREF
	public String getEnodeb() {
		return eNodeBId;
	}

	public void setEnodeb(String eNodeBId) {
		this.eNodeBId = eNodeBId;
	}

	// @Column(name = "DOWNLINKBANDWIDTH")
	// public float getDownlinkBandwidth() {
	// return downlinkBandwidth;
	// }
	//
	// public void setDownlinkBandwidth(float downlinkBandwidth) {
	// this.downlinkBandwidth = downlinkBandwidth;
	// }
	//
	// @Column(name = "UPLINKBANDWIDTH")
	// public float getUplinkBandwidth() {
	// return uplinkBandwidth;
	// }
	//
	// public void setUplinkBandwidth(float uplinkBandwidth) {
	// this.uplinkBandwidth = uplinkBandwidth;
	// }
	//
	@Column(name = "DOWNLINKEARFCN")
	public Long getDownlinkEarfcn() {
		return downlinkEarfcn;
	}

	public void setDownlinkEarfcn(Long downlinkEarfcn) {
		this.downlinkEarfcn = downlinkEarfcn;
	}

//	@Column(name = "UPLINKEARFCN")
//	public Long getUplinkEarfcn() {
//		return uplinkEarfcn;
//	}
//
//	public void setUplinkEarfcn(Long uplinkEarfcn) {
//		this.uplinkEarfcn = uplinkEarfcn;
//	}

	@Column(name = "MIMOCONFIGURATION")
	public String getMimoConfiguration() {
		return mimoConfiguration;
	}

	public void setMimoConfiguration(String mimoConfiguration) {
		this.mimoConfiguration = mimoConfiguration;
	}

	@Column(name = "CELLDUPLEXINGMODE", nullable = false)
	@Enumerated(EnumType.STRING)
	public DuplexMode getCellDuplexingMode() {
		return cellDuplexingMode;
	}

	public void setCellDuplexingMode(DuplexMode cellDuplexingMode) {
		this.cellDuplexingMode = cellDuplexingMode;
	}

//	@Column(name = "PCID")
//	public int getPcid() {
//		return pcid;
//	}
//
//	public void setPcid(int pcid) {
//		this.pcid = pcid;
//	}

	@Column(name = "TacID")
	@XmlIDREF
	public String getTrackingArea() {
		return tacId;
	}

	public void setTrackingArea(String tacId) {
		this.tacId = tacId;
	}

	@Transient
	public PointElementType getFollowedElmentType() {
		return PointElementType.LteCellBean;
	}

	// ******************* Functions from Bean

	@Transient
	@XmlTransient
	public String getEnodebBean() {
		return getEnodeb();
	}

	public void setEnodebBean(String node) {
		setEnodeb(node);
	}

	@Transient
	public String getID_NPT() {
		return getId();
	}

	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}

	@Override
	public void setInsertBy(String insertBy) {
		super.setInsertBy(insertBy);
	}

	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}

	@Override
	public void setChangedby(String changedby) {
		super.setChangedby(changedby);
	}

	@Column(name = "CELLNAME", length = 100)
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "ObjectID")
	public String getObjectId() {
		return objectId;
	}

	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}

	@Column(name = "CELLTECHNOLOGY")
	public CellTechnology getCellTechnology() {
		return cellTechnology;
	}

	public void setCellTechnology(CellTechnology cellTechnology) {
		this.cellTechnology = cellTechnology;
	}

	@Transient
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}

	@Transient
	public InvENodeB getParent() {
		return eNodeB;
	}

	public void setParent(InvENodeB eNodeB) {
		this.eNodeB = eNodeB;
	}

	@Transient
	public InvTrackingArea getTrackingAreaValue() {
		if (getTrackingArea() == null)
			return null;
		InvTrackingArea invTrackingArea = new InvTrackingArea();
		invTrackingArea.setId(getTrackingArea());
		invTrackingArea.setName(getTacName());
		return invTrackingArea;
	}

	public void setTrackingAreaValue(InvTrackingArea invTrackingArea) {
		if(invTrackingArea != null) {
			setTrackingArea(invTrackingArea.getId());
			setTacName(invTrackingArea.getName());
		}
	}

	@Column(name = "TACNAME")
	public String getTacName() {
		return tacName;
	}

	public void setTacName(String tacName) {
		this.tacName = tacName;
	}
}
