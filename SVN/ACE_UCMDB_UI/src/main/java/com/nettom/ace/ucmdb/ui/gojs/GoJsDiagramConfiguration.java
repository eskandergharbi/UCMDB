package com.nettom.ace.ucmdb.ui.gojs;


/**
 * 
 * 
 * @author Idib

 */

import elemental.json.Json;
import elemental.json.JsonObject;

public class GoJsDiagramConfiguration {

	private ArchetypeGroupData archetypeGroupData;
	private boolean undoManager;
	private boolean allowZoom;
	private boolean allowResize;
	private boolean allowCopy;

	public GoJsDiagramConfiguration(ArchetypeGroupData archetypeGroupData, boolean undoManager, boolean allowZoom,
			boolean allowResize, boolean allowCopy) {

		this.archetypeGroupData = archetypeGroupData;
		this.undoManager = undoManager;
		this.allowZoom = allowZoom;
		this.allowResize = allowResize;
		this.allowCopy = allowCopy;

	}

	public ArchetypeGroupData getArchetypeGroupData() {
		return archetypeGroupData;
	}

	public void setArchetypeGroupData(ArchetypeGroupData archetypeGroupData) {
		this.archetypeGroupData = archetypeGroupData;
	}

	public boolean isUndoManager() {
		return undoManager;
	}

	public void setUndoManager(boolean undoManager) {
		this.undoManager = undoManager;
	}

	public boolean isAllowZoom() {
		return allowZoom;
	}

	public void setAllowZoom(boolean allowZoom) {
		this.allowZoom = allowZoom;
	}

	public boolean isAllowResize() {
		return allowResize;
	}

	public void setAllowResize(boolean allowResize) {
		this.allowResize = allowResize;
	}

	public boolean isAllowCopy() {
		return allowCopy;
	}

	public void setAllowCopy(boolean allowCopy) {
		this.allowCopy = allowCopy;
	}

	public static JsonObject toJson(GoJsDiagramConfiguration goJsDiagramConfiguration) {
		if (goJsDiagramConfiguration == null)
			return null;

		JsonObject jsonObject = Json.createObject();
		
		ArchetypeGroupData archetypeGroupData = goJsDiagramConfiguration.getArchetypeGroupData();

		jsonObject.put("isUndoManager", Json.create(goJsDiagramConfiguration.isUndoManager()));
		jsonObject.put("isAllowResize", Json.create(goJsDiagramConfiguration.isAllowResize()));
		jsonObject.put("isAllowCopy", Json.create(goJsDiagramConfiguration.isAllowCopy()));
		jsonObject.put("isAllowZoom", Json.create(goJsDiagramConfiguration.isAllowZoom()));
		
		jsonObject.put("horiz", Json.create(archetypeGroupData.getHoriz()));
		jsonObject.put("group", Json.create(archetypeGroupData.getIsGroup()));
		jsonObject.put("text", Json.create(archetypeGroupData.getText()));

		return jsonObject;
	}

}