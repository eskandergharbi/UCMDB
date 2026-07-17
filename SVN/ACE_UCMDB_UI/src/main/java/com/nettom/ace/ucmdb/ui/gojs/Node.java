package com.nettom.ace.ucmdb.ui.gojs;

import java.util.ArrayList;
import java.util.List;
/**
 * 
 * 
 * @author Idib

 */
import java.util.Objects;

import com.nettom.ace.ucmdb.portconfiguration.RuButton;

import elemental.json.Json;
import elemental.json.JsonArray;
import elemental.json.JsonObject;

public class Node {

	private String key;
	private String category;
	private Float width;
	private Float height;
	private String location;
	private String text;
	private boolean visible;
	private String source;
	private int rear;
	private int fromRu;
	private int toRu;
	private Integer numberRu;
	private Integer startruIndex;
	private List<RuButton> ruButtons;

	public Node() {
		super();
	}

	public Node(String key, String category, Float width, Float height, String location, String text, boolean visible,
			String source, int rear, int fromRu, int toRu, Integer numberRu, Integer startruIndex, List<RuButton> ruButtons) {
		super();
		this.key = key;
		this.category = category;
		this.width = width;
		this.height = height;
		this.location = location;
		this.text = text;
		this.visible = visible;
		this.source = source;
		this.rear = rear;
		this.fromRu = fromRu;
		this.toRu = toRu;
		this.startruIndex = startruIndex;
		this.numberRu = numberRu;
		this.ruButtons = ruButtons;
	}

	public Node(String key, String category, Float width, Float height, String location, String text, boolean visible,
			int fromRu, int toRu, Integer startruIndex, Integer numberRu) {

		super();
		this.key = key;
		this.category = category;
		this.width = width;
		this.height = height;
		this.location = location;
		this.text = text;
		this.visible = visible;
		this.fromRu = fromRu;
		this.toRu = toRu;
		this.startruIndex = startruIndex;
		this.numberRu = numberRu;
	}

	public Node(String key, String category, Float width, Float height, String location) {
		super();
		this.key = key;
		this.category = category;
		this.width = width;
		this.height = height;
		this.location = location;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Node node = (Node) o;
		return Objects.equals(key, node.key);
	}

