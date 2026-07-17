package com.nettom.ace.ucmdb.portconfiguration;

import java.util.List;

import org.json.JSONObject;

import com.nettom.ace.ucmdb.domain.model.catalog.CabinetType;
import com.nettom.ace.ucmdb.domain.model.catalog.QCabinetType;
import com.nettom.ace.ucmdb.ui.gojs.GoJs;
import com.nettom.ace.ucmdb.ui.gojs.GoJsDiagramConfiguration;
import com.nettom.ace.ucmdb.ui.gojs.Node;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;

import elemental.json.Json;
import elemental.json.JsonArray;
import elemental.json.JsonObject;

@Tag("physical-configuration-go")
@JsModule("./src/gojs/physical-configuration-go.js")
public class PhysicalConfigurationGojs extends GoJs {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public PhysicalConfigurationGojs(GoJsDiagramConfiguration goJsDiagramConfiguration) {
		super(goJsDiagramConfiguration);
		//getGojsDiagram().getStyle().set("height", "10%");
		getElement().addEventListener("add-shelf", event -> {
		  JsonObject obj1 =      event.getEventData().get("event.detail.nodeData");
	   JsonObject obj2 =     event.getEventData().get("event.detail.buttonData");
	   double x = event.getEventData().getNumber("event.detail.x");
       double y = event.getEventData().getNumber("event.detail.y");
     
	   handleButtonClick(obj1,obj2,x,y);
	    }).addEventData("event.detail.nodeData")
		.addEventData("event.detail.buttonData").addEventData("event.detail.x").addEventData("event.detail.y");
		   
	}

	private void handleButtonClick(JsonObject nodeData, JsonObject buttonData, double x, double y) {
	    Dialog dialog = new Dialog();
	    dialog.add(new Span("Clicked at: X=" + x + ", Y=" + y));

	    dialog.setModal(false);
	    UI.getCurrent().add(dialog); // Ensure the dialog is attached first
	    dialog.open();

	    // Small delay before setting position (to ensure styles are applied)
	    UI.getCurrent().getPage().executeJs(
	        "setTimeout(() => { let dlg = $0; dlg.style.position = 'absolute'; dlg.style.left = ($1 + 50) + 'px'; dlg.style.top = ($2 + 50) + 'px'; }, 10);",
	        dialog.getElement(), x, y
	    );

	    try {
	        JSONObject jsonObject = new JSONObject(nodeData.toJson());
	        if (jsonObject.has("key")) {
	            String key = jsonObject.getString("key");
	            CabinetType cabinetType = UcmdbServices.getInstance()
	                    .getCabinetTypeService()
	                    .findAnyMatching(QCabinetType.cabinetType.id.eq(key))
	                    .get(0);
	            if (cabinetType == null) return;

	            System.out.println("Extracted Key: " + key);
	        } else {
	            System.out.println("Key not found in nodeData.");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    Span sp = new Span("vv");
	    dialog.add(sp);
	}



	public void addNodeTemplateMap(String template) {
		executeJs("addNodeTemplateMap", template);
	}

	public void addTemplateData(BaseNodeConfiguration baseNodeConfiguration) {
		try {
			JsonObject jsonObject = BaseNodeConfiguration.toJson(baseNodeConfiguration);
			getElement().setPropertyJson("nodeTemplate", jsonObject);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void getParentNode(Node node) {
		try {

			JsonObject jsonObject = Node.toJson(node);
			getElement().setPropertyJson("getParentNode", jsonObject);
		} catch (Exception e) {
			e.printStackTrace();
		}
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
	
	public void setDiagramScale(int width, int height) {
		executeJs("setDiagramScale" , width, height);
	}
	
//	public void addNodesData(Map<String, List<Node>> nodes) {
//	    try {
//	        JsonObject jsonMap = Json.createObject(); // Create a JSON object to represent the map
//	        
//	        // Iterate over the map
//	        for (Map.Entry<String, List<Node>> entry : nodes.entrySet()) {
//	            String key = entry.getKey(); // Key in the Map
//	            List<Node> nodeList = entry.getValue(); // List<Node> in the Map
//	            
//	            // Create a JsonArray to hold the list of nodes for this key
//	            JsonArray jsonArray = Json.createArray();
//	            
//	            // Add each node in the list to the JsonArray
//	            for (int i = 0; i < nodeList.size(); i++) {
//	                Node node = nodeList.get(i);
//	                JsonObject jsonObject = Node.toJson(node); // Convert each Node to JsonObject
//	                jsonArray.set(i, jsonObject); // Add the JsonObject to the array
//	            }
//	            
//	            // Add the key-value pair (key, jsonArray) to the jsonMap
//	            jsonMap.put(key, jsonArray);
//	        }
//	        
//	        // Send the entire map (jsonMap) to the client-side JavaScript
//	        executeJs("addNodesData", jsonMap);
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//	}
	
	


}
