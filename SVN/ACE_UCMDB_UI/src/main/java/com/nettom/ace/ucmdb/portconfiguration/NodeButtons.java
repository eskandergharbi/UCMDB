package com.nettom.ace.ucmdb.portconfiguration;

public class NodeButtons {

	private Integer width;
	private Integer height;
	private ButtonsMargin margin;
	private String cursor;
	private ButtonText text;
	
	

	public NodeButtons(Integer width, Integer height, ButtonsMargin margin, String cursor, ButtonText text) {
		super();
		this.width = width;
		this.height = height;
		this.margin = margin;
		this.cursor = cursor;
		this.text = text;
	}

	public Integer getWidth() {
		return width;
	}

	public void setWidth(Integer width) {
		this.width = width;
	}

	public Integer getHeight() {
		return height;
	}

	public void setHeight(Integer height) {
		this.height = height;
	}

	public ButtonsMargin getMargin() {
		return margin;
	}

	public void setMargin(ButtonsMargin margin) {
		this.margin = margin;
	}

	public String getCursor() {
		return cursor;
	}

	public void setCursor(String cursor) {
		this.cursor = cursor;
	}

	public ButtonText getText() {
		return text;
	}

	public void setText(ButtonText text) {
		this.text = text;
	}

}
