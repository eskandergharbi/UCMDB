package com.nettom.ace.ucmdb.domain.model.nodeinterfaces;

import javax.persistence.Column;
import javax.persistence.Entity;

import com.nettom.ace.ucmdb.domain.model.UserTypes.LogicalInterfaceType;

@Entity
public class RingInterface extends LogicalInterface {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String localMacAddress;
	private String eastNeighborMacAddress;
	private String westNeighborMacAddress;
	private Integer rprTotalBW = 1000;
	private Integer eastrprFairnessA1BW = 10;
	private Integer westrprFairnessA1BW = 10;
	private Integer eastrprFairnessAllocBW = 0;
	private Integer westrprFairnessAllocBW = 0;

	private Integer eastrprFairnessWeight = 1;
	private Integer westrprFairnessWeight = 1;
	private Integer eastrprFairnessReservedBW = 0;
	private Integer westrprFairnessReservedBW = 0;

	public RingInterface() {
		super();
		setLogicalInterfaceType(LogicalInterfaceType.RING);
	}

	@Column(name = "RprTotalBW")
	public Integer getRprTotalBW() {
		return rprTotalBW;
	}

	public void setRprTotalBW(Integer rprTotalBW) {
		this.rprTotalBW = rprTotalBW;
	}

	@Column(name = "EASTRPRFAIRNESSA1BW")
	public Integer getEastRprFairnessA1BW() {
		return eastrprFairnessA1BW;
	}

	public void setEastRprFairnessA1BW(Integer eastrprFairnessA1BW) {
		this.eastrprFairnessA1BW = eastrprFairnessA1BW;
	}

	@Column(name = "WESTRPRFAIRNESSA1BW")
	public Integer getWestRprFairnessA1BW() {
		return westrprFairnessA1BW;
	}

	public void setWestRprFairnessA1BW(Integer westrprFairnessA1BW) {
		this.westrprFairnessA1BW = westrprFairnessA1BW;
	}

	@Column(name = "EASTRPRFAIRNESSALLOCBW")
	public Integer getEastRprFairnessAllocBW() {
		return eastrprFairnessAllocBW;
	}

	public void setEastRprFairnessAllocBW(Integer eastrprFairnessAllocBW) {
		this.eastrprFairnessAllocBW = eastrprFairnessAllocBW;
	}

	@Column(name = "WESTRPRFAIRNESSALLOCBW")
	public Integer getWestRprFairnessAllocBW() {
		return westrprFairnessAllocBW;
	}

	public void setWestRprFairnessAllocBW(Integer westrprFairnessAllocBW) {
		this.westrprFairnessAllocBW = westrprFairnessAllocBW;
	}

	@Column(name = "EASTRPRFAIRNESSWEIGHT")
	public Integer getEastRprFairnessWeight() {
		return eastrprFairnessWeight;
	}

	public void setEastRprFairnessWeight(Integer eastrprFairnessWeight) {
		this.eastrprFairnessWeight = eastrprFairnessWeight;
	}

	@Column(name = "WESTRPRFAIRNESSWEIGHT")
	public Integer getWestRprFairnessWeight() {
		return westrprFairnessWeight;
	}

	public void setWestRprFairnessWeight(Integer westrprFairnessWeight) {
		this.westrprFairnessWeight = westrprFairnessWeight;
	}

	@Column(name = "EASTRPRFAIRNESSRESERVEDBW")
	public Integer getEastRprFairnessReservedBW() {
		return eastrprFairnessReservedBW;
	}

	public void setEastRprFairnessReservedBW(Integer eastrprFairnessReservedBW) {
		this.eastrprFairnessReservedBW = eastrprFairnessReservedBW;
	}

	@Column(name = "WESTRPRFAIRNESSRESERVEDBW")
	public Integer getWestRprFairnessReservedBW() {
		return westrprFairnessReservedBW;
	}

	public void setWestRprFairnessReservedBW(Integer westrprFairnessReservedBW) {
		this.westrprFairnessReservedBW = westrprFairnessReservedBW;
	}

	@Column(name = "LOCAL_MAC_ADDRESS")
	public String getLocalMacAddress() {
		return localMacAddress;
	}

	public void setLocalMacAddress(String localMacAddress) {
		this.localMacAddress = localMacAddress;
	}

	@Column(name = "EAST_NEIGHBOR_MAC_ADDRESS")
	public String getEastNeighborMacAddress() {
		return eastNeighborMacAddress;
	}

	public void setEastNeighborMacAddress(String eastNeighborMacAddress) {
		this.eastNeighborMacAddress = eastNeighborMacAddress;
	}

	@Column(name = "WEST_NEIGHBOR_MAC_ADDRESS")
	public String getWestNeighborMacAddress() {
		return westNeighborMacAddress;
	}

	public void setWestNeighborMacAddress(String westNeighborMacAddress) {
		this.westNeighborMacAddress = westNeighborMacAddress;
	}
}
