package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;


import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.autoimporter.ImporterConnector;
@Entity
@Table(name = "SIGNAL_FLOW")
public class SignalFlow extends NepObject {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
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
	public SignalFlow() {
		super();
	}
	
	/** Minimal Constructor */
	public SignalFlow(String id) {
		super(id);
	}
	
	@Id
	@Column(name = "SignalFlowId", nullable = false)
	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "interface1Id")
	public String getInterface1Id() {
		return interface1Id;
	}
	
	public void setInterface1Id(String interface1Id) {
		this.interface1Id = interface1Id;
	}
	
	@Column(name = "interface2Id")
	public String getInterface2Id() {
		return interface2Id;
	}
	
	public void setInterface2Id(String interface2Id) {
		this.interface2Id = interface2Id;
	}
	
	@Column(name = "nodeId")
	public String getNodeId() {
		return nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	@Column(name = "description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	@Column(name = "versionId")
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

	@Column(name = "possibilityid")
	public String getPossibilityId() {
		return possibilityId;
	}
	
	public void setPossibilityId(String possibilityId) {
		this.possibilityId = possibilityId;
	}
	
	@Column(name="signalflowrole")
	@Enumerated(EnumType.STRING)
	public SignalFlowRole getSignalFlowRole() {
    	return signalFlowRole;
    }

	public void setSignalFlowRole(SignalFlowRole signalFlowRole) {
    	this.signalFlowRole = signalFlowRole;
    }
	
	@Override
	protected void computeImportableId() {
		try{
			String nodeId = getNodeId();
			String firstInterfaceId = getInterface1Id();
			String secondInterfaceId = getInterface2Id();
			
			if(nodeId != null && firstInterfaceId != null && secondInterfaceId != null){
				StringBuffer sb = new StringBuffer(nodeId);
				sb.append(":");
				sb.append(firstInterfaceId);
				sb.append("_");
				sb.append(secondInterfaceId);
				setId(sb.toString());
			}
		}
		catch(Exception e){

		}
	}	
}
