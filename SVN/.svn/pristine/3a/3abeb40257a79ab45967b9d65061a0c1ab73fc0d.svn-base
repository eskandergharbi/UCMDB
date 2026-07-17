package com.nettom.ace.ucmdb.domain.model.autoimporter;

import java.sql.Date;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "NETWORKELEMENTDUMP")
public class NetworkElementDump extends Followed {
	
	/**
	 * 
	 */
    private static final long serialVersionUID = 1L;
    
	private String nodeId;
	private PossibleNodeType nodeType;
	private String filePath;
	private LocalDateTime fileChangeDate;
	private Boolean checkedIn;
	private String versionId;
	
	@Id
	@Column(name = "NetworkElementDumpID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Column(name = "NodeType")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	
	@Column(name = "NodeId")
	public String getNodeId() {
		return nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "FilePath")
	public String getFilePath() {
	    return filePath;
    }

	public void setFilePath(String filePath) {
	    this.filePath = filePath;
    }

	@Column(name = "FileChangeDate")
	public LocalDateTime getFileChangeDate() {
	    return fileChangeDate;
    }

	public void setFileChangeDate(LocalDateTime fileChangeDate) {
	    this.fileChangeDate = fileChangeDate;
    }

	@Column(name = "CheckedIn")
	public Boolean getCheckedIn() {
	    return checkedIn;
    }

	public void setCheckedIn(Boolean checkedIn) {
	    this.checkedIn = checkedIn;
    }
}
