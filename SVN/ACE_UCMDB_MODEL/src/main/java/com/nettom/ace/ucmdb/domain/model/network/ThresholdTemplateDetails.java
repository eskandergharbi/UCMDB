package com.nettom.ace.ucmdb.domain.model.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.EquipmentModel;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;

@Entity(name = "THRESHOLDTEMPLATEDETAILS")
public class ThresholdTemplateDetails extends NepObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2072583961309491169L;
	

	private NodeInterfaceType interfaceType;
	
	private Double threshold = 80d;
	
	private EquipmentModel equipmentModel;
	private NetStatus netStatus;
	
	public ThresholdTemplateDetails() {
		
	}
	
	public ThresholdTemplateDetails(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "TEMPLATE_ID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name = "INTERFACETYPE")
	public NodeInterfaceType getInterfaceType() {
		return interfaceType;
	}
	
	@Column(name = "THRESHOLD")
	public Double getThreshold() {
		return threshold;
	}
	
	public void setInterfaceType(NodeInterfaceType interfaceType) {
		this.interfaceType = interfaceType;
	}
	
	public void setThreshold(Double threshold) {
		this.threshold = threshold;
	}
	
	@ManyToOne
	@JoinColumn(name = "NETSTATUS", nullable = false)
	public NetStatus getNetStatus() {
		return netStatus;
	}
	
	public void setNetStatus(NetStatus netStatus) {
		this.netStatus = netStatus;
	}
	
	@ManyToOne
	@JoinColumn(name = "EQUIPMENTMODEL", nullable = false)
	public EquipmentModel getEquipmentModel() {
		return equipmentModel;
	}
	
	public void setEquipmentModel(EquipmentModel equipmentModel) {
		this.equipmentModel = equipmentModel;
	}
	
	public String toString() {
		
		return interfaceType == null ? "All" :interfaceType.toString();
	}
	
	public void copy(ThresholdTemplateDetails client)
	{
		this.interfaceType = client.getInterfaceType();
		this.threshold = client.getThreshold();
	}
}
