package com.nettom.ace.ucmdb.domain.model.hibernate;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.EntryWithObjectId;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;

@Entity
@Table(name = "ANTENNA_SIDE_ARM")
public class AntennaSideArm extends NepObject implements NptObject<AntennaSideArm>, IElementWithAdditionalInfo, java.io.Serializable,EntryWithObjectId
{
	private static final long serialVersionUID = 1L;
	
	private String name;
 	private String objectId;
 	private String rfid;
 	private String serialNumber;
 	private String length;
 	private String antennaSideArmType;
 	private String site;
 	private String parentAntenna;
 	private LocalDateTime insertDate;
	private LocalDateTime changeDate;
	private String insertedBy;
	private String changedBy;
	private String versionId;
	
 	public AntennaSideArm() {
		super();
	}
 	
	@Id
	@Column(name = "ID", unique = true, nullable = false, length = 32)
	public String getId() 
	{
		return this.id;
	}
	public void setId(String devidx) 
	{
		this.id = devidx;
	}
 	
	@Column(name = "NAME", length = 100, nullable = false)
	public String getName() 
	{
		return name;
	}
	public void setName(String name) 
	{
		this.name = name;
	}
	
	@Column(name = "OBJECT_ID", length = 100, nullable = false)
	public String getObjectId() 
	{
		return objectId;
	}
	public void setObjectId(String objectId) 
	{
		this.objectId = objectId;
	}
	
	@Column(name = "RFID", length = 255)
	public String getRfid() 
	{
		return rfid;
	}
	public void setRfid(String rfid) 
	{
		this.rfid = rfid;
	}
	
	@Column(name = "SERIAL_NUMBER", length = 255)
	public String getSerialNumber() 
	{
		return serialNumber;
	}
	public void setSerialNumber(String serialNumber) 
	{
		this.serialNumber = serialNumber;
	}
	
	@Column(name = "LENGTH", length = 100)
	public String getLength() 
	{
		return length;
	}
	public void setLength(String length) 
	{
		this.length = length;
	}
	
	@Column(name = "ANTENNA_SIDE_ARM_TYPE_ID", nullable = false)
	public String getAntennaSideArmType() 
	{
		return antennaSideArmType;
	}
	public void setAntennaSideArmType(String antennaSideArmType) 
	{
		this.antennaSideArmType = antennaSideArmType;
	}
	
	@Column(name = "SITE_ID", nullable = false)
	public String getSite() 
	{
		return site;
	}
	public void setSite(String site) 
	{
		this.site = site;
	}
	
	@Column(name = "ANTENNA_ONSITE_ID")
	public String getParentAntenna() 
	{
		return parentAntenna;
	}
	public void setParentAntenna(String parentAntenna) 
	{
		this.parentAntenna = parentAntenna;
	}
	
	@Column(name = "INSERT_DATE")
	public LocalDateTime getInsertDate() 
	{
		return insertDate;
	}
	public void setInsertDate(LocalDateTime insertDate) 
	{
		this.insertDate = insertDate;
	}
	
	@Column(name = "CHANGE_DATE")
	public LocalDateTime getChangeDate() 
	{
		return changeDate;
	}
	public void setChangeDate(LocalDateTime changeDate) 
	{
		this.changeDate = changeDate;
	}
	
	@Column(name = "INSERT_BY", length = 100)
	public String getInsertedBy() 
	{
		return insertedBy;
	}
	public void setInsertedBy(String insertedBy)
	{
		this.insertedBy = insertedBy;
	}
	
	@Column(name = "CHANGED_BY", length = 100)
	public String getChangedBy() 
	{
		return changedBy;
	}
	public void setChangedBy(String changedBy) 
	{
		this.changedBy = changedBy;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Override
	public String toString() {		
		return getName();
	}
	
	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	@XmlTransient
	public String getElementName() {
		return getName();
	}

	@Override
	@Transient
	@XmlTransient
	public String getElementId() {
		return getId();
	}

	@Override
	@Transient
	@XmlTransient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	@XmlTransient
	public AntennaSideArm getNptView() {
		return this;
	}
	 
	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}
	
	@Override
	@Transient
	public String getNptName() {
		return getName();
	}
 	
}
