package com.nettom.ace.ucmdb.portconfiguration;

import com.nettom.ace.ucmdb.ui.gojs.ArchetypeGroupData;
import com.nettom.ace.ucmdb.ui.gojs.GoJsDiagramConfiguration;

import elemental.json.Json;
import elemental.json.JsonObject;

public class BaseNodeConfiguration {

	private NodeShape nodeShape;
	private NodeLine nodeLine;
	private NodeButtons nodeButtons;
	private Integer height;
	private String fill;
	private String stroke;
	private Integer strokeWidth;

	public BaseNodeConfiguration(NodeShape nodeShape, NodeLine nodeLine, NodeButtons nodeButtons, Integer height,
			String fill, String stroke, Integer strokeWidth) {
		super();
		this.nodeShape = nodeShape;
		this.nodeLine = nodeLine;
		this.nodeButtons = nodeButtons;
		this.height = height;
		this.fill = fill;
		this.stroke = stroke;
		this.strokeWidth = strokeWidth;
	}

	public NodeShape getNodeShape() {
		return nodeShape;
	}

	public void setNodeShape(NodeShape nodeShape) {
		this.nodeShape = nodeShape;
	}

	public NodeLine getNodeLine() {
		return nodeLine;
	}

	public void setNodeLine(NodeLine nodeLine) {
		this.nodeLine = nodeLine;
	}

	public NodeButtons getNodeButtons() {
		return nodeButtons;
	}

	public void setNodeButtons(NodeButtons nodeButtons) {
		this.nodeButtons = nodeButtons;
	}

	public Integer getHeight() {
		return height;
	}

	public void setHeight(Integer height) {
		this.height = height;
	}

	public String getFill() {
		return fill;
	}

	public void setFill(String fill) {
		this.fill = fill;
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

	public static JsonObject toJson(BaseNodeConfiguration baseNodeConfiguration) {
		if (baseNodeConfiguration == null)
			return null;
		JsonObject jsonObject = Json.createObject();

		NodeShape nodeShape = baseNodeConfiguration.getNodeShape();
		NodeLine nodeLine = baseNodeConfiguration.getNodeLine();
		NodeButtons nodeButtons = baseNodeConfiguration.getNodeButtons();

		ButtonsMargin buttonsMargin = nodeButtons.getMargin();
		ButtonText buttonText = nodeButtons.getText();

		jsonObject.put("height", Json.create(baseNodeConfiguration.getHeight()));
		jsonObject.put("fill", Json.create(baseNodeConfiguration.getFill()));
		jsonObject.put("stroke", Json.create(baseNodeConfiguration.getStroke()));
		jsonObject.put("strokeWidth", Json.create(baseNodeConfiguration.getStrokeWidth()));

		jsonObject.put("selectionAdorned", Json.create(nodeShape.getSelectionAdorned()));
		jsonObject.put("movable", Json.create(nodeShape.getMovable()));
		jsonObject.put("resizable", Json.create(nodeShape.getResizable()));

		jsonObject.put("strokeLine", Json.create(nodeLine.getStroke()));
		jsonObject.put("strokeWidthLine", Json.create(nodeLine.getStrokeWidth()));
		jsonObject.put("alignmentLine", Json.create(nodeLine.getAlignment()));
		jsonObject.put("alignmentFocusLine", Json.create(nodeLine.getAlignmentFocus()));
		jsonObject.put("widthLine", Json.create(nodeLine.getWidth()));

		jsonObject.put("widthButton", Json.create(nodeButtons.getWidth()));
		jsonObject.put("heightButton", Json.create(nodeButtons.getHeight()));
		jsonObject.put("cursorButton", Json.create(nodeButtons.getCursor()));

		jsonObject.put("marginTop", Json.create(buttonsMargin.getTop()));
		jsonObject.put("marginRight", Json.create(buttonsMargin.getRight()));
		jsonObject.put("marginButtom", Json.create(buttonsMargin.getButtom()));
		jsonObject.put("marginLeft", Json.create(buttonsMargin.getLeft()));

		jsonObject.put("marginText", Json.create(buttonText.getMargin()));
		jsonObject.put("strokText", Json.create(buttonText.getStroke()));
		jsonObject.put("fontText", Json.create(buttonText.getFont()));

		return jsonObject;
	}

}
