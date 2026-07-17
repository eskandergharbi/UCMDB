package com.nettom.ace.ucmdb.domain.model.network.passiveelement;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlRootElement;

import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;

@Entity
@XmlRootElement(name = "passiveNode")
public class PassiveNode extends AbstractPassiveElement
		implements NptObject<PassiveNode>, IElementWithAdditionalInfo, IElementWithName {

	private static final long serialVersionUID = 1L;

	private String site;
	private String catalog;
	private String passiveElementStatus;
	private String versionId;

	public PassiveNode() {
		super();
	}

	public PassiveNode(String id) {
		super(id);
	}

	@Column(name = "SITE", nullable = true, insertable = true, updatable = true)
	@XmlIDREF
	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	@Column(name = "VERTEXPARENT", nullable = true, insertable = true, updatable = true)
	public String getCatalog() {
		return catalog;
	}

	public void setCatalog(String catalog) {
		this.catalog = catalog;
	}

	@Column(name = "PE_STATUS_ID", nullable = true, insertable = true, updatable = true)
	public String getPassiveElementStatus() {
		return passiveElementStatus;
	}

	public void setPassiveElementStatus(String passiveElementStatus) {
		this.passiveElementStatus = passiveElementStatus;
	}

	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	// ***************** Functions from Bean
	@Override
	public int compareTo(Object o) {

		return toString().compareTo(o.toString());
	}

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public PassiveNode getNptView() {
		return this;
	}

	public PassiveNode copy() {
		PassiveNode newPassiveNode = new PassiveNode();
		newPassiveNode.setName(getName());
		newPassiveNode.setCatalog(getCatalog());
		newPassiveNode.setSite(getSite());
		newPassiveNode.setCategory(getCategory());
		return newPassiveNode;
	}

	@Override
	@Transient
	public String getElementName() {
		return getName();
	}

	@Override
	@Transient
	public String getElementId() {
		return getID_NPT();
	}

	@Override
	@Transient
	public String getEntryName() {
		return getName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getName();
	}

}
