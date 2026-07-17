import * as go from 'gojs';
import { Gojs } from './gojs.js';

/**
 * 
 * 
 * @author Idib

 */

export class PhysicalConfigurationGoJs extends Gojs {




	static get properties() {
		return {

			i: {
				type: Number,
				value: 0
			},

			parent: {
				type: Object,
				value: null,
			},

			nodeTemplate: {
				type: Object,
				value: null,
			},


		};

	}


	connectedCallback() {
		super.connectedCallback();
/*this.style.width = "100%";
this.style.height = "100%";
this.diagram.div.style.width = "100%";
this.diagram.div.style.height = "100%";*/
		if (!this.initialized) {
			this.initialized = true;
			return;
		}
		this.diagram.scale = 1.4;

		this.diagram.initialContentAlignment = go.Spot.TopLeft,
			this.diagram.requestUpdate();

		this.diagram.addDiagramListener("ViewportBoundsChanged", function(e) {
			let diagram = e.diagram;
			let currentScale = diagram.scale;
			console.log("Zoom level changed: " + currentScale);
		});
		//
		//		this.diagram.addDiagramListener("InitialLayoutCompleted", function(e) {
		//			console.log("Diagram layout completed.");
		//		});
		//
		//		// Logging for node data changes
		//		this.diagram.addModelChangedListener(function(e) {
		//			if (e.isTransactionFinished) {
		//				console.log("Transaction completed:", e);
		//			}
		//		});


	}

	disconnectedCallback() {
		super.disconnectedCallback();


	}


	changedSelectionListener(e) {
		console.log(e);

	}

	selectionMovedListener(e) {
		console.log(e);

	}


	partResizedListener(e) {
		console.log(e);

	}

	addDesigner(designer) {
		this.diagram.nodeTemplateMap.add(designer);
	}


	addNodeTemplateMap(templateName) {
		let $ = go.GraphObject.make;
		let template = this.nodeTemplate;
		let lineAlignment = template.alignmentLine.split(" ");
		let xLineAlignment = parseInt(lineAlignment[0]);
		let yLineAlignment = parseInt(lineAlignment[1]);

		let lineAlignmentFocus = template.alignmentFocusLine.split(" ");
		let xLineAlignmentFocus = parseInt(lineAlignmentFocus[0]);
		let yLineAlignmentFocus = parseInt(lineAlignmentFocus[1]);
/*function showContextMenu(e, obj) {
 
   const node = obj.part; // Get the node
                                    if (!node) return;

                                    const nodeData = node.data; // Whole node data
                                    console.log("Console B (Node Data):", nodeData);

                                    const buttonData = obj.data; // Specific button data
                                    console.log("Console C (Button Data):", buttonData);
  const existingMenu = document.getElementById("contextMenu");
  if (existingMenu) {
    existingMenu.remove();
  }
  const options = buttonData.hasShelf
    ? ["Remove Shelf", "Move Shelf", "Customizable Configuration", "Show Asset Tracking"] : ["Add Shelf"] 
    ;

  let menu = document.createElement("div");
  menu.id = "contextMenu"; 
  menu.style.position = "absolute";
  menu.style.left = e.viewPoint.x + "px";
  menu.style.top = e.viewPoint.y + "px";
  menu.style.background = "gray";
  menu.style.border = "1px solid black";
  menu.style.padding = "5px";
  menu.style.zIndex = "9999";
menu.style.boxShadow = "0px 4px 6px rgba(0, 0, 0, 0.1)"; 
 menu.style.pointerEvents = "auto";  // Ensure the menu is clickable
  
  // Disable pointer events on other elements while menu is open
  document.body.style.pointerEvents = "none";
requestAnimationFrame(() => {
  document.body.appendChild(menu);
}); 
 options.forEach(option => {
    let item = document.createElement("div");
    item.textContent = option;
    item.style.padding = "5px";
    item.style.cursor = "pointer";
  item.style.pointerEvents = "auto";  // Ensure each item is clickable
    item.addEventListener("click", () => {
	const myComponent = document.querySelector('physical-configuration-go');
	  if (myComponent) {
     if (option === "Add Shelf") {
        myComponent.dispatchEvent(new CustomEvent('add-shelf', {
            detail: { nodeData:nodeData, buttonData: buttonData},
            bubbles: true,
            composed: true
        }));
      
	}else if(option === "Remove Shelf") {
		
	}
     diagram.startTransaction("Modify Shelf");

      // Toggle shelf status
      if (option === "Add Shelf") {
        diagram.model.setDataProperty(nodeData, "hasShelf", true);
      } else if (option === "Remove Shelf") {
        diagram.model.setDataProperty(nodeData, "hasShelf", false);
      }

      diagram.commitTransaction("Modify Shelf");  // ✅ Refresh UI

      menu.remove();
 // Restore pointer events after menu is closed
      document.body.style.pointerEvents = "auto";
}
    });

    menu.appendChild(item);
  });

  document.body.appendChild(menu);

  document.addEventListener("click", function closeMenu(event) {
    if (!menu.contains(event.target)) {
      menu.remove();
       // Restore pointer events after menu is closed
      document.body.style.pointerEvents = "auto";
      document.removeEventListener("click", closeMenu);
    }
  });
}*/
	let genericPhysicalConfiguration = this.diagram.nodeTemplateMap.add(templateName,
			$(go.Node, "Auto",

				{
					selectionAdorned: template.selectionAdorned, // Disable selection adornment
					movable: template.movable,       // Prevent nodes from being moved
					resizable: template.resizable,
				},



				new go.Binding("location", "location", go.Point.parse).makeTwoWay(go.Point.stringify),
				new go.Binding("visible", "visible"),
				new go.Binding("toRu", "toRu"),
				new go.Binding("fromRu", "fromRu"),
				new go.Binding("text", "text"),

				{ resizable: false }, // Make the node unresizable

				$(go.Panel, "Spot", // Use Spot panel to place buttons at the desired position
					$(go.Shape, "Rectangle",
						new go.Binding("height", "height"),
						new go.Binding("width", "width"),
						{
							height: template.height,
							fill: template.fill, // Change the background color to white
							stroke: template.stroke, // Border color
							strokeWidth: template.strokeWidth, // Stroke width
							stretch: go.GraphObject.Fill,
						}
					),

					$(go.Shape, "LineV",
						{
							stroke: template.strokeLine, // Line color
							strokeWidth: template.strokeWidthLine, // Line width
							alignment: new go.Spot(xLineAlignment, yLineAlignment), // Start at (20, 0)
							alignmentFocus: new go.Spot(xLineAlignmentFocus, yLineAlignmentFocus), // Align the start point to (20, 0)
							stretch: go.GraphObject.Vertical, // Stretch the line vertically
							width: template.widthLine,
						},
					),
					$(go.Panel, "Vertical",

						{
							alignment: new go.Spot(0, 0), // Align to top-left corner inside the rectangle
							alignmentFocus: go.Spot.TopLeft, // Focus on the top-left corner
							cursor: template.cursorButton,

							itemTemplate:
								$(go.Panel, "Auto",

									$(go.Shape, "Rectangle", // Shape of the button
										{

											width: template.widthButton,
											height: template.heightButton,
											//margin: new go.Margin(margin.top, margin.right, margin.buttom, margin.left),

										}, // Set button size and margin

										new go.Binding("fill", "color"), // Bind button color if needed
										new go.Binding("width", "width"),
										new go.Binding("height", "height"),
										new go.Binding("margin", "margin"),


									),
									$(go.TextBlock, // Place the text block within the button
										new go.Binding("text", "text"), // Bind text to display
										{
											margin: template.marginText, // Margin inside the button
											stroke: template.strokText, // Text color
											font: template.fontText, // Font settings
											alignment: go.Spot.Center // Center the text within the button
										},

									),

								
                            {
                                click: function(e, obj) {
                                    const node = obj.part; // Get the node
                                    if (!node) return;

                                    const nodeData = node.data; // Whole node data
                                    console.log("Console B (Node Data):", nodeData);

                                    const buttonData = obj.data; // Specific button data
                                    console.log("Console C (Button Data):", buttonData);
  	const myComponent = document.querySelector('physical-configuration-go');
 const viewPoint = e.viewPoint;
                    
	  if (myComponent) {
		myComponent.dispatchEvent(new CustomEvent('add-shelf', {
            detail: { nodeData:nodeData, buttonData: buttonData,x: viewPoint.x, y: viewPoint.y },
            bubbles: true,
            composed: true
        }));
                                }}
                            }
                        )
                    },
						
						new go.Binding("itemArray", "buttons") // Ensure correct binding
					)
				)
			)
		);


		this.designer = genericPhysicalConfiguration;
	}


