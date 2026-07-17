package com.nettom.ace.ucmdb.domain.model.common.serviceaccount;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "SERVICE_TYPE_HARDWARE_INFO")
public class ServiceTypeHardwareInfo extends Followed{

	private static final long serialVersionUID = -8304196348568333536L;
	
	private String boardTypeId;
	private PossibleNodeType nodeType;
	private String typeCategory;
	private String catalogId;
	private String portType;
	private String serviceTypeHardwareId;
	
	public ServiceTypeHardwareInfo() {
		super();
	}

	public ServiceTypeHardwareInfo(String id, String insertBy, LocalDateTime insertdate, String changedby, LocalDateTime changedate,
			String boardTypeId,PossibleNodeType nodeType, String typeCategory, String catalogId, String portType, String serviceTypeHardwareId) {
		super(id, insertBy, insertdate, changedby, changedate);
		this.boardTypeId = boardTypeId;
		this.nodeType = nodeType;
		this.typeCategory = typeCategory;
		this.catalogId = catalogId;
		this.portType = portType;
		this.serviceTypeHardwareId = serviceTypeHardwareId;
	}
	
	@Id
	public String getId(){
		return id;
	}

	@Column(name = "BOARD_TYPE_ID")
	public String getBoardTypeId() {
		return boardTypeId;
	}

	public void setBoardTypeId(String boardTypeId) {
		this.boardTypeId = boardTypeId;
	}

	@Enumerated(EnumType.STRING)
	@Column(name = "NODE_TYPE")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "TYPE_CATEGORY")
	public String getTypeCategory() {
		return typeCategory;
	}

	public void setTypeCategory(String typeCategory) {
		this.typeCategory = typeCategory;
	}

	@Column(name = "CATALOG_ID")
	public String getCatalogId() {
		return catalogId;
	}

	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
	@Column(name = "PORT_TYPE")
	public String getPortType() {
		return portType;
	}

	public void setPortType(String portType) {
		this.portType = portType;
	}

	@Column(name = "SERVICE_TYPE_HARDWARE_ID")
	public String getServiceTypeHardwareId() {
		return serviceTypeHardwareId;
	}

	public void setServiceTypeHardwareId(String serviceTypeHardwareId) {
		this.serviceTypeHardwareId = serviceTypeHardwareId;
	}
	
	@Transient
	public String getEquipmentType(){
		if(typeCategory!=null && !typeCategory.isEmpty())
			return typeCategory;
		else if(nodeType!=null)
			return nodeType.name();
		return null;
	}
}
