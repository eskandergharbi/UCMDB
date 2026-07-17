package com.nettom.ace.ucmdb.domain.model.catalog;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;;

@Entity
@Table(name = "PROTECTIONBOARDTYPES")
public class ProtectionBoardTypes  {
	
	private static final long serialVersionUID = 1L;
	private String id;
	private String shelfTypeId;
	private String mainBoardTypeSlot;
	private String protectionBoardtypeSlot;
	private String catalogId;
	
	
	@Id
	@Column(name = "PROTECTIONBOARDTYPESID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	
	public void setId(String id) {
		this.id = id;
	}


	@Column(name = "SHELFTYPEID", nullable = false)
	public String getShelfTypeId() {
		return shelfTypeId;
	}
	
	public void setShelfTypeId(String shelfTypeId) {
		this.shelfTypeId = shelfTypeId;
	}
	
	
	@Column(name = "MAINBOARDTYPESLOTID", nullable = false)
	public String getMainBoardTypeSlot() {
		return mainBoardTypeSlot;
	}
	
	public void setMainBoardTypeSlot(String mainBoardTypeSlot) {
		this.mainBoardTypeSlot = mainBoardTypeSlot;
	}
	
	@Column(name = "PROTECTIONBOARDTYPESLOTID", nullable = false)
	public String getProtectionBoardtypeSlot() {
		return protectionBoardtypeSlot;
	}
	
	public void setProtectionBoardtypeSlot(String protectionBoardtypeSlot) {
		this.protectionBoardtypeSlot = protectionBoardtypeSlot;
	}

	
	public String getCatalogId() {
		return catalogId;
	}

	public void setCatalogId(String catalogId) {
		this.catalogId = catalogId;
	}
}
