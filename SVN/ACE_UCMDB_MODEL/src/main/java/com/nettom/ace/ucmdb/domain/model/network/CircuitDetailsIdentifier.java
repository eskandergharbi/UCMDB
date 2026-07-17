package com.nettom.ace.ucmdb.domain.model.network;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import javax.persistence.Enumerated;

import com.nettom.ace.ucmdb.domain.model.network.CramerCircuitDetails.CircuitTechnology;
import com.nettom.ace.ucmdb.domain.model.network.CramerCircuitDetails.RouteSpec;

@Embeddable
public class CircuitDetailsIdentifier implements Serializable {

	private static final long serialVersionUID = 1L;

	private String pieceId;
	private String rootCircuitName;
	private CircuitTechnology circuitTechnology;
	private RouteSpec routeSpec;

	public CircuitDetailsIdentifier() {
		// TODO Auto-generated constructor stub
	}

	@Column(name = "PIECE_ID")
	public String getPieceId() {
		return pieceId;
	}

	public void setPieceId(String pieceId) {
		this.pieceId = pieceId;
	}

	@Column(name = "ROOT_CIRCUIT_NAME")
	public String getRootCircuitName() {
		return rootCircuitName;
	}

	public void setRootCircuitName(String rootCircuitName) {
		this.rootCircuitName = rootCircuitName;
	}

	@Enumerated
	@Column(name = "CIRCUIT_TECHNOLOGY")
	public CircuitTechnology getCircuitTechnology() {
		return circuitTechnology;
	}

	public void setCircuitTechnology(CircuitTechnology circuitTechnology) {
		this.circuitTechnology = circuitTechnology;
	}

	@Enumerated
	@Column(name = "ROUTE_SPEC")
	public RouteSpec getRouteSpec() {
		return routeSpec;
	}

	public void setRouteSpec(RouteSpec routeSpec) {
		this.routeSpec = routeSpec;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((circuitTechnology == null) ? 0 : circuitTechnology.hashCode());
		result = prime * result + ((pieceId == null) ? 0 : pieceId.hashCode());
		result = prime * result + ((rootCircuitName == null) ? 0 : rootCircuitName.hashCode());
		result = prime * result + ((routeSpec == null) ? 0 : routeSpec.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CircuitDetailsIdentifier other = (CircuitDetailsIdentifier) obj;
		if (circuitTechnology != other.circuitTechnology)
			return false;
		if (pieceId == null) {
			if (other.pieceId != null)
				return false;
		} else if (!pieceId.equals(other.pieceId))
			return false;
		if (rootCircuitName == null) {
			if (other.rootCircuitName != null)
				return false;
		} else if (!rootCircuitName.equals(other.rootCircuitName))
			return false;
		if (routeSpec != other.routeSpec)
			return false;
		return true;
	}

}