package com.nettom.ace.ucmdb.domain.model.view.network;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeCableType;

public class InvCable extends Followed {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7039790364582682544L;

	protected String name;
	protected String operator;
	protected String workOrder;
	protected PossibleNodeType nodeType;
	protected String ospPathwayId;
	protected String ospPathwayName;
	protected Integer innerDuct;
	protected String netStatusName;
	protected String versionId;
	protected String typeId;
	protected String typeName;
	private LocalDateTime installDate;
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public String getWorkOrder() {
		return workOrder;
	}

	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}

	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Column(name = "OSPPATHWAYID")
	public String getOspPathwayId() {
		return ospPathwayId;
	}

	public void setOspPathwayId(String ospPathwayId) {
		this.ospPathwayId = ospPathwayId;
	}

	@Column(name = "OSPPATHWAY_NAME")
	public String getOspPathwayName() {
		return ospPathwayName;
	}

	public void setOspPathwayName(String ospPathwayName) {
		this.ospPathwayName = ospPathwayName;
	}

	@Column(name = "INNERDUCTINDEX")
	public Integer getInnerDuct() {
		return innerDuct;
	}

	public void setInnerDuct(Integer innerDuct) {
		this.innerDuct = innerDuct;
	}

	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public String getNetStatusName() {
		return netStatusName;
	}

	public void setNetStatusName(String netStatusName) {
		this.netStatusName = netStatusName;
	}

	public String getTypeId() {
		return typeId;
	}

	public void setTypeId(String typeId) {
		this.typeId = typeId;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public LocalDateTime getInstallDate() {
		return installDate;
	}

	public void setInstallDate(LocalDateTime installDate) {
		this.installDate = installDate;
	}

	@Transient
	public NetStatus getInvNetStatus() {
		NetStatus netStatus = new NetStatus();
		netStatus.setId(getNetStatus());
		netStatus.setName(getNetStatusName());
		return netStatus;
	}

	public void setInvNetStatus(NetStatus netStatus) {
		if (netStatus != null) {
			setNetStatus(netStatus.getId());
			setNetStatusName(netStatus.getName());
		}
	}

	@Transient
	public NodeCableType getType() {
		NodeCableType type = new NodeCableType();
		type.setId(getTypeId());
		type.setName(getTypeName());
		return type;
	}

	public void setType(NodeCableType type) {
		if (type != null) {
			setTypeId(type.getId());
			setTypeName(type.getName());
		}
	}

	@Transient
	public Set<InvOspPathway> getOspPathWays() {
	    if (ospPathwayId == null || ospPathwayId.isEmpty()) {
	        return new HashSet<>();
	    }

	    String[] ids = ospPathwayId.split(",");
	    String[] names = ospPathwayName != null ? ospPathwayName.split(",") : new String[ids.length];

	    Set<InvOspPathway> pathways = new HashSet<>();
	    for (int i = 0; i < ids.length; i++) {
	        String id = ids[i].trim();
	        if (!id.isEmpty()) {
	            InvOspPathway p = new InvOspPathway();
	            p.setId(id);
	            if (i < names.length) {
	                p.setName(names[i].trim());
	            }
	            pathways.add(p);
	        }
	    }
	    return pathways;
	}

	public void setOspPathways(Set<InvOspPathway> ospPathWays) {
	    if (ospPathWays == null || ospPathWays.isEmpty()) {
	        setOspPathwayId("");
	        setOspPathwayName("");
	        return;
	    }

	    setOspPathwayId(
	        ospPathWays.stream()
	            .map(InvOspPathway::getId)
	            .filter(id -> id != null && !id.isEmpty())
	            .collect(Collectors.joining(","))
	    );

	    setOspPathwayName(
	        ospPathWays.stream()
	            .map(InvOspPathway::getName)
	            .filter(name -> name != null && !name.isEmpty())
	            .collect(Collectors.joining(","))
	    );
	}


	public List<String> getOspPathwayIds() {
		if (ospPathwayId != null)
			return Arrays.asList(ospPathwayId.split(","));
		else
			return new ArrayList<String>();
	}
}