	@Override
	public int hashCode() {
		return Objects.hash(key);
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public Float getWidth() {
		return width;
	}

	public void setWidth(Float width) {
		this.width = width;
	}

	public Float getHeight() {
		return height;
	}

	public void setHeight(Float height) {
		this.height = height;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public boolean isVisible() {
		return visible;
	}

	public void setVisible(boolean visible) {
		this.visible = visible;
	}

	public Integer getX() {
		String[] parts = this.location.split(" ");
		float flt = Float.parseFloat(parts[0]);
		return (int) flt;
	}

	public Integer getY() {
		String[] parts = this.location.split(" ");
		float flt = Float.parseFloat(parts[1]);
		return (int) flt;
				}

	public void setX(Float x) {
		this.location = x + " " + this.getY();
	}

	public void setY(Float y) {
		this.location = this.getX() + " " + y;
	}

	public Object getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public int getRear() {
		return rear;
	}

	public void setRear(int rear) {
		this.rear = rear;
	}

	public int getFromRu() {
		return fromRu;
	}

	public void setFromRu(int fromRu) {
		this.fromRu = fromRu;
	}

	public int getToRu() {
		return toRu;
	}

	public void setToRu(int toRu) {
		this.toRu = toRu;
	}

	public Integer getNumberRu() {
		return numberRu;
	}

	public void setNumberRu(Integer numberRu) {
		this.numberRu = numberRu;
	}

	public Integer getStartRuIndex() {
		return startruIndex;
	}

	public void setStartRuIndex(Integer startruIndex) {
		this.startruIndex = startruIndex;
	}
	
	
	public Integer getStartruIndex() {
		return startruIndex;
	}

	public void setStartruIndex(Integer startruIndex) {
		this.startruIndex = startruIndex;
	}

	public List<RuButton> getRuButtons() {
		return ruButtons;
	}

	public void setRuButtons(List<RuButton> ruButtons) {
		this.ruButtons = ruButtons;
	}

	public static JsonObject toJson(Node node) {
		if (node == null) {
			return null;
		}

		JsonObject jsonObject = Json.createObject();
		List<RuButton> ruButtons = node.getRuButtons();

		// Add each property to the JsonObject
		jsonObject.put("key", Json.create(node.getKey()));
		jsonObject.put("category", Json.create(node.getCategory()));
		jsonObject.put("width", Json.create(node.getWidth()));
		jsonObject.put("height", Json.create(node.getHeight()));
		jsonObject.put("location", Json.create(node.getLocation()));
		if(node.getText() == null) {
			node.setText("") ;
		}
		jsonObject.put("text", Json.create(node.getText()));
		jsonObject.put("visible", Json.create(node.isVisible()));
		if (node.getSource() == null) {
			node.setSource("");
		}
		jsonObject.put("source", Json.create(node.getSource().toString()));
		jsonObject.put("rear", Json.create(node.getRear()));
		jsonObject.put("fromRu", Json.create(node.getFromRu()));
		jsonObject.put("toRu", Json.create(node.getToRu()));
		
	    JsonArray jsonRuButtons = Json.createArray(); // Create an empty JSON array

	    //because the cabinet don't have buttons
	    if(ruButtons != null && !ruButtons.isEmpty() && ruButtons.stream().allMatch(Objects::nonNull)) {
		    for (int i = 0; i < ruButtons.size(); i++) {
		        JsonObject ruButtonJson = RuButton.toJson(ruButtons.get(i)); // Convert each RuButton to JsonObject
		        jsonRuButtons.set(i, ruButtonJson); // Add to JSON array
		    }

		    jsonObject.put("ruButtons", jsonRuButtons); 
	    }


		if (node.getNumberRu() == null) {
			node.setNumberRu(0);
		}
		if (node.getStartRuIndex() == null) {
			node.setStartRuIndex(0);
		}

		jsonObject.put("numberRu", Json.create(node.getNumberRu()));
		jsonObject.put("startruIndex", Json.create(node.getStartRuIndex()));

		return jsonObject;
	}

	public static Node fromJson(JsonObject json) {
		if (json == null) {
			return null;
		}

		// Extract properties from the JsonObject
		String key = json.hasKey("key") ? json.getString("key") : null;
		String category = json.hasKey("category") ? json.getString("category") : null;
		Float width = json.hasKey("width") ?  (float) json.getNumber("width") : null;
		Float height = json.hasKey("height") ? (float) json.getNumber("height") : null;
		String location = json.hasKey("location") ? json.getString("location") : null;
		String text = json.hasKey("text") ? json.getString("text") : null;
		boolean visible = json.hasKey("visible") ? json.getBoolean("visible") : false;
		String source = json.hasKey("source") ? json.getString("source") : null;
		int rear = json.hasKey("rear") ? (int) json.getNumber("rear") : 0;
		int fromRu = json.hasKey("fromRu") ? (int) json.getNumber("fromRu") : 0;
		int toRu = json.hasKey("toRu") ? (int) json.getNumber("toRu") : 0;
		
		Integer numberRu = json.hasKey("numberRu") ? (int) json.getNumber("numberRu") : 0;
		Integer startRuIndex = json.hasKey("startruIndex") ? (int) json.getNumber("startruIndex") : 0;

	    List<RuButton> ruButtons = new ArrayList<>();
	    if (json.hasKey("ruButtons")) {
	        elemental.json.JsonArray jsonRuButtons = json.getArray("ruButtons");
	        for (int i = 0; i < jsonRuButtons.length(); i++) {
	            JsonObject ruButtonJson = jsonRuButtons.getObject(i);
	            RuButton ruButton = RuButton.fromJson(ruButtonJson); // Convert each JsonObject back to a RuButton
	            ruButtons.add(ruButton);
	        }
	    }
	    Node node = new Node(key, category, width, height, location, text, visible, source, rear, fromRu, toRu, numberRu, startRuIndex, ruButtons);
		return node;
	}

}
