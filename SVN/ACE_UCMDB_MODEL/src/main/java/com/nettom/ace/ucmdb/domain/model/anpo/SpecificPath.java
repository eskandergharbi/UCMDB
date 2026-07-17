package com.nettom.ace.ucmdb.domain.model.anpo;


public class SpecificPath extends Path {
	
	/** serialVersionUID */
    private static final long serialVersionUID = 1L;
    
	private String trauBoardId;
	private String mfsId;
	private String sgsnId;
	private String routeObjectId;
    private String operator;
    private String destination;
	public String getTrauBoardId() {
		return trauBoardId;
	}
	
	public void setTrauBoardId(String trauBoardId) {
		this.trauBoardId = trauBoardId;
	}
	
	public String getMfsId() {
		return mfsId;
	}
	
	public void setMfsId(String mfsId) {
		this.mfsId = mfsId;
	}
	
	public String getSgsnId() {
		return sgsnId;
	}
	
	public void setSgsnId(String sgsnId) {
		this.sgsnId = sgsnId;
	}
	
	public String getRouteObjectId() {
		return routeObjectId;
	}
	
	public void setRouteObjectId(String routeObjectId) {
		this.routeObjectId = routeObjectId;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}
}
