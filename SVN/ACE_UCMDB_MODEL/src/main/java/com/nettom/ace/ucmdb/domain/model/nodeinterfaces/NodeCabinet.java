package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import java.time.LocalDateTime;
import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.equipmentmodel.nodeinstance.INodeCabinet;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.IElementWithName;
import com.nettom.ace.ucmdb.domain.model.network.TelecomNodeBean;
import com.nettom.ace.ucmdb.domain.model.network.XmlSerialNumberAdapter;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.CartRidgeBean;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.ShelfBean;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.TransientCabinet;

@Entity
@Table(name = "NODECABINET")
public class NodeCabinet extends NepObject
		implements NptObject<NodeCabinet>, IElementWithAdditionalInfo, IElementWithName, INodeCabinet {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	private final TransientCabinet transientCabinet = new TransientCabinet();
	public static enum PossibleCabinetTypes {

		Rack(0), _1830_PSS_32(1), ZXG10(2), OSN8800T32(3), OSN8800T64(4), RNAC(5), APM30(6), OMB(7), OSN8800T16(8),
		OSN8800(9);

		@SuppressWarnings("unused")
		private int value;

		PossibleCabinetTypes(int value) {
			this.value = value;
		}

		public String toString() {
			switch (this) {
			case Rack:
				return "Rack";
			case _1830_PSS_32:
				return "1830-PSS-32";
			case ZXG10:
				return "ZXG10";
			case OSN8800T32:
				return "OSN8800T32";
			case OSN8800T64:
				return "OSN8800T64";
			case RNAC:
				return "RNAC";
			case APM30:
				return "APM30";
			case OMB:
				return "OMB";
			case OSN8800T16:
				return "OSN8800T16";
			case OSN8800:
				return "OSN8800";
			default:
				return "Rack";
			}
		}
	};

	public static final String CABINET = "Cabinet";
	public static final String RACK = "Rack";

	private Integer cabinetIndex;
	private String cabinetType;
	private String versionId;
	private String model;
	private String partNumber;
	private String serialNumber;
	private String description;
	private LocalDateTime manufacturingDate;
	private String manufacturerName;
	private String powerConsumption;
	private Integer issueNumber;
	private String additionalInformation;
	private String dimensionsAndWeight; // (HxWxD) in cm, Weight in Kg
	private String nodeId;
	private String nodeType;

	private InvNode telNode;
	private Map<String, ShelfBean> nodeShelfs;

	public NodeCabinet() {
		super();
	}

	public NodeCabinet(String id) {
		super();
		this.id = id;
	}

	public NodeCabinet(InvNode node, int cabinetIndex, String cabinetType) {
		init(node, cabinetIndex, cabinetType);
	}

	public NodeCabinet init(InvNode node, int cabinetIndex, String cabinetType) {
		
		this.cabinetIndex = cabinetIndex;
		this.cabinetType = cabinetType;

		setCabinetIndex(cabinetIndex);
		setCabinetType(cabinetType);
		if (node != null) {
			setNodeType(node.getNodeType().toString());
			setNodeId(node.getId());
		}
		return this;
	}

	public NodeCabinet copyFrom(NodeCabinet nodeCabinet, boolean copyTransient) {
		this.id = nodeCabinet.id;
		this.cabinetIndex = nodeCabinet.cabinetIndex;
		this.cabinetType = nodeCabinet.cabinetType;
		this.versionId = nodeCabinet.versionId;
		this.model = nodeCabinet.model;
		this.partNumber = nodeCabinet.partNumber;
		this.serialNumber = nodeCabinet.serialNumber;
		this.description = nodeCabinet.description;
		this.manufacturingDate = nodeCabinet.manufacturingDate;
		this.manufacturerName = nodeCabinet.manufacturerName;
		this.powerConsumption = nodeCabinet.powerConsumption;
		this.issueNumber = nodeCabinet.issueNumber;
		this.additionalInformation = nodeCabinet.additionalInformation;
		this.dimensionsAndWeight = nodeCabinet.dimensionsAndWeight;
		this.nodeId = nodeCabinet.nodeId;
		this.nodeType = nodeCabinet.nodeType;

		return this;
	}

	public NodeCabinet copy() {
		NodeCabinet nodeCabinet = new NodeCabinet().copyFrom(this, false).init(null, this.getCabinetIndex(),
				this.getCabinetType());

		return nodeCabinet;
	}

	@Id
	@Column(name = "cabinetid", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "cabinetindex")
	public Integer getCabinetIndex() {
		return cabinetIndex != null ? cabinetIndex : 0;
	}

	public void setCabinetIndex(Integer cabinetIndex) {
		this.cabinetIndex = cabinetIndex;
	}

	@Column(name = "cabinettype", nullable = false)
	@XmlIDREF
	public String getCabinetType() {
		return cabinetType;
	}

	public void setCabinetType(String cabinetType) {
		this.cabinetType = cabinetType;
	}

	@Column(name = "versionid")
	public String getVersionId() {
		return versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "manufacturingdate")
	public LocalDateTime getManufacturingDate() {
		return manufacturingDate;
	}

	public void setManufacturingDate(LocalDateTime manufacturingDate) {
		this.manufacturingDate = manufacturingDate;
	}

	@Column(name = "issuenumber")
	public Integer getIssueNumber() {
		return issueNumber;
	}

	public void setIssueNumber(Integer issueNumber) {
		this.issueNumber = issueNumber;
	}

	@Column(name = "model")
	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	@Column(name = "partNumber")
	public String getPartNumber() {
		return partNumber;
	}

	public void setPartNumber(String partNumber) {
		this.partNumber = partNumber;
	}

	@Column(name = "serialNumber")
	@XmlJavaTypeAdapter(XmlSerialNumberAdapter.class)
	public String getSerialNumber() {
		return serialNumber;
	}

	public void setSerialNumber(String serialNumber) {
		this.serialNumber = serialNumber;
	}

	@Column(name = "description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "powerConsumption")
	public String getPowerConsumption() {
		return powerConsumption;
	}

	public void setPowerConsumption(String powerConsumption) {
		this.powerConsumption = powerConsumption;
	}

	@Column(name = "additionalInformation")
	public String getAdditionalInformation() {
		return additionalInformation;
	}

	public void setAdditionalInformation(String additionalInformation) {
		this.additionalInformation = additionalInformation;
	}

	@Column(name = "dimensionsAndWeight")
	public String getDimensionsAndWeight() {
		return dimensionsAndWeight;
	}

	public void setDimensionsAndWeight(String dimensionsAndWeight) {
		this.dimensionsAndWeight = dimensionsAndWeight;
	}

	@Column(name = "manufacturername")
	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	@Column(name = "nodeid")
	public String getNodeId() {
		return nodeId;
	}

	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}

	@Column(name = "nodetype")
	public String getNodeType() {
		return nodeType;
	}

	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	@Transient
	@Override
	public String getElementName() {
		return getDescription();
	}

	@Override
	@XmlTransient
	@Transient
	public String getElementId() {
		return getId();
	}

	// ******************* Function from Bean

	@Transient
	public String getKey() {
		return cabinetIndex + "";
	}

	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}

	@Override
	@Transient
	public NodeCabinet getNptView() {
		return this;
	}

	@Override
	public String toString() {
		return getNptName();
	}

	@Override
	@Transient
	public String getEntryName() {
		return getNptName();
	}

	@Override
	@Transient
	public String getNptName() {
		return getDescription();
	}

	@Override
	public int compareTo(Object o) {
		if (o instanceof NodeCabinet) {
			Integer oIndex = ((NodeCabinet) o).getCabinetIndex();
			Integer thisIndex = this.getCabinetIndex();
			return thisIndex.compareTo(oIndex);
		} else {
			return toString().compareTo(o.toString());
		}
	}

	@Transient
	@XmlTransient
	public String getName() {
		return getNptName();
	}

	public void setName(String description) {
		setDescription(description);
	}

	@Transient
	public String getElementAdditionalInfoKey(TelecomNodeBean<?> node) {
		return node.getObjectId() + "/c" + getCabinetIndex();
	}
 

	@Transient
	@XmlTransient
	public InvNode getNode() {
		return telNode;
	}

	public void setNode(InvNode node) {
		this.telNode = node;
	}

	@Transient
	public String getTypeCategory() {
		return getNode().getTypeCategory();
	}

	@Transient
	public String getQualifiedName() {
		if (getCabinetType() != null && getNode() != null && getNode().getName() != null
				&& getNode().getNodeType() != null) {
			return "Cabinet " + getCabinetType() + " C" + getCabinetIndex() + " at " + getNode().getNodeType() + " "
					+ getNode().getName();
		}
		return "";
	}
	
//	@Override
//	@Transient
//	public Map<String, ShelfBean> getNodeShelfs() {
//		return nodeShelfs;
//	}

	@Transient
	public Map<String, CartRidgeBean> getCartRidgeBeanMap() {
 		return null;
	}
	
	@Transient
	@XmlTransient
	public Map<String, ShelfBean> getShelfBeanMap() {
		return transientCabinet.getShelfBeanMap();
	}
}
