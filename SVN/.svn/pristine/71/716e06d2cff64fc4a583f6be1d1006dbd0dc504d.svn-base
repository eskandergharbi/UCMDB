package com.nettom.ace.ucmdb.domain.model.network.threeg;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


@Entity
@Table(name = "ROUTERPIECE")
@XmlAccessorType(XmlAccessType.PROPERTY)
@XmlType(name = "RouterPiece")
public class RouterPiece extends CrossConnectionPiece<RouterPiece>{
	
/**
	 * 
	 */
	private static final long serialVersionUID = 8445102432559589758L;
	
	private String router;
	
	// Constructors
	/** default constructor */
	public RouterPiece() {
	}
	
	/** minimal constructor */
	public RouterPiece(String id) {
		this.id = id;
	}
	
	// Property accessors
	@Id
	@Column(name = "RouterPieceID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "Name", length = 200)
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	@Column(name = "ObjectID", length = 200)
	public String getObjectId() {
		return this.objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@Column(name = "RouterID")
	public String getRouter() {
		return router;
	}
	
	public void setRouter(String router) {
		this.router = router;
	}

	@Transient
	@Override
	public String getCatalogType() {
		return null;
	}

	@Override
	@Transient
	public RouterPiece getNptView() {
	
		return null;
	}
	

}
