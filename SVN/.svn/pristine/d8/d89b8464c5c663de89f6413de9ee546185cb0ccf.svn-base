package com.nettom.ace.ucmdb.domain.jasperreports;


import java.io.Serializable;

public class NeighborRecordInfo implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -2546060546502930894L;
	public String neName;
	public String neId;
	public String neModel;
	public String neSiteName;
	public String nePort;
	public String neIp;
	public String farNeName;
	public String farNeId;
	public String farNeModel;
	public String farNeSiteName;
	public String farNePort;
	public String farNeIp;
	public String cost;
	public String description;
	
	public NeighborRecordInfo() {
	
	}

	public String getNeName() {
		return neName;
	}

	public void setNeName(String neName) {
		this.neName = neName;
	}

	public String getNeId() {
		return neId;
	}

	public void setNeId(String neId) {
		this.neId = neId;
	}

	public String getNeModel() {
		return neModel;
	}

	public void setNeModel(String neModel) {
		this.neModel = neModel;
	}

	public String getNeSiteName() {
		return neSiteName;
	}

	public void setNeSiteName(String neSiteName) {
		this.neSiteName = neSiteName;
	}

	public String getNePort() {
		return nePort;
	}

	public void setNePort(String nePort) {
		this.nePort = nePort;
	}

	public String getNeIp() {
		return neIp;
	}

	public void setNeIp(String neIp) {
		this.neIp = neIp;
	}

	public String getFarNeName() {
		return farNeName;
	}

	public void setFarNeName(String farNeName) {
		this.farNeName = farNeName;
	}

	public String getFarNeId() {
		return farNeId;
	}

	public void setFarNeId(String farNeId) {
		this.farNeId = farNeId;
	}

	public String getFarNeModel() {
		return farNeModel;
	}

	public void setFarNeModel(String farNeModel) {
		this.farNeModel = farNeModel;
	}

	public String getFarNeSiteName() {
		return farNeSiteName;
	}

	public void setFarNeSiteName(String farNeSiteName) {
		this.farNeSiteName = farNeSiteName;
	}

	public String getFarNePort() {
		return farNePort;
	}

	public void setFarNePort(String farNePort) {
		this.farNePort = farNePort;
	}

	public String getFarNeIp() {
		return farNeIp;
	}

	public void setFarNeIp(String farNeIp) {
		this.farNeIp = farNeIp;
	}

	public String getCost() {
		return cost;
	}

	public void setCost(String cost) {
		this.cost = cost;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
	
	public String getKey()
	{
		return neName + neId + neModel + neSiteName + nePort + neIp + farNeName + farNeId + farNeModel + farNeSiteName + farNePort + farNeIp;
	}
	
	public String getInverseKey()
	{
		return farNeName + farNeId + farNeModel + farNeSiteName + farNePort + farNeIp + neName + neId + neModel + neSiteName + nePort + neIp;
	}
	
	public void swapLocalAndFar() {

		String tempNeName = neName;
		String tempNeId = neId;
		String tempNeModel = neModel;
		String tempNeSiteName = neSiteName;
		String tempNePort = nePort;
		String tempNeIp = neIp;
		
		neName = farNeName;
		neId = farNeId;
		neModel = farNeModel;
		neSiteName = farNeSiteName;
		nePort = farNePort;
		neIp = farNeIp;
		
		farNeName = tempNeName;
		farNeId = tempNeId;
		farNeModel = tempNeModel;
		farNeSiteName = tempNeSiteName;
		farNePort = tempNePort;
		farNeIp = tempNeIp;
	}
	
}
