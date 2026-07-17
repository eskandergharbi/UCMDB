import { PolymerElement, html } from '@polymer/polymer/polymer-element.js';
import * as go from 'gojs';

/**
 * 
 * 
 * @author Idib

 */


export class Gojs extends PolymerElement {




	static get properties() {
		return {

			diagram: {
				type: Object,
				value: null,
				notify: true,
			},

			configuration: {
				type: Object,
			},

			diagramHeight: {
				type: Number,
				value: 0,
				notify: true,

			},
			diagramWidth: {
				type: Number,
				value: 0,
				notify: true,

			},

			designer: {
				type: Object,
				value: null,
				notify: true,
			},

			initialized: {
				type: Boolean,
			},



			background: {
				type: Object,
				value: null,
				notify: true,
			},

			scale: {
				type: Number,
				value: 1,
			}


		};

	}


	static get template() {
		return html`
	<slot name="gojsDiagram" id="gojsDiagram"></slot>
        `;

	}




	connectedCallback() {
		super.connectedCallback();

		if (!this.initialized) {
			return;
		}

		this._initGoJsDiagram();
		this.changedSelectionListener = this.changedSelectionListener.bind(this);
		this.selectionMovedListener = this.selectionMovedListener.bind(this);
		this.partResizedListener = this.partResizedListener.bind(this);

		this.diagram.addDiagramListener("ChangedSelection", this.changedSelectionListener);
		this.diagram.addDiagramListener("SelectionMoved", this.selectionMovedListener);
		this.diagram.addDiagramListener("PartResized", this.partResizedListener);


	}

	disconnectedCallback() {
		super.disconnectedCallback();
		if (this.diagram) {
			this.diagram.clearSelection();
			this.diagram.removeDiagramListener("ChangedSelection", this.changedSelectionListener);
			this.diagram.removeDiagramListener("SelectionMoved", this.selectionMovedListener);
			this.diagram.removeDiagramListener("PartResized", this.partResizedListener);
		}
		this.clearDiagram();

	}

	changedSelectionListener(e) {
		//override this method to use change selection listener
	}

	selectionMovedListener(e) {

		//override this method to use selection Moved Listener
	}

	partResizedListener(e) {
		//override this method to use part Resized Listener
	}


	_initGoJsDiagram() {

		let diagramDiv = this.shadowRoot.getElementById("gojsDiagram");

		if (diagramDiv === null) {
			return; //diagramDiv is not loaded yet
		}

		this.diagram = new go.Diagram(diagramDiv.id,
			{
				"commandHandler.archetypeGroupData": {
					isGroup: this.configuration.group
						, text: this.configuration.text
							, horiz: this.configuration.horiz
								
				},
				"undoManager.isEnabled": this.configuration.isUndoManager,
				"allowZoom": this.configuration.isAllowZoom,
				"allowResize": this.configuration.isAllowZoom,

			});
		this.diagram.allowCopy = this.configuration.isAllowCopy;
		this.diagram.toolManager.draggingTool.mayCopy = function() {
			return false;
		};


	}

	clearDiagram() {
		if (this.diagram) {
			this.diagram.div = null; // Detach the diagram from the div
			this.diagram = null; // Clear the diagram reference
		}
	}


	setContainerScale(newScale) {
		newScale = parseFloat(newScale, 10);
		this.scale = newScale;
	}

	getScale() {
		this.$server.getScale(this.scale);
	}



	addNodeData(node) {
		this.diagram.nodeTemplateMap.add(designer);

		if (this.diagram) {
			this.diagram.model.addNodeData({
				key: node.key,
				category: node.category,
				width: node.width,
				height: node.height,
				text: node.text,
				location: node.location,
			});
		}
	}

	addNodesData(nodes) {
		nodes.forEach(nodeInfo => {
			this.addNodeData(nodeInfo);
		});
	}





	removeNodeData(nodeKey) {
		this.diagram.startTransaction("deleteNodeData");

		let data = this.findNodeDataForKey(nodeKey);

		this.diagram.model.removeNodeData(data);
		this.diagram.commitTransaction("deleteNodeData");
	}

	removeNodesData(nodes) {
		nodes.forEach(nodeInfo => {
			this.removeNodeData(nodeInfo.key);
		});
	}

	findNodeDataForKey(nodeKey) {
		let data = this.diagram.model.findNodeDataForKey(nodeKey);
		return data;
	}




	setDataProperty(data, property, value) {
		this.diagram.model.setDataProperty(data, property, value);
	}

	setNodeWidthProperty(key, width) {
		let data = this.findNodeDataForKey(key);
		width = parseFloat(width);
		this.setDataProperty(data, "width", width);
	}

	setNodesWidthProperty(nodes) {
		nodes.forEach(nodeInfo => {
			this.setNodeWidthProperty(nodeInfo.key, nodeInfo.width);
		});
	}

