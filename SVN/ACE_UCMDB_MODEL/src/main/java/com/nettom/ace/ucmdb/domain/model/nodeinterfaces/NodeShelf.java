package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;

@Entity
public class NodeShelf extends NodeShelfCommon implements IElementWithAdditionalInfo, IElementWithName {
	private static final long serialVersionUID = 1L;
	/** serialVersionUID */
	private String cabinet;

	public NodeShelf(String id) {
		super(id);
	}

	public NodeShelf() {
		super();
	}

	public NodeShelf(NodeCabinet cabinetBean, int shelfIndex, int startRu, String shelfType) {
		this();
        setCabinet(cabinetBean.getId());
		setShelfType(shelfType);
		setShelfIndex(shelfIndex);
	}

	@Column(name = "cabinetid")
	@XmlIDREF
	public String getCabinet() {
		return cabinet;
	}

	public void setCabinet(String cabinet) {
		this.cabinet = cabinet;
	}

	@Override
	@XmlTransient
	@Transient
	public String getElementId() {
		return getId();
	}

	@Transient
	@Override
	public String getElementName() {
		return getDescription();
	}

	@Override
	public String toString() {
		return "NodeShelf [cabinet=" + cabinet + ", shelfIndex=" + shelfIndex + ", ShelfType=" + getShelfType() + "]";
	}

	@Transient
	public String getQualifiedName() {
 		return null;
	}
	@Column(name = "VERSIONID")
	@Override
	public String getVersionId() {
		return super.getVersionId();
	}
	@Column(name = "SHELFID")
	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return super.getId();
	}
}