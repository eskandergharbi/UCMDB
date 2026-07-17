package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaPossibility.LambdaDirection;

@Entity
@Table(name = "LAMBDAROUTEHOP")
public class LambdaRouteHop extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	private String lambdaRouteId;
	private Integer indexOnRoute;
	private String interface1Key;
	private String interface2Key;
	private String node1Id;
	private String node2Id;
	private Boolean isHopLink;
	private Boolean isHopDefected;
	private LambdaDirection direction;
	private String lambdaPossibilityId;

	@Id
	@Column(name = "ID", nullable = false)
	public String getId() {
		return this.id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "LAMBDAROUTEID")
	public String getLambdaRouteId() {
		return lambdaRouteId;
	}

	public void setLambdaRouteId(String lambdaRouteId) {
		this.lambdaRouteId = lambdaRouteId;
	}

	@Column(name = "INDEXONROUTE")
	public Integer getIndexOnRoute() {
		return indexOnRoute;
	}

	public void setIndexOnRoute(Integer indexOnRoute) {
		this.indexOnRoute = indexOnRoute;
	}

	@Column(name = "NODE1ID")
	public String getNode1Id() {
		return node1Id;
	}

	public void setNode1Id(String node1Id) {
		this.node1Id = node1Id;
	}

	@Column(name = "NODE2ID")
	public String getNode2Id() {
		return node2Id;
	}

	public void setNode2Id(String node2Id) {
		this.node2Id = node2Id;
	}

	@Column(name = "INTERFACE2KEY")
	public String getInterface2Key() {
		return interface2Key;
	}

	public void setInterface2Key(String interface2Key) {
		this.interface2Key = interface2Key;
	}

	@Column(name = "INTERFACE1KEY")
	public String getInterface1Key() {
		return interface1Key;
	}

	public void setInterface1Key(String interface1Key) {
		this.interface1Key = interface1Key;
	}

	public Boolean getIsHopLink() {
		return isHopLink;
	}

	public void setIsHopLink(Boolean isHopLink) {
		this.isHopLink = isHopLink;
	}

	@Column(name = "ISHOPDEFECTED")
	public Boolean getIsHopDefected() {
		return isHopDefected;
	}

	public void setIsHopDefected(Boolean isHopDefected) {
		this.isHopDefected = isHopDefected;
	}

	@Column(name = "lambdaDirection")
	public LambdaDirection getDirection() {
		return direction;
	}

	public void setDirection(LambdaDirection direction) {
		this.direction = direction;
	}

	public void setLambdaPossibilityId(String lambdaPossibilityId) {
		this.lambdaPossibilityId = lambdaPossibilityId;
	}

	@Column(name = "lambdaPossibilityId")
	public String getLambdaPossibilityId() {
		return lambdaPossibilityId;
	}

	public LambdaRouteHop copy() {
		LambdaRouteHop lambdaRouteHop = new LambdaRouteHop();
		lambdaRouteHop.setLambdaRouteId(getLambdaRouteId());
		lambdaRouteHop.setIndexOnRoute(getIndexOnRoute());
		lambdaRouteHop.setInterface1Key(getInterface1Key());
		lambdaRouteHop.setInterface2Key(getInterface2Key());
		lambdaRouteHop.setNode1Id(getNode1Id());
		lambdaRouteHop.setNode2Id(getNode2Id());
		lambdaRouteHop.setIsHopLink(getIsHopLink());
		lambdaRouteHop.setIsHopDefected(getIsHopDefected());
		lambdaRouteHop.setDirection(getDirection());
		lambdaRouteHop.setLambdaPossibilityId(getLambdaPossibilityId());
		return lambdaRouteHop;
	}
}
