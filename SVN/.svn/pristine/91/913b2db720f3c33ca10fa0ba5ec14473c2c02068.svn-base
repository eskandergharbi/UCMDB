package com.nettom.ace.ucmdb.domain.model.network.gsm;



import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.network.Instance;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "PCUCARD")
public class PcuCard extends Instance implements NptObject<PcuCard>, IElementWithAdditionalInfo, IElementWithName{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private Float allocatedBandwith;
	private String nameWithinParent;
	private String sgsn;
	
	private Long nbSimGprsChannels100;
	private Long nbSimGprsChannels95;
	private Long nbSimGprsChannels98;
	private Long nbSimActiveGprsUsers100;
	private Long nbSimActiveGprsUsers95;
	private Long nbSimActiveGprsUsers98;
	private Long nbSimActivePdch100;
	private Long nbSimActivePdch95;
	private Long nbSimActivePdch98;
	private Float gprsDlTrput100;
	private Float gprsDlTrput95;
	private Float gprsDlTrput98;
	
	private String bsc;
	private String mfs;
	private String elementNodeId;
	
	// Constructors
	/** default constructor */
	public PcuCard() {
	}
	
	/** minimal constructor */
	public PcuCard(String id) {
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "PcuCardID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 100)
	public String getName() {
			return this.name;
	}
	
	public void setName1(String name) {
		this.name = name;
	}
	
	@Column(name = "ObjectID", length = 100)
	public String getObjectId() {
		return this.objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@Column(name = "PcuCardTypeID")
	@XmlIDREF
	public String getType() {
		return  this.instanceType;
	}
	
	public void setType(String pcucardType) {
		this.instanceType = pcucardType;
	}
	
	@Column(name = "AllocatedBandwith")
	public Float getAllocatedBandwith() {
		return allocatedBandwith;
	}
	
	public void setAllocatedBandwith(Float allocatedBandwith) {
		this.allocatedBandwith = allocatedBandwith;
	}
	
	@Column(name = "NameWithinParent")
	public String getNameWithinParent() {
		return nameWithinParent;
	}
	
	public void setNameWithinParent(String nameWithinParent) {
		this.nameWithinParent = nameWithinParent;
	}
	
	@Column(name = "SgsnID")
	@XmlIDREF
	public String getSgsn() {
		return sgsn;
	}
	
	public void setSgsn(String sgsn) {
		this.sgsn = sgsn;
	}
	
	@Column(name = "nbSimGprsChannels100")
	public Long getNbSimGprsChannels100() {
		return nbSimGprsChannels100;
	}
	
	public void setNbSimGprsChannels100(Long nbSimGprsChannels100) {
		this.nbSimGprsChannels100 = nbSimGprsChannels100;
	}
	
	@Column(name = "nbSimGprsChannels95")
	public Long getNbSimGprsChannels95() {
		return nbSimGprsChannels95;
	}
	
	public void setNbSimGprsChannels95(Long nbSimGprsChannels95) {
		this.nbSimGprsChannels95 = nbSimGprsChannels95;
	}
	
	@Column(name = "nbSimGprsChannels98")
	public Long getNbSimGprsChannels98() {
		return nbSimGprsChannels98;
	}
	
	public void setNbSimGprsChannels98(Long nbSimGprsChannels98) {
		this.nbSimGprsChannels98 = nbSimGprsChannels98;
	}
	
	@Column(name = "nbSimActiveGprsUsers100")
	public Long getNbSimActiveGprsUsers100() {
		return nbSimActiveGprsUsers100;
	}
	
	public void setNbSimActiveGprsUsers100(Long nbSimActiveGprsUsers100) {
		this.nbSimActiveGprsUsers100 = nbSimActiveGprsUsers100;
	}
	
	@Column(name = "nbSimActiveGprsUsers95")
	public Long getNbSimActiveGprsUsers95() {
		return nbSimActiveGprsUsers95;
	}
	
	public void setNbSimActiveGprsUsers95(Long nbSimActiveGprsUsers95) {
		this.nbSimActiveGprsUsers95 = nbSimActiveGprsUsers95;
	}
	
	@Column(name = "nbSimActiveGprsUsers98")
	public Long getNbSimActiveGprsUsers98() {
		return nbSimActiveGprsUsers98;
	}
	
	public void setNbSimActiveGprsUsers98(Long nbSimActiveGprsUsers98) {
		this.nbSimActiveGprsUsers98 = nbSimActiveGprsUsers98;
	}
	
	@Column(name = "nbSimActivePdch100")
	public Long getNbSimActivePdch100() {
		return nbSimActivePdch100;
	}
	
	public void setNbSimActivePdch100(Long nbSimActivePdch100) {
		this.nbSimActivePdch100 = nbSimActivePdch100;
	}
	
	@Column(name = "nbSimActivePdch95")
	public Long getNbSimActivePdch95() {
		return nbSimActivePdch95;
	}
	
	public void setNbSimActivePdch95(Long nbSimActivePdch95) {
		this.nbSimActivePdch95 = nbSimActivePdch95;
	}
	
	@Column(name = "nbSimActivePdch98")
	public Long getNbSimActivePdch98() {
		return nbSimActivePdch98;
	}
	
	public void setNbSimActivePdch98(Long nbSimActivePdch98) {
		this.nbSimActivePdch98 = nbSimActivePdch98;
	}
	
	@Column(name = "gprsDlTrput100")
	public Float getGprsDlTrput100() {
		return gprsDlTrput100;
	}
	
	public void setGprsDlTrput100(Float gprsDlTrput100) {
		this.gprsDlTrput100 = gprsDlTrput100;
	}
	
	@Column(name = "gprsDlTrput95")
	public Float getGprsDlTrput95() {
		return gprsDlTrput95;
	}
	
	public void setGprsDlTrput95(Float gprsDlTrput95) {
		this.gprsDlTrput95 = gprsDlTrput95;
	}
	
	@Column(name = "gprsDlTrput98")
	public Float getGprsDlTrput98() {
		return gprsDlTrput98;
	}
	
	public void setGprsDlTrput98(Float gprsDlTrput98) {
		this.gprsDlTrput98 = gprsDlTrput98;
	}
	
	@Column(name = "BscID")
	@XmlIDREF
	public String getBsc() {
		return bsc;
	}
	
	public void setBsc(String bsc) {
		this.bsc = bsc;
	}
	
	@Column(name = "MfsID")
	@XmlIDREF
	public String getMfs() {
		return mfs;
	}
	
	public void setMfs(String mfs) {
		this.mfs = mfs;
	}
	
	public boolean compare(PcuCard pcu) {
		if(pcu == null)
		{
			return false;
		}
		if(id.equals(pcu.getId()))
		{
			return true;
		}
		else if(pcu.getObjectId() != null && objectId != null && objectId.equals(pcu.getObjectId()))
		{
			return true;
		}
		else if(pcu.getName() != null && name != null && name.equals(pcu.getName()))
		{
			return true;
		}
		return false;
	}
	
	@Transient
	@Override
	public PointElementType getFollowedElmentType()
	{
		return PointElementType.PcuCard;
	}
	
	@Column(name = "ElementNodeId", length = 100)
	public String getElementNodeId() {
		return elementNodeId;
	}

	public void setElementNodeId(String elementNodeId) {
		this.elementNodeId = elementNodeId;
	}
	
	//************** Function from Bean
		
	
	@Transient
	@XmlTransient
	public String getPcuTypeBean() {
		return getType();
	}
	
	public void setPcuTypeBean(String pcuTypeBean) {
		setType(pcuTypeBean);
	}
	
	public String toString() {
		return getName();
	}
	
	@Override
	public int compareTo(Object o) {		
		return toString().compareTo(o.toString());
	}
	

	@Transient
	@XmlTransient
	public String getBscBean() {
		return getBsc();
	}
	
	public void setBscBean(String bscBean) {
		setBsc(bscBean);
	}
	
	@Transient
	@XmlTransient
	public String getMfsBean() {
		return getMfs();
	}
	
	public void setMfsBean(String mfsBean) {
		setMfs(mfsBean);
	}
	
	@Override
	@Transient
	public String getID_NPT() {		
		return getId();
	}

	@Override
	@Transient
    public PcuCard getNptView() {
	    return this;
    }
	
	
	@Transient
	@XmlTransient
	public float getAllocatedBandWith() {
		try{
		return getAllocatedBandwith();
		}
		catch(Exception e){
			return 0f;
		}
	}
	
	public void setAllocatedBandWith(float allocatedBandWith) {
		setAllocatedBandwith(allocatedBandWith);
	}

	
	public void setInsertdate(LocalDateTime insertdate) {
		super.setInsertdate(insertdate);
	}
	
	
	
	public void setChangedate(LocalDateTime changedate) {
		super.setChangedate(changedate);
	}
	
	
	
	public void setNetStatus(String netStatus) {
		super.setNetStatus(netStatus);
	}
		
	
	@Override
	@Transient
	public String getElementName(){
		return getName();
	}
	
	@Override
	@Transient
	public String getElementId(){
		return getID_NPT();
	}
	
	@Override
	@Transient
	public String getNptName() {
		return getName();
	}	

}
