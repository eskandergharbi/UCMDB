package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.network.XmlSerialNumberAdapter;

/**
 * @author ahello
 */
@Entity
@Table(name = "NODESHELF")
@DiscriminatorColumn(name = "childtype", discriminatorType = DiscriminatorType.STRING)
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorValue("dummy")
public class NodeShelfCommon extends NepObject {
	private static final long serialVersionUID = 1L;
	
	public static final String SHELF = "Shelf";
	public static final String SUB_RACK = "Sub-Rack";
	
	protected Integer shelfIndex;
	private String shelfType;
	private String versionId;
	
	private String model;
	private String partNumber;
	private String serialNumber;
	private String description;
	private LocalDateTime manufacturingDate;
	private String manufacturerName;
	private String powerConsumption;
	private Integer issueNumber;
	private String additionalInformation;
	private String dimensionsAndWeight; // (HxWxD) in cm, Weight in Kg
	private Integer startRu = 1;
 	
	public NodeShelfCommon() {
		super();
	}
	
	public NodeShelfCommon(String id) {
		super();
		this.id = id;
	}
	
	@Id
	@Column(name = "shelfid", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "shelfindex", nullable = false)
	public Integer getShelfIndex() {
		return shelfIndex;
	}
	
	public void setShelfIndex(Integer shelfIndex) {
		this.shelfIndex = shelfIndex;
	}
	
 	@Column(name = "shelftype", nullable = false)
	public String getShelfType() {
		return shelfType;
	}
	
	public void setShelfType(String shelfType) {
		this.shelfType = shelfType;
	}
	
	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "manufacturingdate")
	public LocalDateTime getManufacturingDate() {
		return manufacturingDate;
	}
	
	public void setManufacturingDate(LocalDateTime manufacturingDate) {
		this.manufacturingDate = manufacturingDate;
	}
	
	@Column(name = "issuenumber")
	public Integer getIssueNumber() {
		return issueNumber;
	}
	
	public void setIssueNumber(Integer issueNumber) {
		this.issueNumber = issueNumber;
	}
	
	@Column(name = "model")
	public String getModel() {
		return model;
	}
	
	public void setModel(String model) {
		this.model = model;
	}
	
	@Column(name = "partNumber")
	public String getPartNumber() {
		return partNumber;
	}
	
	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}
	
	@Column(name = "serialNumber")
	@XmlJavaTypeAdapter(XmlSerialNumberAdapter.class)
	public String getSerialNumber() {
		return serialNumber;
	}
	
	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}
	
	@Column(name = "description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name = "powerConsumption")
	public String getPowerConsumption() {
		return powerConsumption;
	}
	
	public void setPowerConsumption(String powerConsumption) {
		this.powerConsumption = powerConsumption;
	}
	
	@Column(name = "additionalInformation")
	public String getAdditionalInformation() {
		return additionalInformation;
	}
	
	public void setAdditionalInformation(String additionalInformation) {
		this.additionalInformation = additionalInformation;
	}
	
	@Column(name = "dimensionsAndWeight")
	public String getDimensionsAndWeight() {
		return dimensionsAndWeight;
	}
	
	public void setDimensionsAndWeight(String dimensionsAndWeight) {
		this.dimensionsAndWeight = dimensionsAndWeight;
	}
	
	@Column(name = "manufacturername")
	public String getManufacturerName() {
		return manufacturerName;
	}
	
	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}
	
	@Column(name = "startru")
	public Integer getStartRu() {
		return startRu;
	}
	
	public void setStartRu(Integer startRu) {
		this.startRu = startRu;
	}
	@Transient
	public String getCabinet(){
		return null;
	}
}
