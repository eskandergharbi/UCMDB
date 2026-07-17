package com.nettom.ace.ucmdb.portconfiguration;

public class NodeLine {

	private String stroke;
	private Integer strokeWidth;
	private String alignment;
	private String alignmentFocus;
	private Integer width;

	public NodeLine(String stroke, Integer strokeWidth, String alignment, String alignmentFocus, Integer width) {
		super();
		this.stroke = stroke;
		this.strokeWidth = strokeWidth;
		this.alignment = alignment;
		this.alignmentFocus = alignmentFocus;
		this.width = width;
	}

	public String getStroke() {
		return stroke;
	}

	public void setStroke(String stroke) {
		this.stroke = stroke;
	}

	public Integer getStrokeWidth() {
		return strokeWidth;
	}

	public void setStrokeWidth(Integer strokeWidth) {
		this.strokeWidth = strokeWidth;
	}

	public String getAlignment() {
		return alignment;
	}

	public void setAlignment(String alignment) {
		this.alignment = alignment;
	}

	public String getAlignmentFocus() {
		return alignmentFocus;
	}

	public void setAlignmentFocus(String alignmentFocus) {
		this.alignmentFocus = alignmentFocus;
	}

	public Integer getWidth() {
		return width;
	}

	public void setWidth(Integer width) {
		this.width = width;
	}
	
	

}
