package com.nettom.ace.ucmdb.domain.model.view.passiveelement;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.AttributeType;
import com.nettom.ace.ucmdb.domain.utils.SerializationUtils;

@Entity
@Table(name = "UCMDB_VERTEX_ATTRIBUTE_VW")
public class InvPassiveNodeAttribute implements PersistentEntity<String>{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private String id;
	private String vertex;
	private String attribute;
	private String attributeName;
	private String value;
	private AttributeType attributeType = null;
	private String attributeTypeDetails;

	@Id
	@Override
	public String getId() {
		return id;
	}

	@Column(name = "VERTEX")
	public String getVertex() {
		return vertex;
	}
	public void setVertex(String vertex) {
		this.vertex = vertex;
	}
	@Column(name = "ATTRIBUTE")
	public String getAttribute() {
		return attribute;
	}
	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}
	@Column(name = "ATTRIBUTE_NAME")
	public String getAttributeName() {
		return attributeName;
	}
	public void setAttributeName(String attributeName) {
		this.attributeName = attributeName;
	}
	@Column(name = "VALUE",length=4000)
	public String getValue() {
		return value==null ? "" : value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	public void setId(String id) {
		this.id = id;
	}

	@Transient
	public AttributeType getAttributeType() {
		return attributeType;
	}

	public void setAttributeType(AttributeType attributeType) {
		this.attributeType = attributeType;
		this.attributeTypeDetails = SerializationUtils.writeJackson(attributeType);
	}

	@Lob
	@XmlTransient
	@Column(name = "ATTRIBUTE_TYPE", length = 4000, nullable = false)
	public String getAttributeTypeDetails() {
		return attributeTypeDetails;
	}

	public void setAttributeTypeDetails(String attributeTypeDetails) {
		this.attributeTypeDetails = attributeTypeDetails;
		if(attributeTypeDetails != null)
			attributeType = SerializationUtils.readJackson(attributeTypeDetails, AttributeType.class);
		else
			attributeType = null;
	}




}