	setNodeHeightProperty(key, height) {
		let data = this.findNodeDataForKey(key);
		height = parseFloat(height);
		this.setDataProperty(data, "height", height);
	}

	setNodesHeightProperty(nodes) {
		nodes.forEach(nodeInfo => {
			this.setNodeHeightProperty(nodeInfo.key, nodeInfo.height);
		});
	}

	setNodeLocationProperty(key, location) {
		let data = this.findNodeDataForKey(key);
		this.setDataProperty(data, "location", location);
	}

	setNodesLocationProperty(nodes) {
		nodes.forEach(nodeInfo => {
			this.setNodeLocationProperty(nodeInfo.key, nodeInfo.location);
		});
	}

	setNodeDataProperties(key, x, y, width, height) {
		let data = this.findNodeDataForKey(key);
		let location = `${x} ${y}`;
		this.setDataProperty(data, "width", width);
		this.setDataProperty(data, "height", height);
		this.setDataProperty(data, "location", location);
	}

	setNodesDataProperties(nodes) {
		nodes.forEach(node => {
			this.setNodeDataProperties(node);
		});
	}

	getDiagramWidth() {
		let gojsDiagram = this.diagram.div;
		this.diagramWidth = gojsDiagram.offsetWidth;

		this.$server.getWidth(this.diagramWidth);
		return this.diagramWidth;

	}

	getDiagramHeight() {
		let gojsDiagram = this.diagram.div;
		this.diagramHeight = gojsDiagram.offsetHeight;

		this.$server.getHeight(this.diagramHeight);
		return this.diagramHeight;
	}

	setNodeVisibility(key, bol) {
		let data = this.findNodeDataForKey(key);
		this.setDataProperty(data, "visible", bol);

	}


	addNodeTemplateMap(templateName) {
		//override this method to make the node template
		this.designer = null //instead of null use your template variable
		console.log(templateName);
	}

	addNodeBorderTemplateMap(templateName) {
		//ovrride this method to draw borders for the nodes
		this.background = null // //instead of null use your template variable
		console.log(templateName);
	}


	findNodeForKey(nodeKey) {
		let node = this.diagram.findNodeForKey(nodeKey);
		return node;
	}

	updateNodeData(nodeKey, newData) {
		this.diagram.startTransaction('update node data');
		let node = this.findNodeDataForKey(nodeKey);
		if (node !== null) {
			this.diagram.model.assignAllDataProperties(node, newData);
		}
		this.diagram.commitTransaction('update node data');
	}

	makeDiagramImage(color) {
		let imgData = this.diagram.makeImageData({
			scale: 1,
			background: color,
		});
		console.log('Image data URL:', imgData);
	}

	removeAll(){
		 this.diagram.startTransaction("Remove all nodes");
		 this.diagram.model.nodeDataArray = [];
		 this.diagram.commitTransaction("Remove all nodes");
	}

	addLayer(layer) {
		this.diagram.addLayer(layer);
	}

	addLayerAfter(newLayer, existingLayer) {
		this.diagram.addLayerAfter(newLayer, existingLayer);
	}

	addLayerBefore(newLayer, existingLayer) {
		this.diagram.addLayerBefore(newLayer, existingLayer);
	}

	addModelChangedListener(listener) {
		this.diagram.addModelChangedListener(listener);
	}

	alignDocument(alignment) {
		this.diagram.alignDocument(alignment);
	}

	attach(htmlDiv) {
		this.diagram.attach(htmlDiv);
	}

	centerRect(rect) {
		this.diagram.centerRect(rect);
	}

	clear() {
		this.diagram.clear();
	}

	clearHighlighteds() {
		this.diagram.clearHighlighteds();
	}

	clearSelection() {
		this.diagram.clearSelection();
	}

	commit() {
		this.diagram.commit();
	}

	commitTransaction(name) {
		this.diagram.commitTransaction(name);
	}

	computeBounds(parts) {
		return this.diagram.computeBounds(parts);
	}

	computeMove(parts, offsetX, offsetY, check) {
		let x = offsetX, y = offsetY;
		if (typeof offsetX === "string") {
			x = offsetX.parseFLoat();
		}
		if (typeof offsetY === "string") {
			y = offsetY.parseFLoat();
		}
		return this.diagram.computeMove(parts, x, y, check);
	}

	computePartsBounds(parts) {
		return this.diagram.computePartsBounds(parts);
	}

	copyParts(parts, location, shift) {
		return this.diagram.copyParts(parts, location, shift);
	}

	delayInitialization(func) {
		this.diagram.delayInitialization(func);
	}

	ensureBounds() {
		this.diagram.ensureBounds();
	}

	findLayer(name) {
		return this.diagram.findLayer(name);
	}

	findLinkForData(data) {
		return this.diagram.findLinkForData(data);
	}

