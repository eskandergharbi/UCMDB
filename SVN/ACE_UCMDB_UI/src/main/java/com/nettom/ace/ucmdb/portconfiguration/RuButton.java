package com.nettom.ace.ucmdb.portconfiguration;

import java.util.List;

import com.nettom.ace.ucmdb.ui.gojs.Node;

import elemental.json.Json;
import elemental.json.JsonObject;

public class RuButton {

	private String color;
	private String text;
	private double height;

	private double marginTop;
	private double marginRight;
	private double marginButtom;
	private double marginLeft;

	public RuButton() {
	}

	public RuButton(String color, String text, double height, int marginTop, int marginRight, int marginButtom,
			int marginLeft) {
		super();
		this.color = color;
		this.text = text;
		this.height = height;
		this.marginTop = marginTop;
		this.marginRight = marginRight;
		this.marginButtom = marginButtom;
		this.marginLeft = marginLeft;
	}

	public static JsonObject toJson(RuButton ruButton) {
		if (ruButton == null) {
			return null;
		}

		JsonObject jsonObject = Json.createObject();

		// Add each property to the JsonObject
		jsonObject.put("buttonColor", Json.create(ruButton.getColor()));
		jsonObject.put("buttonText", Json.create(ruButton.getText()));
		jsonObject.put("buttonHeight", Json.create(ruButton.getHeight()));
		jsonObject.put("buttonMarginTop", Json.create(ruButton.getMarginTop()));
		jsonObject.put("buttonMarginRight", Json.create(ruButton.getMarginRight()));
		jsonObject.put("buttonMarginButtom", Json.create(ruButton.getMarginButtom()));
		jsonObject.put("buttonMarginLeft", Json.create(ruButton.getMarginLeft()));

		return jsonObject;
	}

	public static RuButton fromJson(JsonObject json) {
		if (json == null) {
			return null;
		}
		// Create a new RuButton instance
		RuButton ruButton = new RuButton();
		ruButton.setColor(json.getString("buttonColor"));
		ruButton.setText(json.getString("buttonText"));
		ruButton.setHeight(json.getNumber("buttonHeight"));
		ruButton.setMarginTop(json.getNumber("buttonMarginTop"));
		ruButton.setMarginRight(json.getNumber("buttonMarginRight"));
		ruButton.setMarginButtom(json.getNumber("buttonMarginButtom"));
		ruButton.setMarginLeft(json.getNumber("buttonMarginLeft"));
		return ruButton;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public double getHeight() {
		return height;
	}

	public void setHeight(double height) {
		this.height = height;
	}

	public double getMarginTop() {
		return marginTop;
	}

	public void setMarginTop(double marginTop) {
		this.marginTop = marginTop;
	}

	public double getMarginRight() {
		return marginRight;
	}

	public void setMarginRight(double marginRight) {
		this.marginRight = marginRight;
	}

	public double getMarginButtom() {
		return marginButtom;
	}

	public void setMarginButtom(double marginButtom) {
		this.marginButtom = marginButtom;
	}

	public double getMarginLeft() {
		return marginLeft;
	}

	public void setMarginLeft(double marginLeft) {
		this.marginLeft = marginLeft;
	}

}
