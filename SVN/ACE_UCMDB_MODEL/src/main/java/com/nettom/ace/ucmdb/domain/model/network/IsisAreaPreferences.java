package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.network.enums.TemplateType;

@Entity
@Table(name = "ISIS_AREA_PREFERENCES")
public class IsisAreaPreferences extends NepObject implements Comparable<IsisAreaPreferences> {

	private static final long serialVersionUID = 1L;

	private TemplateType templateType;

	private String nodeType;
	private String manufacturerName;
	private String equipmentModel;

	private String areaId;
	private String selId;

	public IsisAreaPreferences() {

	}

	public IsisAreaPreferences(String id) {
		this.id = id;
	}

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return id;
	}

	@Column(name = "TEMPLATE_TYPE")
	@Enumerated(EnumType.STRING)
	public TemplateType getTemplateType() {
		return templateType;
	}

	public void setTemplateType(TemplateType templateType) {
		this.templateType = templateType;
	}

	@Column(name = "NODE_TYPE")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "MANUFACTURER_NAME")
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	@Column(name = "EQUIPMENT_MODEL")
	public String getEquipmentModel() {
		return equipmentModel;
	}

	public void setEquipmentModel(String equipmentModel) {
		this.equipmentModel = equipmentModel;
	}

	@Column(name = "AREA_ID")
	public String getAreaId() {
		return areaId;
	}

	public void setAreaId(String areaId) {
		this.areaId = areaId;
	}

	@Column(name = "SEL_ID")
	public String getSelId() {
		return selId;
	}

	public void setSelId(String selId) {
		this.selId = selId;
	}

	@Override
	public int compareTo(IsisAreaPreferences o) {
		return templateType.compareTo(o.getTemplateType());
	}

	@Override
	public String toString() {
		return this.areaId + "." + this.selId;
	}
}
