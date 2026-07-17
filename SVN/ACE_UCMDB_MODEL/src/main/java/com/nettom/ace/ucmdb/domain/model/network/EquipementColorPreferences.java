package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModel;
import com.nettom.ace.ucmdb.domain.model.network.enums.TemplateType;

@Entity
@Table(name = "EQUIPEMENTCOLORPREFERENCES")
public class EquipementColorPreferences extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -9079816092194085327L;
	
	private String defaultColor;
	
	private String nepStatus;
	
	private String nodeType;
	private String manufacturerName;
	
	private EquipmentModel equipmentModel;
	
	private TemplateType templateType;
	
	private Boolean useAdminState = false;
	private Boolean useInterfaceState = false;
	private Boolean useConfigured = false;
	private Boolean useLinked = false;
	
	private byte[] image;
	
	public EquipementColorPreferences() {}
	
	public EquipementColorPreferences(String id)
	{
		this.id = id;
	}
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return id;
	}
	
	@Column(name = "DEFAULTCOLOR")
	public String getDefaultColor() {
		return defaultColor;
	}
	
	public void setDefaultColor(String defaultColor) {
		this.defaultColor = defaultColor;
	}
	
	@JoinColumn(name = "NEPSTATUS")
	public String getNepStatus() {
		return nepStatus;
	}
	
	public void setNepStatus(String defaultLabel) {
		this.nepStatus = defaultLabel;
	}
	
	@Column(name = "NODETYPE")
	public String getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	
	@ManyToOne
	@JoinColumn(name = "EQUIPMENTMODEL")
	@XmlIDREF
	public EquipmentModel getEquipmentModel() {
		return equipmentModel;
	}
	
	public void setEquipmentModel(EquipmentModel equipmentModel) {
		this.equipmentModel = equipmentModel;
	}
	
	@Column(name = "USEADMINSTATE")
	public boolean isUseAdminState() {
		return useAdminState;
	}
	
	public void setUseAdminState(boolean useAdminState) {
		this.useAdminState = useAdminState;
	}
	
	@Column(name = "USECONFIGURED")
	public boolean isUseConfigured() {
		return useConfigured;
	}
	
	public void setUseConfigured(boolean useConfigured) {
		this.useConfigured = useConfigured;
	}
	
	@Column(name = "USELINESTATE")
	public boolean isUseInterfaceState() {
		return useInterfaceState;
	}
	
	public void setUseInterfaceState(boolean useLineState) {
		this.useInterfaceState = useLineState;
	}
	
	@Column(name = "USELINKED")
	public boolean isUseLinked() {
		return useLinked;
	}
	
	public void setUseLinked(boolean useLinked) {
		this.useLinked = useLinked;
	}
	
	@Column(name = "MANUFACTURERNAME")
	public String getManufacturerName() {
		return manufacturerName;
	}
	
	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}
	
	@Column(name = "TEMPLATETYPE")
	@Enumerated(EnumType.STRING)
	public TemplateType getTemplateType() {
		return templateType;
	}
	
	public void setTemplateType(TemplateType templateType) {
		this.templateType = templateType;
	}
	
	@Column(name = "IMAGE")
	@Lob
	public byte[] getImage() {
		return image;
	}
	
	public void setImage(byte[] image) {
		this.image = image;
	}
}