	generateButtons(node) {
		let buttons = [];

		if (node.ruButtons && node.ruButtons.length > 0) {
			// Loop through the ruButtons array from the node
			node.ruButtons.forEach(ruButton => {
				let button = {
					color: ruButton.buttonColor, // Use the color from ruButton or default
					text: ruButton.buttonText, // Use the text from ruButton
					height: ruButton.buttonHeight, // Use the height from ruButton or default
					margin: new go.Margin(
						ruButton.buttonMarginTop,
						ruButton.buttonMarginRight,						ruButton.buttonMarginButtom,
						ruButton.buttonMarginLeft ,
					) // Use the margins from ruButton
				};
				buttons.push(button);

			});
		}

		return buttons;
	}



	addNodeData(node) {
		this.diagram.nodeTemplateMap.add(this.designer);
		if (this.diagram) {
			this.diagram.model.addNodeData({
				key: node.key,
				category: node.category,
				width: node.width,
				height: node.height,
				location: node.location,
				toRu: node.toRu,
				fromRu: node.fromRu,
				buttons: this.generateButtons(node) || [],
			});

		}
	}


	getParentNode(node) {
		this.parent = node;

		let x, y, height, width;
		x = (node.x * this.getDiagramWidth()) / 100;
		y = (node.y * this.getDiagramHeight()) / 100;
		height = (node.width * this.getDiagramHeight()) / 100;
		width = (node.height * this.getDiagramWidth()) / 100;

		this.setNodeDataProperties(node.key, x, y, width, height);
	}


	updateDiagramDimensions() {

		this.diagramWidth = this.getDiagramWidth();
		this.diagramHeight = this.getDiagramHeight();

		// Return dimensions as an array
		return [this.diagramWidth, this.diagramHeight];

	}

	setNodeDataProperties(node) {
		super.setNodeDataProperties(node);
	}

	handleButtonClick(buttonIndex, node) {
		console.log("clicked", buttonIndex, node);
	}


	setDiagramScale(width, height) {
	/*	if (this.diagram) {
		console.log("width",super.getDiagramWidth());
		let scale;
		let fit = (0.04 * (super.getDiagramWidth() / width));
		if (width < super.getDiagramWidth()) {
			scale = (super.getDiagramWidth() / width) - fit;
		} else {
			scale = (width / super.getDiagramWidth()) - fit;
		}

		this.diagram.scale = scale;
		this.diagram.requestUpdate();
		}*/
	}





	static get is() {

		return 'physical-configuration-go';
	}

}

customElements.define(PhysicalConfigurationGoJs.is, PhysicalConfigurationGoJs);



