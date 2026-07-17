package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NepObject;

@Entity
@Table(name = "VERTEX")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@XmlRootElement(name = "element")
@XmlType(name = "element")
@XmlSeeAlso({ PassiveNode.class })
public abstract class AbstractPassiveElement extends Followed {

	private static final long serialVersionUID = 1L;

	private String name;
	private String category;

	protected AbstractPassiveElement() {
		super();
	}
 
	protected AbstractPassiveElement(String id) {
		super(id);
	}

	@Id
	@Column(name = "VERTEXID", nullable = false)
	@XmlTransient
	@Override
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "NAME", length = 255)
	@XmlElement(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Column(name = "VERTEXTYPE", nullable = true, insertable = true, updatable = true)
	@XmlElement(name = "passiveCategory")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Override
	public String toString() {
		return name;
	}

	@Override
	@XmlTransient
	@Transient
	public String getXmlID() {
		return null;
	}

}
