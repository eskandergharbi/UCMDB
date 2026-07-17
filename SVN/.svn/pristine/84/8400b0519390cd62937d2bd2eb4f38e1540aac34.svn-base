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
@Table(name = "ERICSSONIDULOGICALSITEPARAM")
public class EricssonIduLogicalSiteParam extends Followed implements NptObject<EricssonIduLogicalSiteParam> {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String nodeId;
	private PossibleNodeType nodeType;

	private String lanBoard;// Board Key
	private String wanSlot;// Board Key

	private String lanPort;// port caption
	private Integer wanPort;

	private Integer switchPort1;
	private Integer switchPort2;

	private String description;
	private String versionId;

	private final TransientEricssonIdu transientEricssonIdu = new TransientEricssonIdu();

	/** default constructor */
	public EricssonIduLogicalSiteParam() {

	}

	/** minimal constructor */
	public EricssonIduLogicalSiteParam(String id) {
		this.id = id;
	}

	@Id
	@Column(name = "EricssonIduLogicalSiteParamId", nullable = false)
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

	@Column(name = "WanSlot")
	public String getWanSlot() {
		return wanSlot;
	}

	public void setWanSlot(String wanSlot) {
		this.wanSlot = wanSlot;
	}

	@Column(name = "LanPort")
	public String getLanPort() {
		return lanPort;
	}

	public void setLanPort(String lanPort) {
		this.lanPort = lanPort;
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

	@Column(name = "WanPort")
	public Integer getWanPort() {
		return wanPort;
	}

	public void setWanPort(Integer wanPort) {
		this.wanPort = wanPort;
	}

	@Column(name = "LanBoard")
	public String getLanBoard() {
		return lanBoard;
	}

	public void setLanBoard(String lanBoard) {
		this.lanBoard = lanBoard;
	}

	@Column(name = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	public EricssonIduLogicalSiteParam copy() {
		EricssonIduLogicalSiteParam ericssonIduLogicalSiteParam = new EricssonIduLogicalSiteParam();

		ericssonIduLogicalSiteParam.setId(getId());
		ericssonIduLogicalSiteParam.setNodeId(nodeId);
		ericssonIduLogicalSiteParam.setNodeType(getNodeType());
		ericssonIduLogicalSiteParam.setLanBoard(lanBoard);
		ericssonIduLogicalSiteParam.setNodeType(getNodeType());
		ericssonIduLogicalSiteParam.setNodeType(getNodeType());
		ericssonIduLogicalSiteParam.setWanSlot(wanSlot);
		ericssonIduLogicalSiteParam.setLanPort(lanPort);
		ericssonIduLogicalSiteParam.setWanPort(wanPort);
		ericssonIduLogicalSiteParam.setSwitchPort1(switchPort1);
		ericssonIduLogicalSiteParam.setSwitchPort2(switchPort2);
		ericssonIduLogicalSiteParam.setDescription(description);
		return ericssonIduLogicalSiteParam;
	}

	// ******************** Functions from Bean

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
	public EricssonIduLogicalSiteParam getNptView() {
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
	public String getWanSlotDisplay() {
		return transientEricssonIdu.getWanSlotDisplay();
	}

	public void setWanSlotDisplay(String wanSlotDisplay) {
		this.transientEricssonIdu.setWanSlotDisplay(wanSlotDisplay);
	}

	@Transient
	@XmlTransient
	public String getLanBoardDisplay() {
		return transientEricssonIdu.getLanBoardDisplay();
	}

	public void setLanBoardDisplay(String lanBoardDisplay) {
		this.transientEricssonIdu.setLanBoardDisplay(lanBoardDisplay);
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