	findLinkForKey(key) {
		return this.diagram.findLinkForKey(key);
	}

	findLinksByExample(data) {
		return this.diagram.findLinksByExample(data);
	}

	findNodeForData(data) {
		return this.diagram.findNodeForData(data);
	}

	findNodesByExample(data) {
		return this.diagram.findNodesByExample(data);
	}

	findObjectAt(point, navig, selector) {
		return this.diagram.findObjectAt(point, navig, selector);
	}

	findObjectsAt(point, navig, selector) {
		return this.diagram.findObjectsAt(point, navig, selector);
	}

	findObjectsIn(rect, navig, selector) {
		return this.diagram.findObjectsIn(rect, navig, selector);
	}

	findObjectsNear(rect, navig, selector) {
		return this.diagram.findObjectsNear(rect, navig, selector);
	}

	findPartAt(point, navig, selector) {
		return this.diagram.findPartAt(point, navig, selector);
	}

	findPartForData(data) {
		return this.diagram.findPartForData(data);
	}

	findPartForKey(key) {
		return this.diagram.findPartForKey(key);
	}

	findPartsAt(point, navig, selector) {
		return this.diagram.findPartsAt(point, navig, selector);
	}

	findPartsIn(rect, navig, selector) {
		return this.diagram.findPartsIn(rect, navig, selector);
	}

	findPartsNear(rect, navig, selector) {
		return this.diagram.findPartsNear(rect, navig, selector);
	}

	findRouter(name) {
		return this.diagram.findRouter(name);
	}

	findTopLevelGroups() {
		return this.diagram.findTopLevelGroups();
	}

	findTreeRoots() {
		return this.diagram.findTreeRoots();
	}

	focus() {
		this.diagram.focus();
	}

	highlight(collection) {
		this.diagram.highlight(collection);
	}

	highlightCollection(collection) {
		this.diagram.highlightCollection(collection);
	}

	layoutDiagram(restart) {
		this.diagram.layoutDiagram(restart);
	}

	makeImageData(options) {
		return this.diagram.makeImageData(options);
	}

	makeSvg(options) {
		return this.diagram.makeSvg(options);
	}

	moveParts(parts, offsetX, offsetY, check) {
		let x = offsetX, y = offsetY;
		if (typeof offsetX === "string") {
			x = offsetX.parseFLoat();
		}
		if (typeof offsetY === "string") {
			y = offsetY.parseFLoat();
		}
		this.diagram.moveParts(parts, x, y, check);
	}

	rebuildParts(parts) {
		this.diagram.rebuildParts(parts);
	}

	remove(parts) {
		this.diagram.remove(parts);
	}

	removeLayer(layer) {
		this.diagram.removeLayer(layer);
	}

	removeModelChangedListener(listener) {
		this.diagram.removeModelChangedListener(listener);
	}

	removeParts(parts) {
		this.diagram.removeParts(parts);
	}

	requestUpdate() {
		this.diagram.requestUpdate();
	}

	rollbackTransaction() {
		this.diagram.rollbackTransaction();
	}

	scroll(offsetX, offsetY) {
		let x = offsetX, y = offsetY;
		if (typeof offsetX === "string") {
			x = offsetX.parseFLoat();
		}
		if (typeof offsetY === "string") {
			y = offsetY.parseFLoat();
		}
		this.diagram.scroll(x, y);
	}

	scrollToRect(rect) {
		this.diagram.scrollToRect(rect);
	}

	select(part) {
		this.diagram.select(part);
	}

	selectCollection(parts) {
		this.diagram.selectCollection(parts);
	}

	set(prop, value) {
		this.diagram.set(prop, value);
	}

	setDivBackground(color) {
		this.diagram.setDivBackground(color);
	}

	setProperties(props) {
		this.diagram.setProperties(props);
	}

	startTransaction(name) {
		this.diagram.startTransaction(name);
	}

	transformDocToView(point) {
		return this.diagram.transformDocToView(point);
	}

	transformViewToDoc(point) {
		return this.diagram.transformViewToDoc(point);
	}

	updateAllRelationshipsFromData() {
		this.diagram.updateAllRelationshipsFromData();
	}

	updateAllTargetBindings() {
		this.diagram.updateAllTargetBindings();
	}

	updateAllThemeBindings() {
		this.diagram.updateAllThemeBindings();
	}

	zoomToFit() {
		this.diagram.zoomToFit();
	}

	zoomToRect(rect) {
		this.diagram.zoomToRect(rect);
	}

	fromDiv(div) {
		return go.Diagram.fromDiv(div);
	}

	isUsingDOM() {
		return go.Diagram.isUsingDOM();
	}

	useDOM() {
		go.Diagram.useDOM();
	}







	static get is() {

		return 'go-js';
	}

}

customElements.define(Gojs.is, Gojs);



