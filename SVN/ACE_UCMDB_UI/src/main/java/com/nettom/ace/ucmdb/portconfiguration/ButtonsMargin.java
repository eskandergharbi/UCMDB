package com.nettom.ace.ucmdb.portconfiguration;

public class ButtonsMargin {
	private Integer top;
	private Integer right;
	private Integer left;
	private Integer buttom;

	public ButtonsMargin(Integer marginTop, Integer marginRight, Integer marginButtom, Integer marginLeft) {
		super();
		this.top = marginTop;
		this.right = marginRight;
		this.left = marginLeft;
		this.buttom = marginButtom;
	}

	public Integer getTop() {
		return top;
	}

	public void setTop(Integer marginTop) {
		this.top = marginTop;
	}

	public Integer getRight() {
		return right;
	}

	public void setRight(Integer marginRight) {
		this.right = marginRight;
	}

	public Integer getLeft() {
		return left;
	}

	public void setLeft(Integer marginLeft) {
		this.left = marginLeft;
	}

	public Integer getButtom() {
		return buttom;
	}

	public void setButtom(Integer marginButtom) {
		this.buttom = marginButtom;
	}

}
