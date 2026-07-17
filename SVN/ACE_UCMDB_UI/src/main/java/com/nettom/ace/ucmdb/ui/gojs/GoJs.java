package com.nettom.ace.ucmdb.ui.gojs;

/**
 * 
 * 
 * @author Idib

 */

import java.util.ArrayList;
import java.util.List;

import com.vaadin.flow.component.ClientCallable;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.dependency.NpmPackage;
import com.vaadin.flow.component.html.Div;

import elemental.json.Json;
import elemental.json.JsonArray;
import elemental.json.JsonObject;


@Tag("go-js")
@NpmPackage(value = "gojs", version = "2.3.17")
@JsModule("./src/gojs/gojs.js")
public class GoJs extends Component implements ExecutableFunctions {

	private static final long serialVersionUID = 1L;
	Div gojsDiagram;
	private boolean initialized = false;
	private Float diagramWidth;
	private Float diagramHeight;
	private Float scale;

	protected List<Node> nodes;

	public GoJs(GoJsDiagramConfiguration goJsDiagramConfiguration) {

		gojsDiagram = new Div();
		gojsDiagram.setId("gojsDiagram");

		gojsDiagram.getElement().setAttribute("slot", "gojsDiagram");
		getElement().appendChild(gojsDiagram.getElement());
		getElement().setProperty("initialized", this.initialized);

		nodes = new ArrayList<Node>();

		setDiagramConfiguration(goJsDiagramConfiguration);

	}

