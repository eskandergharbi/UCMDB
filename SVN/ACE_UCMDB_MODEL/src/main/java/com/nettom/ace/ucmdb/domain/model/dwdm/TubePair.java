package com.nettom.ace.ucmdb.domain.model.dwdm;

public abstract class TubePair<T extends CableTube> extends OspConnectionElement {
	/**
	 * 
	 */
	private static final long serialVersionUID = 2328231004556971120L;
	protected String colorStr;
	protected String name;
	protected String operationalStatus;
	protected String info;
	
	public abstract String getCableTube();
	public abstract String getName();
	public abstract String getOperationalStatus();
	public abstract String getColorStr();
	public abstract String getTrLinkId();
	public abstract String getInfo();
	
	public abstract void setColorStr(String colorStr);
	public abstract void setCableTube(T cableTube);
	public abstract void setName(String name);
	public abstract void setTrLinkId(String trLinkId);
	public abstract void setOperationalStatus(String operationalStatus);
	public abstract void setInfo(String info);
	
}

