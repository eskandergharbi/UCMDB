package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "all_pieces")
public class InvPieces extends  NepObject {
	private static final long serialVersionUID = -2343949279594896057L;
	
	private String objectId;
	private String name;
	private String parentId;
	private PossibleNodeType prentType;
	
	@Id
	@Column(name = "id")
	public String getId() {
		return id;
	}
	
	@Column(name = "objectid")
	public String getObjectId() {
		return objectId;
	}
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@Column(name = "name")
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "parent_id")
	public String getParentId() {
		return parentId;
	}
	public void setParentId(String parentId) {
		this.parentId = parentId;
	}
	
	@Column(name = "parent_type")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getPrentType() {
		return prentType;
	}
	public void setPrentType(PossibleNodeType prentType) {
		this.prentType = prentType;
	}
	
	

}
