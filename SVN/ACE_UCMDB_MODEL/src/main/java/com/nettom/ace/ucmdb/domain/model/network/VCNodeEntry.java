package com.nettom.ace.ucmdb.domain.model.network;

import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.network.TrafficUnit.TrafficUnitStatus;

public class VCNodeEntry {

//	private static final Log log = LogFactory.getLog(VCNodeEntry.class);
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public static final String STM1_PREFIX = "STM-1 ";
	public static final String VC4_PREFIX = "VC4 ";
	public static final String TUG_PREFIX = "TUG-3 ";
	public static final String VC3_PREFIX = "VC3 ";
	public static final String VC12_PREFIX = "VC12 ";
	
	
	public enum VcType {
		VC4, VC3, VC12
	};
	
	private int index;
	private int level;
	private String name;
	private String traffic;
	private String trLinkId;
	
	private VcType vcType;
	private Integer vc4;
	private Integer vc3;
	private Integer vc12;
	private Set<String> infos;
	private TrafficUnitStatus status = TrafficUnitStatus.Operational;
	
	@Deprecated
	public VCNodeEntry(int index, int level, String name, String traffic, String trLinkID) {
		super();
		this.index = index;
		this.level = level;
		this.name = name;
		this.traffic = traffic;
		this.trLinkId = trLinkID;
	}
	
	public VCNodeEntry(int index, int level, String name, String traffic, String trLinkID, int status) {
		super();
		this.index = index;
		this.level = level;
		this.name = name;
		this.traffic = traffic;
		this.trLinkId = trLinkID;
		this.status = TrafficUnitStatus.valueOf(status);
	}
	
	public VCNodeEntry(int index, int level, String name, String traffic, String trLinkID, TrafficUnitStatus status) {
		super();
		this.index = index;
		this.level = level;
		this.name = name;
		this.traffic = traffic;
		this.trLinkId = trLinkID;
		this.status = status;
	}
	
	@Deprecated
	public VCNodeEntry(String trafficName, VcType vcType, Integer vc4, Integer vc3, Integer vc12) {
		super();
		this.traffic = trafficName;
		this.vcType = vcType;
		this.vc4 = vc4;
		this.vc3 = vc3;
		this.vc12 = vc12;
	}
	
	public int getIndex() {
		return index;
	}
	
	public void setIndex(int index) {
		this.index = index;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public String getTraffic() {
		return traffic;
	}
	
	public void setTraffic(String traffic) {
		this.traffic = traffic;
	}
	
	public int getLevel() {
		return level;
	}
	
	public void setLevel(int level) {
		this.level = level;
	}
	
	public String getTrLinkId() {
		return trLinkId;
	}
	
	public void setTrLinkId(String trLinkId) {
		this.trLinkId = trLinkId;
	}
	

	public VcType getVcType() {
		return vcType;
	}
	
	public void setVcType(VcType vcType) {
		this.vcType = vcType;
	}
	
	public Integer getVc4() {
		return vc4;
	}
	
	public void setVc4(Integer vc4) {
		this.vc4 = vc4;
	}
	
	public Integer getVc3() {
		return vc3;
	}
	
	public void setVc3(Integer vc3) {
		this.vc3 = vc3;
	}
	
	public Integer getVc12() {
		return vc12;
	}
	
	public void setVc12(Integer vc12) {
		this.vc12 = vc12;
	}
	
	public Set<String> getInfos() {
		return infos;
	}
	
	public void setInfos(Set<String> infos) {
		this.infos = infos;
	}
	
	public int getStatusId() {
		return(status == TrafficUnitStatus.Operational ? 0 : (status == TrafficUnitStatus.UsedByEth ? 1 : (status == TrafficUnitStatus.Reserved ? 2 : 3)));
	}
	
	public TrafficUnitStatus getStatus() {
		return status;
	}
	
	public void setStatus(TrafficUnitStatus newStatus) {
		this.status = newStatus;
	}

}
