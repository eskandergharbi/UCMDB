package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;



@Entity
@Table(name = "ADDITIONALINFOATTRIBUTETYPE")
public class AdditionalInfoAttributeType extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private PossibleNodeType elementType;
	private String attribute;
	public AdditionalInfoAttributeType() {
		
	}
	
	@Id
	@Column(name = "attributetypeid")
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
//	@ManyToOne(fetch = FetchType.LAZY)
	@Column(name = "attributeid", nullable = false)
	public String getAttribute() {
		return attribute;
	}

	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}

	@Column(name = "elementType")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getElementType() {
		return elementType;
	}

	public void setElementType(PossibleNodeType elementType) {
		this.elementType = elementType;
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result
				+ ((elementType == null) ? 0 : elementType.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		AdditionalInfoAttributeType other = (AdditionalInfoAttributeType) obj;
		if (elementType != other.elementType)
			return false;
		if (!attribute.equals(other.getAttribute()))
			return false;
		return true;
	}

}