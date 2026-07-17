package com.nettom.ace.ucmdb.domain.model.dwdm.lambda;

import java.io.Serializable;

public class LambdaPoint implements Serializable {
	private static final long serialVersionUID = 1L;
	private Double x;
	private Double y;
	
	public LambdaPoint(Double x,Double y) {
		this.x = x;
		this.y = y;
	}
	
	public Double getX() {
		return x;
	}
	public Double getY() {
		return y;
	}
	public void setX(Double x) {
		this.x = x;
	}
	public void setY(Double y) {
		this.y = y;
	}
}