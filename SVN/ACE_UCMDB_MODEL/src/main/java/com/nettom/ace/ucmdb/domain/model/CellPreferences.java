package com.nettom.ace.ucmdb.domain.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "CELL_PREFERENCES")
public class CellPreferences extends NepObject {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private PossibleNodeType nodeType;
	private boolean allowCarriers;
	
	public CellPreferences() {
		
	}
	
	public CellPreferences(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "node_type")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	
	@Column(name = "allow_carriers")
	public boolean isAllowCarriers() {
		return allowCarriers;
	}
	
	public void setAllowCarriers(boolean allowCarriers) {
		this.allowCarriers = allowCarriers;
	}
	
}