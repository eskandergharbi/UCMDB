package com.nettom.ace.ucmdb.domain.model.network.ericsonidus;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlTransient;

import com.nettom.ace.ucmdb.domain.dto.TransientEricssonIdu;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "ERICSSONIDUINTERMEDIATELINK")
public class EricssonIduIntermediateLink extends Followed implements NptObject<EricssonIduIntermediateLink>{
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	private String nodeId;
	private PossibleNodeType nodeType;
	private String npuSlot;// Board Key
	private String etuSlot;// Board Key
	
	private Integer wanPort1;
	private Integer wanPort2;
	
	private Integer switchPort1;
	private Integer switchPort2;
	private String description;
	
	private final TransientEricssonIdu transientEricssonIdu = new TransientEricssonIdu();
	
	/** default constructor */
	public EricssonIduIntermediateLink() {
		
	}
	
	/** minimal constructor */
	public EricssonIduIntermediateLink(String id) {
		this.id = id;
	}
	
	@Id
	@Column(name = "EricssonIduIntermediateLinkID", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "NodeId")
	public String getNodeId() {
		return nodeId;
	}
	
	public void setNodeId(String nodeId) {
		this.nodeId = nodeId;
	}
	
	@Column(name = "nodeType")
	@Enumerated(EnumType.STRING)
	public PossibleNodeType getNodeType() {
		return nodeType;
	}
	
	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}
	
	@Column(name = "NpuSlot")
	public String getNpuSlot() {
		return npuSlot;
	}
	
	public void setNpuSlot(String npuSlot) {
		this.npuSlot = npuSlot;
	}
	
	@Column(name = "WanPort1")
	public Integer getWanPort1() {
		return wanPort1;
	}
	
	public void setWanPort1(Integer wanPort1) {
		this.wanPort1 = wanPort1;
	}
	
	@Column(name = "SwitchPort1")
	public Integer getSwitchPort1() {
		return switchPort1;
	}
	
	public void setSwitchPort1(Integer switchPort1) {
		this.switchPort1 = switchPort1;
	}
	
	@Column(name = "SwitchPort2")
	public Integer getSwitchPort2() {
		return switchPort2;
	}
	
	public void setSwitchPort2(Integer switchPort2) {
		this.switchPort2 = switchPort2;
	}
	
	@Column(name = "EtuSlot")
	public String getEtuSlot() {
		return etuSlot;
	}
	
	public void setEtuSlot(String etuSlot) {
		this.etuSlot = etuSlot;
	}
	
	@Column(name = "WanPort2")
	public Integer getWanPort2() {
		return wanPort2;
	}
	
	public void setWanPort2(Integer wanPort2) {
		this.wanPort2 = wanPort2;
	}
	
	@Column(name = "Description")
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}
	
	public EricssonIduIntermediateLink copy() {
		EricssonIduIntermediateLink ericssonIduIntermediateLink = new EricssonIduIntermediateLink();
		ericssonIduIntermediateLink.setId(getId());
		ericssonIduIntermediateLink.setNodeId(getNodeId());
		ericssonIduIntermediateLink.setNodeType(getNodeType());
		ericssonIduIntermediateLink.setNpuSlot(npuSlot);
		ericssonIduIntermediateLink.setNodeType(getNodeType());
		ericssonIduIntermediateLink.setNodeType(getNodeType());
		ericssonIduIntermediateLink.setEtuSlot(etuSlot);
		ericssonIduIntermediateLink.setWanPort1(wanPort1);
		ericssonIduIntermediateLink.setWanPort2(wanPort2);
		ericssonIduIntermediateLink.setSwitchPort1(switchPort1);
		ericssonIduIntermediateLink.setSwitchPort2(switchPort2);
		ericssonIduIntermediateLink.setDescription(description);
		return ericssonIduIntermediateLink;
	}
	
	//*****************Functions from Bean
	
	
	@Override
	@Transient
	public String getID_NPT() {
		return getId();
	}
	

	@Transient
	public String getName() {
		return null;
	}
	
	@Override
	@Transient
	public EricssonIduIntermediateLink getNptView() {
		return this;
	}
	
	
	@Transient
	@XmlTransient
	public String getNodeName() {
		return transientEricssonIdu.getNodeName();
	}
	
	public void setNodeName(String nodeName) {
		this.transientEricssonIdu.setNodeName(nodeName);
	}
	
	@Transient
	@XmlTransient
	public String getNpuSlotDisplay() {
		return transientEricssonIdu.getNpuSlotDisplay();
	}
	
	public void setNpuSlotDisplay(String npuSlotDisplay) {
		this.transientEricssonIdu.setNpuSlotDisplay(npuSlotDisplay);
	}
	
	@Transient
	@XmlTransient
	public String getEtuSlotDisplay() {
		return transientEricssonIdu.getEtuSlotDisplay();
	}
	
	public void setEtuSlotDisplay(String etuSlotDisplay) {
		this.transientEricssonIdu.setEtuSlotDisplay(etuSlotDisplay);
	}
	
	@Override
	public String toString() {
		return getName();
	}
	
	@Override
	public int compareTo(Object o) {
		
		return toString().compareTo(o.toString());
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
	
}