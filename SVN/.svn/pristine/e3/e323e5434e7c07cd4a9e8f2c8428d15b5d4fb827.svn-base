package com.nettom.ace.ucmdb.domain.dto;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnection;

public class TransferredOspConnection implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3547597083415772878L;

	private OspConnection ospConnection;

	// ###########################
	// DISPLAY ATTRIBUTES NODE 1
	// ###########################
	private String node1Name;
	private String node1ObjectId;
	private String site1ObjectId;
	private PossibleNodeType node1Type;
	private String node1TypeCategory;
	private String node1Code;
	private String node1Model;
	private String port1Key;
	private String port1Name;
	private String port1Status;

	// ###########################
	// DISPLAY ATTRIBUTES NODE 1
	// ###########################
	private String node2Name;
	private String node2ObjectId;
	private String site2ObjectId;
	private PossibleNodeType node2Type;
	private String node2TypeCategory;
	private String node2Code;
	private String node2Model;
	private String port2Key;
	private String port2Name;
	private String port2Status;

	private NetStatus mainStatus;
	private SubNetStatus secondaryStatus;
	private String info;
	private String changedBy;
	private LocalDateTime changedDate;

	private String bsw;
	private String bswPair;
	private String atbName;
	private String atbLongitude;
	private String atbLatitude;
	private String atbSize;
	private String ftp;

	public TransferredOspConnection() {

	}

	public TransferredOspConnection(OspConnection ospConnection) {
		super();
		this.ospConnection = ospConnection;

	}

	public TransferredOspConnection(OspConnection ospConnection, String node1Name, PossibleNodeType node1Type,
			String node1TypeCategory, String node1Code, String port1Key, String node2Name, PossibleNodeType node2Type,
			String node2TypeCategory, String node2Code, String port2Key, String port1Name, String port2Name) {
		super();
		init(ospConnection, node1Name, node1Type, node1TypeCategory, node1Code, port1Key, node2Name, node2Type,
				node2TypeCategory, node2Code, port2Key, port1Name, port2Name);
	}

	public void init(OspConnection ospConnection, String node1Name, PossibleNodeType node1Type,
			String node1TypeCategory, String node1Code, String port1Key, String node2Name, PossibleNodeType node2Type,
			String node2TypeCategory, String node2Code, String port2Key, String port1Name, String port2Name) {
		this.ospConnection = ospConnection;
		this.node1Name = node1Name;
		this.node1Type = node1Type;
		this.node1TypeCategory = node1TypeCategory;
		this.node1Code = node1Code;
		this.port1Key = port1Key;
		this.node2Name = node2Name;
		this.node2Type = node2Type;
		this.node2TypeCategory = node2TypeCategory;
		this.node2Code = node2Code;
		this.port2Key = port2Key;
		this.port1Name = port1Name;
		this.port2Name = port2Name;
	}

	public TransferredOspConnection(OspConnection ospConnection, String node1Name, String node1ObjectId,
			String site1ObjectId, PossibleNodeType node1Type, String node1TypeCategory, String node1Code,
			String port1Key, String port1Status, String node2Name, String node2ObjectId, String site2ObjectId,
			PossibleNodeType node2Type, String node2TypeCategory, String node2Code, String port2Key, String port2Status,
			NetStatus mainStatus, SubNetStatus secondaryStatus, String info, String changedBy, LocalDateTime changedDate,
			String bsw, String bswPair, String node1Model, String node2Model, String port1Name, String port2Name,
			String atbName, String atbLongitude, String atbLatitude, String atbSize, String ftp) {
		super();
		this.ospConnection = ospConnection;
		this.node1Name = node1Name;
		this.node1ObjectId = node1ObjectId;
		this.site1ObjectId = site1ObjectId;
		this.node1Type = node1Type;
		this.node1TypeCategory = node1TypeCategory;
		this.node1Code = node1Code;
		this.port1Key = port1Key;
		this.node2Name = node2Name;
		this.node2ObjectId = node2ObjectId;
		this.site2ObjectId = site2ObjectId;
		this.node2Type = node2Type;
		this.node2TypeCategory = node2TypeCategory;
		this.node2Code = node2Code;
		this.port2Key = port2Key;
		this.mainStatus = mainStatus;
		this.secondaryStatus = secondaryStatus;
		this.info = info;
		this.changedBy = changedBy;
		this.changedDate = changedDate;
		this.bsw = bsw;
		this.bswPair = bswPair;
		this.node1Model = node1Model;
		this.node2Model = node2Model;
		this.port1Name = port1Name;
		this.port2Name = port2Name;
		this.atbName = atbName;
		this.atbLongitude = atbLongitude;
		this.atbLatitude = atbLatitude;
		this.atbSize = atbSize;
		this.ftp = ftp;
		this.port1Status = port1Status;
		this.port2Status = port2Status;
	}

	

	public OspConnection getOspConnection() {
		return ospConnection;
	}

	public void setOspConnection(OspConnection ospConnection) {
		this.ospConnection = ospConnection;
	}

	public String getNode1Name() {
		return node1Name;
	}

	public void setNode1Name(String node1Name) {
		this.node1Name = node1Name;
	}

	public String getNode1TypeCategory() {
		return node1TypeCategory;
	}

	public void setNode1TypeCategory(String node1TypeCategory) {
		this.node1TypeCategory = node1TypeCategory;
	}

	public String getNode1Code() {
		return node1Code;
	}

	public void setNode1Code(String node1Code) {
		this.node1Code = node1Code;
	}

	public String getPort1Key() {
		return port1Key;
	}

	public void setPort1Key(String port1Key) {
		this.port1Key = port1Key;
	}

	public String getNode2Name() {
		return node2Name;
	}

	public void setNode2Name(String node2Name) {
		this.node2Name = node2Name;
	}

	public String getNode2TypeCategory() {
		return node2TypeCategory;
	}

	public void setNode2TypeCategory(String node2TypeCategory) {
		this.node2TypeCategory = node2TypeCategory;
	}

	public String getNode2Code() {
		return node2Code;
	}

	public void setNode2Code(String node2Code) {
		this.node2Code = node2Code;
	}

	public String getPort2Key() {
		return port2Key;
	}

	public void setPort2Key(String port2Key) {
		this.port2Key = port2Key;
	}

	public PossibleNodeType getNode1Type() {
		return node1Type;
	}

	public void setNode1Type(PossibleNodeType node1Type) {
		this.node1Type = node1Type;
	}

	public PossibleNodeType getNode2Type() {
		return node2Type;
	}

	public void setNode2Type(PossibleNodeType node2Type) {
		this.node2Type = node2Type;
	}

	public NetStatus getMainStatus() {
		return mainStatus;
	}

	public void setMainStatus(NetStatus mainStatus) {
		this.mainStatus = mainStatus;
	}

	public SubNetStatus getSecondaryStatus() {
		return secondaryStatus;
	}

	public void setSecondaryStatus(SubNetStatus secondaryStatus) {
		this.secondaryStatus = secondaryStatus;
	}

	public String getInfo() {
		return info;
	}

	public void setInfo(String info) {
		this.info = info;
	}

	public String getChangedBy() {
		return changedBy;
	}

	public void setChangedBy(String changedBy) {
		this.changedBy = changedBy;
	}

	public LocalDateTime getChangedDate() {
		return changedDate;
	}

	public void setChangeDate(LocalDateTime changedDate) {
		this.changedDate = changedDate;
	}

	public String getNode1ObjectId() {
		return node1ObjectId;
	}

	public void setNode1ObjectId(String node1ObjectId) {
		this.node1ObjectId = node1ObjectId;
	}

	public String getSite1ObjectId() {
		return site1ObjectId;
	}

	public void setSite1ObjectId(String site1ObjectId) {
		this.site1ObjectId = site1ObjectId;
	}

	public String getNode2ObjectId() {
		return node2ObjectId;
	}

	public void setNode2ObjectId(String node2ObjectId) {
		this.node2ObjectId = node2ObjectId;
	}

	public String getSite2ObjectId() {
		return site2ObjectId;
	}

	public void setSite2ObjectId(String site2ObjectId) {
		this.site2ObjectId = site2ObjectId;
	}

	public void setChangedDate(LocalDateTime changedDate) {
		this.changedDate = changedDate;
	}

	public String getBsw() {
		return bsw;
	}

	public String getBswPair() {
		return bswPair;
	}

	public void setBsw(String bsw) {
		this.bsw = bsw;
	}

	public void setBswPair(String bswPair) {
		this.bswPair = bswPair;
	}

	public String getNode1Model() {
		return node1Model;
	}

	public void setNode1Model(String node1Model) {
		this.node1Model = node1Model;
	}

	public String getNode2Model() {
		return node2Model;
	}

	public void setNode2Model(String node2Model) {
		this.node2Model = node2Model;
	}

	public String getNode1DisplayName() {
		return getNode1Code() != null && !getNode1Code().isEmpty() ? getNode1Code() : getNode1Name();
	}

	public String getNode2DisplayName() {
		return getNode2Code() != null && !getNode2Code().isEmpty() ? getNode2Code() : getNode2Name();
	}

	public String getPort1Name() {
		return port1Name;
	}

	public void setPort1Name(String port1Name) {
		this.port1Name = port1Name;
	}

	public String getPort2Name() {
		return port2Name;
	}

	public void setPort2Name(String port2Name) {
		this.port2Name = port2Name;
	}

	public String getAtbName() {
		return atbName;
	}

	public void setAtbName(String atbName) {
		this.atbName = atbName;
	}

	public String getAtbLongitude() {
		return atbLongitude;
	}

	public void setAtbLongitude(String atbLongitude) {
		this.atbLongitude = atbLongitude;
	}

	public String getAtbLatitude() {
		return atbLatitude;
	}

	public void setAtbLatitude(String atbLatitude) {
		this.atbLatitude = atbLatitude;
	}

	public String getAtbSize() {
		return atbSize;
	}

	public void setAtbSize(String atbSize) {
		this.atbSize = atbSize;
	}

	public String getFtp() {
		return ftp;
	}

	public void setFtp(String ftp) {
		this.ftp = ftp;
	}

	public String getPort1() {
		if (port1Name != null && !port1Name.trim().isEmpty())
			return port1Name;
		return port1Key;
	}

	public String getPort2() {
		if (port2Name != null && !port2Name.trim().isEmpty())
			return port2Name;
		return port2Key;
	}

	public String getPort1Status() {
		return port1Status;
	}

	public void setPort1Status(String port1Status) {
		this.port1Status = port1Status;
	}

	public String getPort2Status() {
		return port2Status;
	}

	public void setPort2Status(String port2Status) {
		this.port2Status = port2Status;
	}

}
