package com.nettom.ace.ucmdb.domain.model.network;

import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.TrLinkIduBoardTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes;
import com.nettom.ace.ucmdb.domain.model.UserTypes.ManufacturerValue;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficNode;
import com.nettom.ace.ucmdb.domain.model.UserTypes.TrafficType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLinkType;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
@Entity
@Table(name = "TRAFFICUNIT")
public class TrafficUnit extends Followed implements NptObject<TrafficUnit> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public static enum TrafficUnitStatus {

		Operational("Operational"), UsedByEth("Converted To Ethernet"), Defected("Defective"), Reserved("Reserved");

		private String label;

		TrafficUnitStatus(String _label) {
			label = _label;
		}

		public String toLabel() {
			return label;
		}

		public static TrafficUnitStatus valueOf(int status) {
			switch (status) {
			case 0:
				return Operational;
			case 1:
				return UsedByEth;
			case 2:
				return Defected;
			case 3:
				return Reserved;
			default:
				return Operational;
			}
		}
	}

	public static final int OPERATIONAL = 0;
	public static final int CONVERTEDTOETH = 1;
	public static final int RESERVED = 2;
	public static final int DEFECTED = 3;

	// Fields
	private String versionId;

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	private String trafficName;
	private float capacity = 0;// Capacity in Mbps

	private String transmissionLinkId;

	private TrafficType trafficType;

	private String group;

	private TrafficNode trafficNode;
	private String nodeId = null;

	// E1 Traffic params
	private Integer operationalStatus = OPERATIONAL;// default value operational
	private long tributaryNumber = -1;
	private long duplicate = 1;
	private String ts0;
	private String ts1;
	private String ts2;
	private String ts3;
	private String ts4;
	private String ts5;
	private String ts6;
	private String ts7;
	private String ts8;
	private String ts9;
	private String ts10;
	private String ts11;
	private String ts12;
	private String ts13;
	private String ts14;
	private String ts15;
	private String ts16;
	private String ts17;
	private String ts18;
	private String ts19;
	private String ts20;
	private String ts21;
	private String ts22;
	private String ts23;
	private String ts24;
	private String ts25;
	private String ts26;
	private String ts27;
	private String ts28;
	private String ts29;
	private String ts30;
	private String ts31;

	private boolean insideMainPort = false;// used for SDH_PORT and LAN_PORT
	// Eth port
	private String sharedNodeId;
	private String sharedL1LinkId;
	private String l1LinkNID;

	private String inverseNodeId;
	private String tributaryDetails;

	// Constructors
	/** default constructor */
	public TrafficUnit() {
	}

	/** minimal constructor */
	public TrafficUnit(String id) {
		this.id = id;
	}

	// Property accessors

	@Id
	@Column(name = "TRAFFICID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "TributaryNumber")
	public Long getTributaryNumber() {
		return tributaryNumber;
	}

	public void setTributaryNumber(Long tributaryNumber) {
		this.tributaryNumber = tributaryNumber;
	}

	@Column(name = "TrafficName")
	public String getTrafficName() {
		return trafficName;
	}

	public void setTrafficName(String trafficName) {
		this.trafficName = trafficName;
	}

	@Column(name = "TS0")
	public String getTS0() {
		return ts0;
	}

	public void setTS0(String ts0) {
		this.ts0 = ts0;
	}

	@Column(name = "TS1")
	public String getTS1() {
		return ts1;
	}

	public void setTS1(String ts1) {
		this.ts1 = ts1;
	}

	@Column(name = "TS2")
	public String getTS2() {
		return ts2;
	}

	public void setTS2(String ts2) {
		this.ts2 = ts2;
	}

	@Column(name = "TS3")
	public String getTS3() {
		return ts3;
	}

	public void setTS3(String ts3) {
		this.ts3 = ts3;
	}

	@Column(name = "TS4")
	public String getTS4() {
		return ts4;
	}

	public void setTS4(String ts4) {
		this.ts4 = ts4;
	}

	@Column(name = "TS5")
	public String getTS5() {
		return ts5;
	}

	public void setTS5(String ts5) {
		this.ts5 = ts5;
	}

	@Column(name = "TS6")
	public String getTS6() {
		return ts6;
	}

	public void setTS6(String ts6) {
		this.ts6 = ts6;
	}

	@Column(name = "TS7")
	public String getTS7() {
		return ts7;
	}

	public void setTS7(String ts7) {
		this.ts7 = ts7;
	}

	@Column(name = "TS8")
	public String getTS8() {
		return ts8;
	}

	public void setTS8(String ts8) {
		this.ts8 = ts8;
	}

	@Column(name = "TS9")
	public String getTS9() {
		return ts9;
	}

	public void setTS9(String ts9) {
		this.ts9 = ts9;
	}

	@Column(name = "TS10")
	public String getTS10() {
		return ts10;
	}

	public void setTS10(String ts10) {
		this.ts10 = ts10;
	}

	@Column(name = "TS11")
	public String getTS11() {
		return ts11;
	}

	public void setTS11(String ts11) {
		this.ts11 = ts11;
	}

	@Column(name = "TS12")
	public String getTS12() {
		return ts12;
	}

	public void setTS12(String ts12) {
		this.ts12 = ts12;
	}

	@Column(name = "TS13")
	public String getTS13() {
		return ts13;
	}

	public void setTS13(String ts13) {
		this.ts13 = ts13;
	}

	@Column(name = "TS14")
	public String getTS14() {
		return ts14;
	}

	public void setTS14(String ts14) {
		this.ts14 = ts14;
	}

	@Column(name = "TS15")
	public String getTS15() {
		return ts15;
	}

	public void setTS15(String ts15) {
		this.ts15 = ts15;
	}

	@Column(name = "TS16")
	public String getTS16() {
		return ts16;
	}

	public void setTS16(String ts16) {
		this.ts16 = ts16;
	}

	@Column(name = "TS17")
	public String getTS17() {
		return ts17;
	}

	public void setTS17(String ts17) {
		this.ts17 = ts17;
	}

	@Column(name = "TS18")
	public String getTS18() {
		return ts18;
	}

	public void setTS18(String ts18) {
		this.ts18 = ts18;
	}

	@Column(name = "TS19")
	public String getTS19() {
		return ts19;
	}

	public void setTS19(String ts19) {
		this.ts19 = ts19;
	}

	@Column(name = "TS20")
	public String getTS20() {
		return ts20;
	}

	public void setTS20(String ts20) {
		this.ts20 = ts20;
	}

	@Column(name = "TS21")
	public String getTS21() {
		return ts21;
	}

	public void setTS21(String ts21) {
		this.ts21 = ts21;
	}

	@Column(name = "TS22")
	public String getTS22() {
		return ts22;
	}

	public void setTS22(String ts22) {
		this.ts22 = ts22;
	}

	@Column(name = "TS23")
	public String getTS23() {
		return ts23;
	}

	public void setTS23(String ts23) {
		this.ts23 = ts23;
	}

	@Column(name = "TS24")
	public String getTS24() {
		return ts24;
	}

	public void setTS24(String ts24) {
		this.ts24 = ts24;
	}

	@Column(name = "TS25")
	public String getTS25() {
		return ts25;
	}

	public void setTS25(String ts25) {
		this.ts25 = ts25;
	}

	@Column(name = "TS26")
	public String getTS26() {
		return ts26;
	}

	public void setTS26(String ts26) {
		this.ts26 = ts26;
	}

	@Column(name = "TS27")
	public String getTS27() {
		return ts27;
	}

	public void setTS27(String ts27) {
		this.ts27 = ts27;
	}

	@Column(name = "TS28")
	public String getTS28() {
		return ts28;
	}

	public void setTS28(String ts28) {
		this.ts28 = ts28;
	}

	@Column(name = "TS29")
	public String getTS29() {
		return ts29;
	}

	public void setTS29(String ts29) {
		this.ts29 = ts29;
	}

	@Column(name = "TS30")
	public String getTS30() {
		return ts30;
	}

	public void setTS30(String ts30) {
		this.ts30 = ts30;
	}

	@Column(name = "TS31")
	public String getTS31() {
		return ts31;
	}

	public void setTS31(String ts31) {
		this.ts31 = ts31;
	}

	@Column(name = "Capacity")
	public float getCapacity() {
		return capacity;
	}

	public void setCapacity(float capacity) {
		this.capacity = capacity;
	}

	@Column(name = "OperationalStatus")
	public Integer getOperationalStatus() {
		return operationalStatus;
	}

	public void setOperationalStatus(Integer operationalStatus) {
		this.operationalStatus = operationalStatus;
	}

	@Column(name = "TrLinkID")
	public String getTransmissionLinkId() {
		return transmissionLinkId;
	}

	public void setTransmissionLinkId(String transmissionLinkId) {
		this.transmissionLinkId = transmissionLinkId;
	}

	@Column(name = "TrafficType")
	public TrafficType getTrafficType() {
		return trafficType;
	}

	public void setTrafficType(TrafficType trafficType) {
		this.trafficType = trafficType;
	}

	@Column(name = "TrafficNode")
	public TrafficNode getTrafficNode() {
		return trafficNode;
	}

	public void setTrafficNode(TrafficNode trafficNode) {
		this.trafficNode = trafficNode;
	}

	@Column(name = "NodeId")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "InverseNodeId")
	public String getInverseNodeId() {
		return inverseNodeId;
	}

	public void setInverseNodeId(String inverseNodeId) {
		this.inverseNodeId = inverseNodeId;
	}

	@Column(name = "Duplicate")
	public long getDuplicate() {
		return duplicate;
	}

	public void setDuplicate(long duplicate) {
		this.duplicate = duplicate;
	}

	@Column(name = "TrafficGroup")
	public String getGroup() {
		return group != null ? group : "";
	}

	public void setGroup(String group) {
		this.group = group;
	}

	@Column(name = "InsideMainPort")
	public boolean isInsideMainPort() {
		return insideMainPort;
	}

	public void setInsideMainPort(boolean insideMainPort) {
		this.insideMainPort = insideMainPort;
	}

	public String[] timeSlots() {

		String[] slots = new String[32];
		slots[0] = ts0;
		slots[1] = ts1;
		slots[2] = ts2;
		slots[3] = ts3;
		slots[4] = ts4;
		slots[5] = ts5;
		slots[6] = ts6;
		slots[7] = ts7;
		slots[8] = ts8;
		slots[9] = ts9;
		slots[10] = ts10;
		slots[11] = ts11;
		slots[12] = ts12;
		slots[13] = ts13;
		slots[14] = ts14;
		slots[15] = ts15;
		slots[16] = ts16;
		slots[17] = ts17;
		slots[18] = ts18;
		slots[19] = ts19;
		slots[20] = ts20;
		slots[21] = ts21;
		slots[22] = ts22;
		slots[23] = ts23;
		slots[24] = ts24;
		slots[25] = ts25;
		slots[26] = ts26;
		slots[27] = ts27;
		slots[28] = ts28;
		slots[29] = ts29;
		slots[30] = ts30;
		slots[31] = ts31;
		return slots;
	}

	public void setTimeSlot(int slotNumber, String traffic) {

		switch (slotNumber) {

		case 0:
			ts0 = traffic;
			break;
		case 1:
			ts1 = traffic;
			break;
		case 2:
			ts2 = traffic;
			break;
		case 3:
			ts3 = traffic;
			break;
		case 4:
			ts4 = traffic;
			break;
		case 5:
			ts5 = traffic;
			break;
		case 6:
			ts6 = traffic;
			break;
		case 7:
			ts7 = traffic;
			break;
		case 8:
			ts8 = traffic;
			break;
		case 9:
			ts9 = traffic;
			break;
		case 10:
			ts10 = traffic;
			break;
		case 11:
			ts11 = traffic;
			break;
		case 12:
			ts12 = traffic;
			break;
		case 13:
			ts13 = traffic;
			break;
		case 14:
			ts14 = traffic;
			break;
		case 15:
			ts15 = traffic;
			break;
		case 16:
			ts16 = traffic;
			break;
		case 17:
			ts17 = traffic;
			break;
		case 18:
			ts18 = traffic;
			break;
		case 19:
			ts19 = traffic;
			break;
		case 20:
			ts20 = traffic;
			break;
		case 21:
			ts21 = traffic;
			break;
		case 22:
			ts22 = traffic;
			break;
		case 23:
			ts23 = traffic;
			break;
		case 24:
			ts24 = traffic;
			break;
		case 25:
			ts25 = traffic;
			break;
		case 26:
			ts26 = traffic;
			break;
		case 27:
			ts27 = traffic;
			break;
		case 28:
			ts28 = traffic;
			break;
		case 29:
			ts29 = traffic;
			break;
		case 30:
			ts30 = traffic;
			break;
		case 31:
			ts31 = traffic;
			break;

		}
	}

	public String timeSlot(int slotNumber) {

		switch (slotNumber) {

		case 0:
			return ts0;
		case 1:
			return ts1;
		case 2:
			return ts2;
		case 3:
			return ts3;
		case 4:
			return ts4;
		case 5:
			return ts5;
		case 6:
			return ts6;
		case 7:
			return ts7;
		case 8:
			return ts8;
		case 9:
			return ts9;
		case 10:
			return ts10;
		case 11:
			return ts11;
		case 12:
			return ts12;
		case 13:
			return ts13;
		case 14:
			return ts14;
		case 15:
			return ts15;
		case 16:
			return ts16;
		case 17:
			return ts17;
		case 18:
			return ts18;
		case 19:
			return ts19;
		case 20:
			return ts20;
		case 21:
			return ts21;
		case 22:
			return ts22;
		case 23:
			return ts23;
		case 24:
			return ts24;
		case 25:
			return ts25;
		case 26:
			return ts26;
		case 27:
			return ts27;
		case 28:
			return ts28;
		case 29:
			return ts29;
		case 30:
			return ts30;
		case 31:
			return ts31;
		default:
			return null;
		}
	}

	@Column(name = "SHAREDNODEID")
	@Lob
	public String getSharedNodeId() {
		return sharedNodeId;
	}

	public void setSharedNodeId(String sharedNodeId) {
		this.sharedNodeId = sharedNodeId;
	}

	@Column(name = "SHAREDL1LINKID")
	@Lob
	public String getSharedL1LinkId() {
		return sharedL1LinkId;
	}

	public void setSharedL1LinkId(String sharedL1LinkId) {
		this.sharedL1LinkId = sharedL1LinkId;
	}

	@Transient
	public Set<String> getSharedNodeList() {
		Set<String> sharedNodeList = new HashSet<String>();
		if (sharedNodeId != null) {
			String[] nodes = sharedNodeId.split(":");
			for (String id : nodes)
				if (id.length() > 0)
					sharedNodeList.add(id);
		}
		return sharedNodeList;
	}

	@Transient
	public Set<String> getSharedL1LinkList() {
		Set<String> sharedL1LinkList = new HashSet<String>();
		if (sharedL1LinkId != null) {
			String[] nodes = sharedL1LinkId.split(":");
			for (String id : nodes)
				if (id.length() > 0)
					sharedL1LinkList.add(id);
		}
		return sharedL1LinkList;
	}

	@Transient
	public String getL1LinkNID() {
		return l1LinkNID;
	}

	public void setL1LinkNID(String l1LinkNID) {
		this.l1LinkNID = l1LinkNID;
	}

	@Column(name = "TributaryDetails")
	public String getTributaryDetails() {
		return tributaryDetails;
	}

	public void setTributaryDetails(String tributaryDetails) {
		this.tributaryDetails = tributaryDetails;
	}

	// *********************** Functions from Bean

	public TrafficUnit copy() {
		TrafficUnit aTrafficUnitBean = (TrafficUnit) this.clone();
		aTrafficUnitBean.setVersionId(getVersionId());

		aTrafficUnitBean.setNodeId(getNodeId());
		return aTrafficUnitBean;
	}

	@Transient
	public float getCapacityMbps() {
		return getCapacity() / 1024;

	}

	@Transient
	public String getCapacityPCMchanOrKbpsToDisplay() {
		if (getTrafficType() == UserTypes.TrafficType.E1) {
			return getNbPcmChan() + " TS";
		}
		return getCapacity() + " Kbps";
	}

	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Transient
	public String getName() {
		return getTrafficName();
	}

	@Transient
	public int getNbPcmChan() {
		int count = 0;
		if (getTS0() != null)
			count++;
		if (getTS1() != null)
			count++;
		if (getTS2() != null)
			count++;
		if (getTS3() != null)
			count++;
		if (getTS4() != null)
			count++;
		if (getTS5() != null)
			count++;
		if (getTS6() != null)
			count++;
		if (getTS7() != null)
			count++;
		if (getTS8() != null)
			count++;
		if (getTS9() != null)
			count++;
		if (getTS10() != null)
			count++;
		if (getTS11() != null)
			count++;
		if (getTS12() != null)
			count++;
		if (getTS13() != null)
			count++;
		if (getTS14() != null)
			count++;
		if (getTS15() != null)
			count++;
		if (getTS16() != null)
			count++;
		if (getTS17() != null)
			count++;
		if (getTS18() != null)
			count++;
		if (getTS19() != null)
			count++;
		if (getTS20() != null)
			count++;
		if (getTS21() != null)
			count++;
		if (getTS22() != null)
			count++;
		if (getTS23() != null)
			count++;
		if (getTS24() != null)
			count++;
		if (getTS25() != null)
			count++;
		if (getTS26() != null)
			count++;
		if (getTS27() != null)
			count++;
		if (getTS28() != null)
			count++;
		if (getTS29() != null)
			count++;
		if (getTS30() != null)
			count++;
		if (getTS31() != null)
			count++;

		return count;

	}

	@Override
	@Transient
	public TrafficUnit getNptView() {
		return this;
	}

	@Transient
	public String getStatus() {
		return getOperationalStatus() == TrafficUnit.DEFECTED ? TrafficUnitStatus.Defected.toLabel()
				: getOperationalStatus() == TrafficUnit.RESERVED ? TrafficUnitStatus.Reserved.toLabel()
						: getOperationalStatus() == TrafficUnit.CONVERTEDTOETH ? TrafficUnitStatus.UsedByEth.toLabel()
								: TrafficUnitStatus.Operational.toLabel();
	}

	@Transient
	public String getTimeSlot(int slotNumber) {

		switch (slotNumber) {
		case 0:
			return getTS0();
		case 1:
			return getTS1();
		case 2:
			return getTS2();
		case 3:
			return getTS3();
		case 4:
			return getTS4();
		case 5:
			return getTS5();
		case 6:
			return getTS6();
		case 7:
			return getTS7();
		case 8:
			return getTS8();
		case 9:
			return getTS9();
		case 10:
			return getTS10();
		case 11:
			return getTS11();
		case 12:
			return getTS12();
		case 13:
			return getTS13();
		case 14:
			return getTS14();
		case 15:
			return getTS15();
		case 16:
			return getTS16();
		case 17:
			return getTS17();
		case 18:
			return getTS18();
		case 19:
			return getTS19();
		case 20:
			return getTS20();
		case 21:
			return getTS21();
		case 22:
			return getTS22();
		case 23:
			return getTS23();
		case 24:
			return getTS24();
		case 25:
			return getTS25();
		case 26:
			return getTS26();
		case 27:
			return getTS27();
		case 28:
			return getTS28();
		case 29:
			return getTS29();
		case 30:
			return getTS30();
		case 31:
			return getTS31();
		}

		return null;
	}

	@Transient
	public boolean isDefected() {

		if (getTrafficType() == UserTypes.TrafficType.E1)
			if (TrafficUnitStatus.Defected.toLabel().compareTo(getStatus()) == 0)
				return true;
		return false;
	}

	@Transient
	public boolean isReserved() {

		if (getTrafficType() == UserTypes.TrafficType.E1)
			if (TrafficUnitStatus.Reserved.toLabel().compareTo(getStatus()) == 0)
				return true;

		return false;
	}

	@Transient
	public boolean isUsedByEthernet() {

		if (getTrafficType() == UserTypes.TrafficType.E1)
			if (TrafficUnitStatus.UsedByEth.toLabel().compareTo(getStatus()) == 0)
				return true;
		return false;
	}

	@Transient
	public TrafficUnitStatus getOperationalStatusEnum() {
		return TrafficUnitStatus.valueOf(getOperationalStatus());
	}

	@Override
	public String toString() {
		return getName();
	}

	@Override
	public int compareTo(Object o) {
		return toString().compareTo(o.toString());
	}

	/**
	 * @param klmTributary
	 * @param trLink
	 * @return sequence trib 111 --> 1 112 --> 2 ....
	 */
	public static int getRealTributary(int klmTributary) {

		int a, b, c, n, realTrib;

		n = klmTributary % 1000;
		String temTrib = Long.toString(n);

		a = Integer.parseInt(temTrib.substring(0, 1));
		b = Integer.parseInt(temTrib.substring(1, 2));
		c = Integer.parseInt(temTrib.substring(2, 3));
		realTrib = 21 * (a - 1) + 3 * (b - 1) + c;

		return realTrib;

	}

	/**
	 * @param trib (0-63)
	 * @return correspondent SDH Trib
	 * @author habdine example : 1 --> 111 2 --> 112 3 --> 113 4 --> 121
	 */
	public static long getStm1Trib(long trib) {
		if (trib == 0)
			return -1;

		long a, b, c, n;

		n = trib;

		if ((n % 21) == 0)
			a = n / 21;
		else
			a = n / 21 + 1;

		n = trib - (a - 1) * 21;
		if ((n % 3) == 0)
			b = n / 3;
		else
			b = n / 3 + 1;

		c = trib - (a - 1) * 21 - (b - 1) * 3;

		n = a * 100 + b * 10 + c;

		return n;
	}

	/**
	 * @param trib
	 * @return correspondent SDH Trib
	 * @author habdine example : 1 --> 1111 2 --> 1112 3 --> 1113 4 --> 1121 64 -->
	 *         2111
	 */
	public static long getStmMoreThan1Trib(long trib) {

		long a, m;

		if ((trib % 63) == 0) {
			a = 63;
			m = trib / 63;
		} else {
			a = trib % 63;
			m = (trib / 63) + 1;
		}

		a = getStm1Trib(a);
		return (1000 * m + a);

	}

	private static boolean isEricsson(TelecomNodeBean<?> node) {
		return isEricsson(node.getManufacturer());
	}
	
	private static boolean isEricsson(ManufacturerValue manufacturer) {
		if (manufacturer != null && ManufacturerValue.Ericsson.equals(manufacturer)) {
			return true;
		}
		return false;
	}

	private static boolean isHuawei(TelecomNodeBean<?> node) {
		return isHuawei(node.getManufacturer());
	}
	
	private static boolean isHuawei(ManufacturerValue manufacturer) {
		if (manufacturer != null && ManufacturerValue.Huawei.equals(manufacturer)) {
			return true;
		}
		return false;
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
	
	/**
	 * example : 1 --> 111 or 1111 2 --> 112 or 1112 3 --> 113 4 --> 121
	 * 
	 * @param trLink
	 * @param trib
	 * @return
	 */
	public static String getKLMTributary(InvTransmissionLink trLink, InvTransmissionLinkType linkType ,long trib) {
		int tributary;
		if(trLink == null)
			tributary = (int) trib;
		if(linkType.isStm1Link())
			tributary = (int) getStm1Trib(trib);
		else if(linkType.isStmMoreThan1Link())
			tributary = (int) getStmMoreThan1Trib(trib);
		else
			tributary = (int) trib;
		return getRealTribRepresentation(tributary, trLink, linkType);
	}
	
	
	public static String getRealTribRepresentation(int tributary, InvTransmissionLink trLink, InvTransmissionLinkType linkType) {
		if(tributary == -1  || tributary == 0)
			return "-1";
		long a, b, c, m = 1, n, realTrib;
		
		if(trLink != null)
		{
			if(linkType.isSdhLink())
			{
				n = tributary % 1000;
				String temTrib = Long.toString(n);
				
				a = Integer.parseInt(temTrib.substring(0, 1));
				b = Integer.parseInt(temTrib.substring(1, 2));
				c = Integer.parseInt(temTrib.substring(2, 3));
				realTrib = 21 * (a - 1) + 3 * (b - 1) + c;
				
				if(linkType.isStmMoreThan1Link())
					m = tributary / 1000;
				
				return getTribCaption(String.valueOf(m + ":" + realTrib), trLink, linkType);
			}
			else
			{
				realTrib = tributary;
				return getTribCaption(String.valueOf(tributary), trLink, linkType);
			}
		}
		return String.valueOf(tributary);
	}
	
	/**
	 * @param tributary
	 *            : if pdh -> nb ex: 1, if sdh -> vc4:vc12 or vc4:vc3 ex: 2:3
	 * @param trLink
	 * @return if pdh -> ex: 1 -> 1.1.1, if sdh -> MLK of vc4, default same as param
	 */
	public static String getTribCaption(String tributary, InvTransmissionLink trLink, InvTransmissionLinkType linkType) {
		if(tributary == null || tributary.isEmpty() || trLink == null)
			return tributary;
		if((isEricsson(ManufacturerValue.valueOfManufacturer(trLink.getNode1manufacturer())) && trLink.getNode1Type().equals(PossibleNodeType.IDU.toString()) && isMMU2C(trLink.getBoard1Type()))
		        || (isEricsson(ManufacturerValue.valueOfManufacturer(trLink.getNode2manufacturer())) && trLink.getNode2Type().equals(PossibleNodeType.IDU.toString()) && isMMU2C(trLink.getBoard2Type())))
		{
			return TributaryMapping.getTribCaptionForMMU2C(String.valueOf(tributary));
		}
		Pattern pattern = Pattern.compile("([0-9]+):([0-9]+)");
		Matcher matcher = pattern.matcher(tributary);
		if(linkType.isSdhLink() && matcher.matches())
		{
			String vc4 = matcher.group(1) != null ? matcher.group(1) : "";
			if(linkType.isStm1Link())
				vc4 = "";
			if(isEricsson(ManufacturerValue.valueOfManufacturer(trLink.getNode1manufacturer())) || isEricsson(ManufacturerValue.valueOfManufacturer(trLink.getNode2manufacturer())))
			{
				return vc4 + TributaryMapping.getKlmFromVc12(String.valueOf(matcher.group(2)));
			}
			if((isHuawei(ManufacturerValue.valueOfManufacturer(trLink.getNode1manufacturer())) && trLink.getNode1Type().equals(PossibleNodeType.IDU.toString()) && trLink.getNodeInterface1Type().isStmType())
			        || (isHuawei(ManufacturerValue.valueOfManufacturer(trLink.getNode2manufacturer())) && trLink.getNode2Type().equals(PossibleNodeType.IDU.toString()) && trLink.getNodeInterface2Type().isStmType()))
			{
				return vc4 + TributaryMapping.getMlkFromVc12(String.valueOf(matcher.group(2)));
			}
			return vc4 + TributaryMapping.getKlmFromVc12(String.valueOf(matcher.group(2))).replace(".", "");
		}
		return tributary;
	}
	
	public static boolean isMMU2C(String boardType) {
		
		if(boardType != null)
		{
			if(boardType.equalsIgnoreCase(TrLinkIduBoardTypes.MMU2C.toString()) || boardType.equalsIgnoreCase(TrLinkIduBoardTypes.MMU2C_4_34.toString())
			        || boardType.equalsIgnoreCase(TrLinkIduBoardTypes.MMU2C_4_64.toString()))
				return true;
		}
		
		return false;
	}
}