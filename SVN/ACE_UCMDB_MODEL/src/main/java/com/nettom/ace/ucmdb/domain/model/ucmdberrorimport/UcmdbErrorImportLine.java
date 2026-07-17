package com.nettom.ace.ucmdb.domain.model.ucmdberrorimport;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "UCMDB_ERROR_IMPORT_LINE")
public class UcmdbErrorImportLine implements PersistentEntity<String> {

	private String id;
	private String importId;
	private Integer row;
	private String message;
	private String category;
	private PossibleNodeType nodeType;

	public UcmdbErrorImportLine() {
		super();
	}

	public UcmdbErrorImportLine(String id, String importId, Integer row, String message, String messageType) {
		super();
		this.id = id;
		this.importId = importId;
		this.row = row;
		this.message = message;
		this.category = messageType;
	}
	
	public UcmdbErrorImportLine(String id, String importId, String message, String messageType) {
		super();
		this.id = id;
		this.importId = importId;
		this.message = message;
		this.category = messageType;
	}
	
	public UcmdbErrorImportLine(String id, String importId, Integer row, String message, String messageType, PossibleNodeType nodeType) {
		super();
		this.id = id;
		this.importId = importId;
		this.row = row;
		this.message = message;
		this.category = messageType;
		this.nodeType = nodeType;
	}

	@Id
	@Column(name = "LINE_ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "UCMDB_ERROR_IMPORT_ID")
	public String getImportId() {
		return importId;
	}

	public void setImportId(String importId) {
		this.importId = importId;
	}

	@PropertyUI(displayName = "Row Number", order = 0)
	@Column(name = "ROW_NUMBER")
	public Integer getRow() {
		return row;
	}

	public void setRow(Integer row) {
		this.row = row;
	}

	@PropertyUI(displayName = "Message", order = 1)
	@Column(name = "MESSAGE")
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}
	
	@PropertyUI(displayName = "Category", order = 2)
	@Column(name = "CATEGORY")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}
	
	@Column(name = "NODE_TYPE")
	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
}