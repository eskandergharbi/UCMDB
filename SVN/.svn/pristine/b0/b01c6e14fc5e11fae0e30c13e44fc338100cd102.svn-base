package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.history.model.HistoryTrackable;

@Entity
@Table(name = "VERTEXATTRIBUTEVALUE")
@XmlRootElement(name = "values")
public class PassiveElementAttributeTypeValue implements Serializable, HistoryTrackable,
		PersistentEntity<PassiveElementAttributeTypeValuePK>, Comparable<PassiveElementAttributeTypeValue> {

	private static final long serialVersionUID = 1L;
	public static final String PARAM_DATE_FORMAT = "yyyy-MM-dd";

	private PassiveElementAttributeTypeValuePK id;
	private String Value;
	private String vertex;
	public PassiveElementAttributeTypeValue() {
		this.id = new PassiveElementAttributeTypeValuePK();
	}

	public PassiveElementAttributeTypeValue(PassiveElementAttributeTypeValuePK id) {
		this.id = id;

	}

	@EmbeddedId
	public PassiveElementAttributeTypeValuePK getId() {
		return this.id;
	}

	@XmlTransient
	@Transient
	public Serializable getHistoryObjectId() {
		return this.id;
	}

	public void setId(PassiveElementAttributeTypeValuePK id) {
		this.id = id;
	}

	@Column(name = "VALUE", length = 4000)
	public String getValue() {
		return Value;
	}

	public void setValue(String value) {
		Value = value;
	}

	@Column(name = "VERTEX", insertable = false, updatable = false)
	public String getVertex() {
	    return vertex;
	}


	public void setVertex(String vertex) {
		this.vertex = vertex;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((Value == null) ? 0 : Value.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PassiveElementAttributeTypeValue other = (PassiveElementAttributeTypeValue) obj;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		return true;
	}

	@Override
	public int compareTo(PassiveElementAttributeTypeValue o) {
		int compareValue = 0;
		if (this.getId().getElement() != null && o.getId().getElement() != null) {
			if (this.getId() != null && o.getId() != null) {
				compareValue += 4049 * this.getId().getElement().compareTo(o.getId().getElement())
						+ getId().compareTo(o.getId());
			}
			return compareValue;
		}
		return Integer.MIN_VALUE;
	}

}
