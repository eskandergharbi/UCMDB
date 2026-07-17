package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.AdminStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.InterfaceState;

@Entity
@Table(name = "EQUIPEMENTCOLORDETAILS")
public class EquipementColorPreferencesDetails extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6452835616717231136L;
	
private String color;
	
	private NetStatus nepStatus;
	
	private AdminStatus adminStatus;
	
	private InterfaceState interfaceState;
	
	private Boolean isLinked;
	private Boolean isConfigured;
	
	private EquipementColorPreferences equipementColorPreferences;
	
	
	/**
	 * Default
	 */
	public EquipementColorPreferencesDetails() {
		
	}
	
	public EquipementColorPreferencesDetails(String id, NetStatus nepStatus) {
		this.id = id;
		this.nepStatus = nepStatus;
	}
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "COLOR")
	public String getColor() {
		return color;
	}
	
	public void setColor(String color) {
		this.color = color;
	}
	
	@ManyToOne
	@JoinColumn(name = "NEPSTATUS", nullable = false)
	public NetStatus getNepStatus() {
		return nepStatus;
	}
	
	public void setNepStatus(NetStatus nepStatus) {
		this.nepStatus = nepStatus;
	}
	
	@Column(name = "ADMINSTATUS")
	@Enumerated(EnumType.STRING)
	public AdminStatus getAdminStatus() {
		return adminStatus;
	}
	
	public void setAdminStatus(AdminStatus adminStatus) {
		this.adminStatus = adminStatus;
	}
	
	@Column(name = "INTERFACESTATE")
	@Enumerated(EnumType.STRING)
	public InterfaceState getInterfaceState() {
		return interfaceState;
	}
	
	public void setInterfaceState(InterfaceState interfaceState) {
		this.interfaceState = interfaceState;
	}
	
	@Column(name = "ISLINKED")
	public Boolean getIsLinked() {
		return isLinked;
	}
	
	public void setIsLinked(Boolean isLinked) {
		this.isLinked = isLinked;
	}
	
	@Column(name = "ISCONFIGURED")
	public Boolean getIsConfigured() {
		return isConfigured;
	}
	
	public void setIsConfigured(Boolean isConfigured) {
		this.isConfigured = isConfigured;
	}
	
	@ManyToOne
	@JoinColumn(name = "EQUIPEMENTCOLORPREFERENCES")
	@XmlIDREF
	public EquipementColorPreferences getEquipementColorPreferences() {
		return equipementColorPreferences;
	}
	
	public void setEquipementColorPreferences(EquipementColorPreferences equipementColorPreferences) {
		this.equipementColorPreferences = equipementColorPreferences;
	}
	
	
	public String toString()
	{
		if(nepStatus != null)
			return nepStatus.toString();
		return "hello";
	}
	
	public void copy(EquipementColorPreferencesDetails colorPreferencesDetails) {
		this.color = colorPreferencesDetails.getColor();
		
		this.adminStatus = colorPreferencesDetails.getAdminStatus();
		
		this.interfaceState = colorPreferencesDetails.getInterfaceState();
		
		this.isLinked = colorPreferencesDetails.getIsLinked();
		this.isConfigured = colorPreferencesDetails.getIsConfigured();
		
	}
}