	public void setDiagramConfiguration(GoJsDiagramConfiguration goJsDiagramConfiguration) {
		try {
			// Convert GoJsDiagramConfiguration to JsonObject
			JsonObject jsonObject = GoJsDiagramConfiguration.toJson(goJsDiagramConfiguration);
			// Set the JSON string as a property in the Vaadin element
			getElement().setPropertyJson("configuration", jsonObject);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public Div getGojsDiagram() {
		return gojsDiagram;
	}

	@ClientCallable
	public void setInitialized(boolean initialized) {
		this.initialized = initialized;
	}

	@ClientCallable
	private void getScale(String scale) {
		this.scale = Float.parseFloat(scale);
	}

	public Float getContainerScale() {
		return this.scale;
	}

	public void setContainerScale(Float scale) {
		executeJs("setContainerScale", scale.toString());
	}

	public void addNodeData(Node node) {
		try {
			JsonObject jsonObject = Node.toJson(node);
			executeJs("addNodeData", jsonObject);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void addNodesData(List<Node> nodes) {
		try {
			JsonArray jsonArray = Json.createArray();

			for (int i = 0; i < nodes.size(); i++) {
				Node node = nodes.get(i);
				JsonObject jsonObject = Node.toJson(node);
				jsonArray.set(i, jsonObject);
			}
			executeJs("addNodesData", jsonArray);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void removeNodeData(String key) {
		executeJs("removeNodeData", key);
	}

	public void removeNodesData(List<Node> nodes) {
		try {
			JsonArray jsonArray = Json.createArray();
			for (int i = 0; i < nodes.size(); i++) {
				Node node = nodes.get(i);
				JsonObject jsonObject = Node.toJson(node);
				jsonArray.set(i, jsonObject);
			}
			executeJs("removeNodesData", jsonArray);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void findNodeDataForKey(String key) {
		executeJs("findNodeDataForKey", key);
	}

	public void setDataProperty(Node node, String property, String value) {

		try {
			JsonObject jsonObject = Node.toJson(node);
			executeJs("setDataProperty", jsonObject, property, value);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setNodeWidthProperty(String nodeKey, float width) {
		String stringWidth = String.valueOf(width);
		executeJs("setNodeWidthProperty", nodeKey, stringWidth);
	}

	public void setNodeHeightProperty(String nodeKey, float height) {
		String stringHeight = String.valueOf(height);
		executeJs("setNodeHeightProperty", nodeKey, stringHeight);
	}

	public void setNodeLocationProperty(String key, String location) {

		executeJs("setNodeLocationProperty", key, location);

	}

	public void setNodesWidthProperty(List<Node> nodes) {
		try {
			JsonArray jsonArray = Json.createArray();
			for (int i = 0; i < nodes.size(); i++) {
				Node node = nodes.get(i);
				JsonObject jsonObject = Node.toJson(node);
				jsonArray.set(i, jsonObject);
			}
			executeJs("setNodesWidthProperty", jsonArray);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setNodesHeightProperty(List<Node> nodes) {
		try {
			JsonArray jsonArray = Json.createArray();
			for (int i = 0; i < nodes.size(); i++) {
				Node node = nodes.get(i);
				JsonObject jsonObject = Node.toJson(node);
				jsonArray.set(i, jsonObject);
			}
			executeJs("setNodesHeightProperty", jsonArray);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setNodesLocationProperty(List<Node> nodes) {
		try {
			JsonArray jsonArray = Json.createArray();
			for (int i = 0; i < nodes.size(); i++) {
				Node node = nodes.get(i);
				JsonObject jsonObject = Node.toJson(node);
				jsonArray.set(i, jsonObject);
			}
			executeJs("setNodesLocationProperty", jsonArray);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setNodeDataProperties(String key, float x, float y, float width, float height) {

		executeJs("setNodeDataProperties", key, String.valueOf(x), String.valueOf(y), String.valueOf(width),
				String.valueOf(height));

	}

	public void setNodesDataProperties(List<Node> nodes) {
		try {
			JsonArray jsonArray = Json.createArray();
			for (int i = 0; i < nodes.size(); i++) {
				Node node = nodes.get(i);
				JsonObject jsonObject = Node.toJson(node);
				jsonArray.set(i, jsonObject);
			}
			executeJs("setNodesDataProperties", jsonArray);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void removeAll() {
		executeJs("removeAll");
	}

	public void getDiagramWidth() {
		executeJs("getDiagramWidth");
	}

	@ClientCallable
	private void getWidth(String width) {
		diagramWidth = Float.parseFloat(width);
	}

	@ClientCallable
	private void getHeight(String height) {
		diagramHeight = Float.parseFloat(height);
	}

	public Float getContainerWidth() {
		return diagramWidth;
	}

	public Float getContainerHeight() {
		return diagramHeight;
	}

	public void getDiagramHeight() {
		executeJs("getDiagramHeight");
	}

	public void addNodeTemplateMap(String templateName) {
		executeJs("addNodeTemplateMap", templateName);
	}

	public void addNodeBorderTemplateMap(String templateName) {
		executeJs("addNodeBorderTemplateMap", templateName);
	}

	public void setNodeVisibility(String key, boolean isVisible) {
		executeJs("setNodeVisibility", key, isVisible);
	}

	public void findNodeForKey(String nodeKey) {
		executeJs("findNodeForKey", nodeKey);
	}

	public void updateNodeData(String nodeKey, String newData) {
		executeJs("updateNodeData", nodeKey, newData);
	}

	public void makeDiagramImage(String color) {
		executeJs("makeDiagramImage", color);
	}

	public void addLayer(String layer) {
		executeJs("addLayer", layer);
	}

	public void addLayerAfter(String newLayer, String existingLayer) {
		executeJs("addLayerAfter", newLayer, existingLayer);
	}

	public void addLayerBefore(String newLayer, String existingLayer) {
		executeJs("addLayerBefore", newLayer, existingLayer);
	}

	public void addModelChangedListener(String listener) {
		executeJs("addModelChangedListener", listener);
	}

	public void alignDocument(String alignment) {
		executeJs("alignDocument", alignment);
	}

	public void attach(String htmlDiv) {
		executeJs("attach", htmlDiv);
	}

	public void centerRect(String rect) {
		executeJs("centerRect", rect);
	}

	public void clear() {
		executeJs("clear");
	}

	public void clearHighlighteds() {
		executeJs("clearHighlighteds");
	}

	public void clearSelection() {
		executeJs("clearSelection");
	}

	public void commit() {
		executeJs("commit");
	}

	public void commitTransaction(String name) {
		executeJs("commitTransaction", name);
	}

	public void computeBounds(String parts) {
		executeJs("computeBounds", parts);
	}

	public void computeMove(String parts, float offsetX, float offsetY, boolean check) {
		executeJs("computeMove", parts, String.valueOf(offsetX), String.valueOf(offsetY), check);
	}

	public void computePartsBounds(String parts) {
		executeJs("computePartsBounds", parts);
	}

	public void copyParts(String parts, String location, boolean shift) {
		executeJs("copyParts", parts, location, shift);
	}

	public void delayInitialization(String func) {
		executeJs("delayInitialization", func);
	}

	public void ensureBounds() {
		executeJs("ensureBounds");
	}

	public void findLayer(String name) {
		executeJs("findLayer", name);
	}

	public void findLinkForData(String data) {
		executeJs("findLinkForData", data);
	}

	public void findLinkForKey(String key) {
		executeJs("findLinkForKey", key);
	}

	public void findLinksByExample(String data) {
		executeJs("findLinksByExample", data);
	}

	public void findNodeForData(String data) {
		executeJs("findNodeForData", data);
	}

	public void findNodesByExample(String data) {
		executeJs("findNodesByExample", data);
	}

	public void findObjectAt(String point, boolean navig, String selector) {
		executeJs("findObjectAt", point, navig, selector);
	}

	public void findObjectsAt(String point, boolean navig, String selector) {
		executeJs("findObjectsAt", point, navig, selector);
	}

	public void findObjectsIn(String rect, boolean navig, String selector) {
		executeJs("findObjectsIn", rect, navig, selector);
	}

	public void findObjectsNear(String rect, boolean navig, String selector) {
		executeJs("findObjectsNear", rect, navig, selector);
	}

	public void findPartAt(String point, boolean navig, String selector) {
		executeJs("findPartAt", point, navig, selector);
	}

	public void findPartForData(String data) {
		executeJs("findPartForData", data);
	}

	public void findPartForKey(String key) {
		executeJs("findPartForKey", key);
	}

	public void findPartsAt(String point, boolean navig, String selector) {
		executeJs("findPartsAt", point, navig, selector);
	}

	public void findPartsIn(String rect, boolean navig, String selector) {
		executeJs("findPartsIn", rect, navig, selector);
	}

	public void findPartsNear(String rect, boolean navig, String selector) {
		executeJs("findPartsNear", rect, navig, selector);
	}

	public void findRouter(String name) {
		executeJs("findRouter", name);
	}

	public void findTopLevelGroups() {
		executeJs("findTopLevelGroups");
	}

	public void findTreeRoots() {
		executeJs("findTreeRoots");
	}

	public void focus() {
		executeJs("focus");
	}

	public void highlight(String collection) {
		executeJs("highlight", collection);
	}

	public void highlightCollection(String collection) {
		executeJs("highlightCollection", collection);
	}

	public void layoutDiagram(boolean restart) {
		executeJs("layoutDiagram", restart);
	}

	public void makeImageData(String options) {
		executeJs("makeImageData", options);
	}

	public void makeSvg(String options) {
		executeJs("makeSvg", options);
	}

	public void moveParts(String parts, float offsetX, float offsetY, boolean check) {
		executeJs("moveParts", parts, String.valueOf(offsetX), String.valueOf(offsetY), check);
	}

	public void rebuildParts(String parts) {
		executeJs("rebuildParts", parts);
	}

	public void remove(String parts) {
		executeJs("remove", parts);
	}

	public void removeLayer(String layer) {
		executeJs("removeLayer", layer);
	}

	public void removeModelChangedListener(String listener) {
		executeJs("removeModelChangedListener", listener);
	}

	public void removeParts(String parts) {
		executeJs("removeParts", parts);
	}

	public void requestUpdate() {
		executeJs("requestUpdate");
	}

	public void rollbackTransaction() {
		executeJs("rollbackTransaction");
	}

	public void scroll(float offsetX, float offsetY) {
		executeJs("scroll", String.valueOf(offsetX), String.valueOf(offsetY));
	}

	public void scrollToRect(String rect) {
		executeJs("scrollToRect", rect);
	}

	public void select(String part) {
		executeJs("select", part);
	}

	public void selectCollection(String parts) {
		executeJs("selectCollection", parts);
	}

	public void set(String prop, String value) {
		executeJs("set", prop, value);
	}

	public void setDivBackground(String color) {
		executeJs("setDivBackground", color);
	}

	public void setProperties(String props) {
		executeJs("setProperties", props);
	}

	public void startTransaction(String name) {
		executeJs("startTransaction", name);
	}

	public void transformDocToView(String point) {
		executeJs("transformDocToView", point);
	}

	public void transformViewToDoc(String point) {
		executeJs("transformViewToDoc", point);
	}

	public void updateAllRelationshipsFromData() {
		executeJs("updateAllRelationshipsFromData");
	}

	public void updateAllTargetBindings() {
		executeJs("updateAllTargetBindings");
	}

	public void updateAllThemeBindings() {
		executeJs("updateAllThemeBindings");
	}

	public void zoomToFit() {
		executeJs("zoomToFit");
	}

	public void zoomToRect(String rect) {
		executeJs("zoomToRect", rect);
	}

	public void fromDiv(String div) {
		executeJs("fromDiv", div);
	}

	public void isUsingDOM() {
		executeJs("isUsingDOM");
	}

	public void useDOM() {
		executeJs("useDOM");
	}

}
