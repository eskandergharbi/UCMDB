package com.nettom.ace.ucmdb.domain.model.view.network;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.mobinets.nep.client.enums.PropertyUI;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection;

@Entity
@Table(name = "UCMDB_LAMBDAROUTE_VW")
public class InvLambdaRouteHop extends NepObject{
	
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6092369401004323653L;
	
	private String versionId;
	private String lambdaRouteId;
	private String name;
	private String lambda;
	private String lambdaMode;
	private Float frequency;
	private Integer indexOnRoute;
	private String node1;
	private String node2;
	private String nodeInterface1;
	private String nodeInterface2;
 	private Boolean isHopDefected;
	private LambdaDirection lambdaDirection;
	private String startLineInterface;
	private String endLineInterface;
	private String startSiteName;
	private String endSiteName;
	private String linkId;
	private String linkName;
	private Integer slot1;
	private Integer slot2;
	private String board1;
	private String board2;
	
	@Id
	@Column(name = "ID")
	@Override
	public String getId() {
		return super.getId();
	}
	
	@Override
	public void setId(String id) {
		super.setId(id);
	}

	@PropertyUI(displayName = "Frequency (THz)", order = 0)
	@Column(name = "FREQUENCY")
	public Float getFrequency() {
		return frequency;
	}

	public void setFrequency(Float frequency) {
		this.frequency = frequency;
	}

	@PropertyUI(displayName = "Name", order = 1)
	@Column(name = "NAME")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	@PropertyUI(displayName = "Lambda", order = 2)
	@Column(name = "LAMBDA")
	public String getLambda() {
		return lambda;
	}

	public void setLambda(String lambda) {
		this.lambda = lambda;
	}

	@PropertyUI(displayName = "Node 1", order = 3)
	@Column(name = "NODE_1_NAME")
	public String getNode1() {
		return node1;
	}

	public void setNode1(String node1) {
		this.node1 = node1;
	}

	@PropertyUI(displayName = "Node 2", order = 4)
	@Column(name = "NODE_2_NAME")
	public String getNode2() {
		return node2;
	}

	public void setNode2(String node2) {
		this.node2 = node2;
	}
	
	
	@PropertyUI(displayName = "Node Interface 1", order = 6)
	@Column(name = "NODEINTERFACE1")
	public String getNodeInterface1() {
		return nodeInterface1;
	}

	public void setNodeInterface1(String nodeInterface1) {
		this.nodeInterface1 = nodeInterface1;
	}

	@PropertyUI(displayName = "Node Interface 2", order = 7)
	@Column(name = "NODEINTERFACE2")
	public String getNodeInterface2() {
		return nodeInterface2;
	}

	public void setNodeInterface2(String nodeInterface2) {
		this.nodeInterface2 = nodeInterface2;
	}

	@PropertyUI(displayName = "Hop Defected", order = 8)
	@Column(name = "ISHOPDEFECTED")
	public Boolean getIsHopDefected() {
		return isHopDefected;
	}

	public void setIsHopDefected(Boolean isHopDefected) {
		this.isHopDefected = isHopDefected;
	}

	@PropertyUI(displayName = "Direction", order = 9)
	@Column(name = "LAMBDADIRECTION")
	public LambdaDirection getLambdaDirection() {
		return lambdaDirection;
	}

	public void setLambdaDirection(LambdaDirection lambdaDirection) {
		this.lambdaDirection = lambdaDirection;
	}
	
	@Column(name = "VERSIONID")
	public String getVersionId() {
		return versionId;
	}
	
	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}
	
	
	@Column(name = "LAMBDAMODE")
	public String getLambdaMode() {
		return lambdaMode;
	}

	public void setLambdaMode(String lambdaMode) {
		this.lambdaMode = lambdaMode;
	}
	
	@Column(name = "INDEXONROUTE")
	public Integer getIndexOnRoute() {
		return indexOnRoute;
	}

	public void setIndexOnRoute(Integer indexOnRoute) {
		this.indexOnRoute = indexOnRoute;
	}

	@Column(name = "START_LINE_INTERFACE")
	public String getStartLineInterface() {
		return startLineInterface;
	}

	public void setStartLineInterface(String startLineInterface) {
		this.startLineInterface = startLineInterface;
	}

	@Column(name = "END_LINE_INTERFACE")
	public String getEndLineInterface() {
		return endLineInterface;
	}

	public void setEndLineInterface(String endLineInterface) {
		this.endLineInterface = endLineInterface;
	}

	@PropertyUI(displayName = "Start Site", order = 10)
	@Column(name = "START_SITE_NAME")
	public String getStartSiteName() {
		return startSiteName;
	}

	public void setStartSiteName(String startSiteName) {
		this.startSiteName = startSiteName;
	}

	@PropertyUI(displayName = "End Site", order = 11)
	@Column(name = "END_SITE_NAME")
	public String getEndSiteName() {
		return endSiteName;
	}

	public void setEndSiteName(String endSiteName) {
		this.endSiteName = endSiteName;
	}

	@PropertyUI(displayName = "Link ID", order = 12)
	@Column(name = "LINK_ID")
	public String getLinkId() {
		return linkId;
	}

	public void setLinkId(String linkId) {
		this.linkId = linkId;
	}

	@PropertyUI(displayName = "Link Name", order = 13)
	@Column(name = "LINK_NAME")
	public String getLinkName() {
		return linkName;
	}

	public void setLinkName(String linkName) {
		this.linkName = linkName;
	}

	@PropertyUI(displayName = "Slot 1", order = 14)
	@Column(name = "SLOT1")
	public Integer getSlot1() {
		return slot1;
	}

	public void setSlot1(Integer slot1) {
		this.slot1 = slot1;
	}

	@PropertyUI(displayName = "Slot 2", order = 15)
	@Column(name = "SLOT2")
	public Integer getSlot2() {
		return slot2;
	}

	public void setSlot2(Integer slot2) {
		this.slot2 = slot2;
	}

	@PropertyUI(displayName = "Board 1", order = 16)
	@Column(name = "BOARD1")
	public String getBoard1() {
		return board1;
	}

	public void setBoard1(String board1) {
		this.board1 = board1;
	}

	@PropertyUI(displayName = "Board 2", order = 17)
	@Column(name = "BOARD2")
	public String getBoard2() {
		return board2;
	}

	public void setBoard2(String board2) {
		this.board2 = board2;
	}

    @Column(name="LAMBDA_ROUTE_ID")
	public String getLambdaRouteId() {
		return lambdaRouteId;
	}

	public void setLambdaRouteId(String lambdaRouteId) {
		this.lambdaRouteId = lambdaRouteId;
	}
}
