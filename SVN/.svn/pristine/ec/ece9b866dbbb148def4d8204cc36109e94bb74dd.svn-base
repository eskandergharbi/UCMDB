package com.nettom.ace.ucmdb.domain.model.dwdm;

import java.util.Date;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspJumperingEnums.OspJumperingSide;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspJumperingEnums.OspJumperingType;


/**
 * @author amallat
 * allows jumpering between NE Port-Distribution frame, NE Port-cable and Distribution frame-cable jumpering
 */
public class OspJumpering extends NepObject{

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	// Fields
	private String element1Id; //Distribution Frame id, CABLE id, NE id
	private OspJumperingType element1Type;// FiberDistributionFrame/CopperDistributionFrame , FOCable/CopperCable, IDU/MTAN/ONT/Optical Splitter,...etc.
	private String element1key;//Distribution Frame port key, Cable Core(strand, pair), NE port key or Caption
	private OspJumperingSide element1Side; // front/back
	
	private String element2Id;
	private OspJumperingType element2Type;
	private String element2key;
	private OspJumperingSide element2Side;
	
	private NetStatus netStatus;
	private SubNetStatus subNetStatus;
	private String info;
	private String changedBy;
	private Date changedDate;
	
	// Constructors
	/** Default Constructor */
	public OspJumpering()
	{
		super();
	}
	
	/** full Constructor */
	public OspJumpering(String element1Id, OspJumperingType element1Type, String element1key, OspJumperingSide element1Side,
			String element2Id, OspJumperingType element2Type, String element2key, OspJumperingSide element2Side) {
		super();
		this.element1Id = element1Id;
		this.element1Type = element1Type;
		this.element1key = element1key;
		this.element1Side = element1Side;
		this.element2Id = element2Id;
		this.element2Type = element2Type;
		this.element2key = element2key;
		this.element2Side = element2Side;
	}
	
	
	public OspJumpering(String element1Id, OspJumperingType element1Type, String element1key,
			OspJumperingSide element1Side, String element2Id, OspJumperingType element2Type, String element2key,
			OspJumperingSide element2Side, NetStatus netStatus, SubNetStatus subNetStatus, String info,
			String changedBy, Date changedDate) {
		super();
		this.element1Id = element1Id;
		this.element1Type = element1Type;
		this.element1key = element1key;
		this.element1Side = element1Side;
		this.element2Id = element2Id;
		this.element2Type = element2Type;
		this.element2key = element2key;
		this.element2Side = element2Side;
		this.netStatus = netStatus;
		this.subNetStatus = subNetStatus;
		this.info = info;
		this.changedBy = changedBy;
		this.changedDate = changedDate;
	}

	public NetStatus getNetStatus() {
		return netStatus;
	}

	public void setNetStatus(NetStatus netStatus) {
		this.netStatus = netStatus;
	}

	public SubNetStatus getSubNetStatus() {
		return subNetStatus;
	}

	public void setSubNetStatus(SubNetStatus subNetStatus) {
		this.subNetStatus = subNetStatus;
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

	public Date getChangedDate() {
		return changedDate;
	}

	public void setChangedDate(Date changedDate) {
		this.changedDate = changedDate;
	}

	public String getElement1Id() {
		return element1Id;
	}
	
	public void setElement1Id(String element1Id) {
		this.element1Id = element1Id;
	}
	
	public OspJumperingType getElement1Type() {
		return element1Type;
	}
	
	public void setElement1Type(OspJumperingType element1Type) {
		this.element1Type = element1Type;
	}
	
	public String getElement1key() {
		return element1key;
	}
	
	public void setElement1key(String element1key) {
		this.element1key = element1key;
	}
	
	public OspJumperingSide getElement1Side() {
		return element1Side;
	}
	
	public void setElement1Side(OspJumperingSide element1Side) {
		this.element1Side = element1Side;
	}
	
	public String getElement2Id() {
		return element2Id;
	}
	
	public void setElement2Id(String element2Id) {
		this.element2Id = element2Id;
	}
	
	public OspJumperingType getElement2Type() {
		return element2Type;
	}
	
	public void setElement2Type(OspJumperingType element2Type) {
		this.element2Type = element2Type;
	}
	
	public String getElement2key() {
		return element2key;
	}
	
	public void setElement2key(String element2key) {
		this.element2key = element2key;
	}
	
	public OspJumperingSide getElement2Side() {
		return element2Side;
	}
	
	public void setElement2Side(OspJumperingSide element2Side) {
		this.element2Side = element2Side;
	}
	
	
}
