package com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.view.network.InvNepObject;

@Entity
@Table(name = "UCMDB_NODE_INTERFACES_VW")
public class NodeInterfacesView extends InvNepObject{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1729182376703697373L;
	
	private String versionId;
	private String interfaceName;
	private Integer interfaceIndex;// port
	private String nodeId;
	private String portCaption;
	private String boardTypeCode;
	private String ipDataId;
	
	@Id
	@Column(name = "ID", nullable = false)
	@Override
	public String getId() {
		return super.getId();
	}

	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "INTERFACENAME")
	public String getInterfaceName() {
		return interfaceName;
	}

	public void setInterfaceName(String interfaceName) {
		this.interfaceName = interfaceName;
	}

	@Column(name = "INTERFACEINDEX")
	public Integer getInterfaceIndex() {
		return interfaceIndex;
	}

	public void setInterfaceIndex(Integer interfaceIndex) {
		this.interfaceIndex = interfaceIndex;
	}

	@Column(name = "NODE_ID")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "PORT_CAPTION")
	public String getPortCaption() {
		return portCaption;
	}

	public void setPortCaption(String portCaption) {
		this.portCaption = portCaption;
	}
	
	@Column(name = "boardtypecode")
    public String getBoardTypeCode() {
        return boardTypeCode;
    }

    public void setBoardTypeCode(String board_type_code) {
        this.boardTypeCode = board_type_code;
    }

    @Column(name = "IPDATAID")
	public String getIpDataId() {
		return ipDataId;
	}

	public void setIpDataId(String ipDataId) {
		this.ipDataId = ipDataId;
	}

}
