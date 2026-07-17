package com.nettom.ace.ucmdb.domain.model.dto.signalflow;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.SignalFlowRole;

public class SignalFlowDto {

	private String id;
	private String name;
	private String objectId;
	private String siteId;
	private String siteName;
	private String manufacturerName;
	private Integer nodeIndex_1;// equiv PortKey in InvRanInterfacePort et unique par nodeId et version
	private String boardTypeCode_1;
	private String caption_1;
	private Integer nodeIndex_2;// equiv PortKey in InvRanInterfacePort et unique par nodeId et version
	private String boardTypeCode_2;
	private String caption_2;
	private String interface1Id;
	private String interface2Id;
	private String nodeId;
	private String description;
	private String versionId;
	private String possibilityId;
	protected ImporterConnector importerConnector;
	private SignalFlowRole signalFlowRole = SignalFlowRole.Main;
	
	@Transient
	public ImporterConnector getImporterConnector() {
		return importerConnector;
	}
	
	public void setImporterConnector(ImporterConnector importerConnector) {
		this.importerConnector = importerConnector;
	}
	
	/** Default Constructor */
	public SignalFlowDto() {
		super();
	}
	
	public SignalFlowDto(String id, String name, String objectId, String siteName, String manufacturerName, String caption_1, Integer nodeIndex_1, String boardTypeCode_1, String caption_2, Integer nodeIndex_2, String boardTypeCode_2/*, String interface2Id*/, String description, SignalFlowRole signalFlowRole) {
		super();
		this.id = id;
		this.name = name;
		this.objectId = objectId;
		this.siteName = siteName;
		this.manufacturerName = manufacturerName;
		this.caption_1 = caption_1;
		this.nodeIndex_1 = nodeIndex_1;
		this.boardTypeCode_1 = boardTypeCode_1;
		this.caption_2 = caption_2;
		this.nodeIndex_2 = nodeIndex_2;
		this.boardTypeCode_2 = boardTypeCode_2;
//		this.interface2Id = interface2Id;
		this.description = description;
		this.signalFlowRole = signalFlowRole;
	}
	
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getInterface1Id() {
		return interface1Id;
	}
	
	public void setInterface1Id(String interface1Id) {
		this.interface1Id = interface1Id;
	}
	
	public String getInterface2Id() {
		return interface2Id;
	}
	
	public void setInterface2Id(String interface2Id) {
		this.interface2Id = interface2Id;
	}
	
	public String getNodeId() {
		return nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	@Override
	public String toString() {
		return description;
	}

	public String getPossibilityId() {
		return possibilityId;
	}
	
	public void setPossibilityId(String possibilityId) {
		this.possibilityId = possibilityId;
	}
	
	@Enumerated(EnumType.STRING)
	public SignalFlowRole getSignalFlowRole() {
    	return signalFlowRole;
    }

	public void setSignalFlowRole(SignalFlowRole signalFlowRole) {
    	this.signalFlowRole = signalFlowRole;
    }
	
	public String getName() {
		return this.name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getObjectId() {
		return this.objectId;
	}
	
	public void setObjectId(String objectId) {
		this.objectId = objectId;
	}
	
	@XmlIDREF
	public String getSite() {
		return this.siteId;
	}
	
	public void setSite(String siteId) {
		this.siteId = siteId;
	}
	
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}
	
	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}
	
	public Integer getNodeIndex_1() {
		return nodeIndex_1;
	}

	public void setNodeIndex_1(Integer nodeIndex) {
		this.nodeIndex_1 = nodeIndex;
	}
	
	public String getBoardTypeCode_1() {
		return boardTypeCode_1;
	}

	public void setBoardTypeCode_1(String boardTypeCode) {
		this.boardTypeCode_1 = boardTypeCode;
	}
	
	public String getCaption_1() {
		return caption_1;
	}

	public void setCaption_1(String caption) {
		this.caption_1 = caption;
	}
	
	public Integer getNodeIndex_2() {
		return nodeIndex_2;
	}

	public void setNodeIndex_2(Integer nodeIndex) {
		this.nodeIndex_2 = nodeIndex;
	}
	
	public String getBoardTypeCode_2() {
		return boardTypeCode_2;
	}

	public void setBoardTypeCode_2(String boardTypeCode) {
		this.boardTypeCode_2 = boardTypeCode;
	}
	
	public String getCaption_2() {
		return caption_2;
	}

	public void setCaption_2(String caption) {
		this.caption_2 = caption;
	}
	
}