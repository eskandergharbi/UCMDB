package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.OrderBy;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@Embeddable
@XmlRootElement
public class PassiveElementAttributeTypeValuePK
		implements Serializable, Comparable<PassiveElementAttributeTypeValuePK> {

	private static final long serialVersionUID = 1L;

	private String attribute;
	private String element;

	public PassiveElementAttributeTypeValuePK() {
		super();
	}

	public PassiveElementAttributeTypeValuePK(String attribute, String element) {
		this.attribute = attribute;
		this.element = element;
	}

	@Column(name = "ATTRIBUTE", columnDefinition = "ATTRIBUTEID")
	@OrderBy("name")
	@XmlElement
	public String getAttribute() {
		return attribute;
	}

	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}

	@Column(name = "VERTEX", columnDefinition = "VERTEXID")
	@XmlElement
	public String getElement() {
		return element;
	}

	public void setElement(String element) {
		this.element = element;
	}

	@Override
	public int hashCode() {
		final int prime = 97;
		int result = 7;
		result = prime * result + ((attribute == null) ? 0 : attribute.hashCode());
		result = prime * result + ((element == null) ? 0 : element.hashCode());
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
		PassiveElementAttributeTypeValuePK other = (PassiveElementAttributeTypeValuePK) obj;
		if (attribute == null) {
			if (other.attribute != null)
				return false;
		} else if (!attribute.equals(other.attribute))
			return false;
		if (element == null) {
			if (other.element != null)
				return false;
		} else if (!element.equals(other.element))
			return false;
		return true;
	}

	@Override
	public int compareTo(PassiveElementAttributeTypeValuePK o) {
		if(this.getAttribute()!=null && o.getAttribute()!=null) {
			return getAttribute().compareTo(o.getAttribute());
		}
		return -5000;
	}

}
