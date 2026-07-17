package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "VERSIONBACKUPELEMENT")
public class VersionBackupElement extends NepObject {
	
	private static final long serialVersionUID = 1L;
	
	private PossibleNodeType elementType;
	private String objectId;
	private String nodeType;
	private String versionBackupConfId;
	private String srcVersionId;
	private String parentId;
	private Boolean folder = false;
	
	/** default constructor */
	public VersionBackupElement() {
		super();
	}
	
	/** minimal constructor */
	public VersionBackupElement(String id) {
		super(id);
	}
	
	@Id
	@Column(name = "backupElementId")
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "elementType")
	public PossibleNodeType getElementType() {
		return elementType;
	}
	
	public void setElementType(PossibleNodeType elementType) {
		this.elementType = elementType;
	}
	
	@Column(name = "objectId")
	public String getObjectId() {
		return objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@Column(name = "nodeType")
	public String getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}
	
	@Column(name = "versionBackupConfId")
	public String getVersionBackupConfId() {
		return versionBackupConfId;
	}
	
	public void setVersionBackupConfId(String versionBackupConfId) {
		this.versionBackupConfId = versionBackupConfId;
	}

	@Column(name = "srcVersionId")
	public String getSrcVersionId() {
	    return srcVersionId;
    }

	public void setSrcVersionId(String srcVersionId) {
	    this.srcVersionId = srcVersionId;
    }

	@Column(name = "parentId")
	public String getParentId() {
		return parentId;
	}

	public void setParentId(String parentId) {
		this.parentId = parentId;
	}
	
	@Column(name = "isFolder")
	public Boolean getFolder() {
		return folder;
	}

	public void setFolder(Boolean folder) {
		this.folder = folder;
	}
	
}