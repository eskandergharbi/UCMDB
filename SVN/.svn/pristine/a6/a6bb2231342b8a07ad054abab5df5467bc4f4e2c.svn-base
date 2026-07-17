package com.nettom.ace.ucmdb.ui.form;

import java.util.Arrays;
import java.util.List;

import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;

public class ThreeGCellEditComponent extends AbstractAceElementEditComponent<InvThreeGCell> {

	private static final long serialVersionUID = 1L;

	private static final String CELL_NAME = getTranslation("ucmdb.page.tab.cell.name");
	private static final String OBJECT_ID = getTranslation("ucmdb.view.object.id");
	private static final String CID = getTranslation("ucmdb.page.tab.cid");
	private static final String CELL_TECHNOLOGY = getTranslation("ucmdb.page.tab.cell.technology");
	private static final String NODE_ID = getTranslation("ucmdb.page.tab.node.id");
	private static final String PARENT_SITE_ID = getTranslation("ucmdb.page.tab.parent.site.id");
	private static final String SELECT_CELL_PROPERTIES = getTranslation("ucmdb.page.tab.threeg.select.cell.properties");
	private static final String NEW = getTranslation("ucmdb.views.new");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");
	private static final String THREEG_CELL = getTranslation("ucmdb.view.threegcell.number");

	HorizontalLayout layoutTitle = new HorizontalLayout();
	private TextField cellNameField;
	private TextField objectIdField;
	private TextField cIdField;
	private TextField cellTechnologyField;
	private TextField nodeIdField;
	private TextField parentSiteIdField;
	private HorizontalLayout sacLayout;

	public ThreeGCellEditComponent(GMapOverlay googleMapOverlay, String elementObjectId, String cellName) {
		super(UcmdbServiceProvider.getInstance().getInvThreeGCellService(), cellName, PossibleNodeType.NodeB,
				elementObjectId);
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.ThreeGCell;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		H3 title = new H3();

		TextField id = new TextField("id");
		TextField elementId = new TextField("Element Id");

		id.setVisible(false);
		elementId.setVisible(false);

		layoutTitle = new HorizontalLayout();
		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.add(title);

		sacLayout = new HorizontalLayout();
		H4 sacTitle = new H4(SELECT_CELL_PROPERTIES);
		sacTitle.getElement().getStyle().set("marginRight", "10px");
		Hr sacHr = new Hr();
		sacHr.getElement().getStyle().set("flexGrow", "1");
		sacHr.setWidth("75%");

		sacLayout.add(sacTitle, sacHr);
		sacLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		sacLayout.setWidthFull();

		cellNameField = new TextField(CELL_NAME);
		cellNameField.setWidthFull();

		objectIdField = new TextField(OBJECT_ID);
		objectIdField.setWidthFull();

		cIdField = new TextField(CID);
		cIdField.setWidthFull();

		cellTechnologyField = new TextField(CELL_TECHNOLOGY);
		cellTechnologyField.setWidthFull();
		cellTechnologyField.setEnabled(false);

		nodeIdField = new TextField(NODE_ID);
		nodeIdField.setWidthFull();
		nodeIdField.setEnabled(false);

		parentSiteIdField = new TextField(PARENT_SITE_ID);
		parentSiteIdField.setWidthFull();
		parentSiteIdField.setEnabled(false);

		if (editedElement != null) {
			invElementBinder.readBean(editedElement);
		}

		invElementBinder.forField(id).bind(InvThreeGCell::getId, (invThreeGCell, value) -> {
			if (!"".equals(value.trim()))
				invThreeGCell.setId(value.trim());
		});

		invElementBinder.forField(cellNameField).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServiceProvider.getInstance().getInvThreeGCellService().validateName(id.getValue(), value);
				return ValidationResult.ok();
			} catch (Exception ex) {
				return ValidationResult.error(ex.getMessage());
			}

		}).bind(InvThreeGCell::getCellName, InvThreeGCell::setCellName);
		
		invElementBinder.forField(objectIdField).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServiceProvider.getInstance().getInvThreeGCellService().validateObjectId(id.getValue(), value);
				return ValidationResult.ok();
			} catch (Exception ex) {
				return ValidationResult.error(ex.getMessage());
			}

		}).bind(InvThreeGCell::getObjectId, InvThreeGCell::setObjectId);
		
		invElementBinder.forField(cIdField).asRequired().bind(InvThreeGCell::getElementNodeId,
				InvThreeGCell::setElementNodeId);

		String x = cellNameField.getValue();
		System.out.println(x);

		elementDetailsLayout.add(layoutTitle);
		elementPropertiesformLayout.add(sacLayout);
		elementPropertiesformLayout.setColspan(sacLayout, 3);
		elementPropertiesformLayout.add(cellNameField, objectIdField, cIdField, cellTechnologyField, nodeIdField,
				parentSiteIdField);

		cellTechnologyField.setValue(CellTechnology.UMTS.toString());
		nodeIdField.setValue(neObjectId);
		parentSiteIdField.setValue(this.editedElement.getParent().getSiteObjectId());

		editedElement.setCellTechnology(CellTechnology.UMTS);
		editedElement.setNodeId(nodeIdField.getValue());
		editedElement.getParent().setSiteId(parentSiteIdField.getValue());

		return elementDetailsLayout;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		UcmdbServiceProvider.getInstance().getInvThreeGCellService().save(this.getEditedElement());
		
		this.forcePageLeaving = true;
		UcmdbUIUtils.navigateToCellEditForm("inv/"+AppRouteConstant.NODEB_THREEG_CELL_EDIT,this.editedElement.getParent().getObjectId(),this.editedElement.getCellName());
	
	}

	@Override
	public boolean includeMap() {
		return false;
	}

	@Override
	protected List<LatLng> getLocations() {
		LatLng latLng = new LatLng();
		latLng.setLat(this.editedElement.getParent().getSiteLat());
		latLng.setLng(this.editedElement.getParent().getSiteLong());
		return Arrays.asList(latLng);

	}

	@Override
	protected InvThreeGCell loadElement(String elementObjectId) {
		InvNodeB nodeB = null;
		nodeB = UcmdbServiceProvider.getInstance().getInvNodeBService().findByObjectIdAndVersionId(neObjectId,
				getSelectedVersionId());

		if (elementObjectId != null && !elementObjectId.isEmpty()) {

			editedElement = UcmdbServiceProvider.getInstance().getInvThreeGCellService()
					.findByCellNameAndNodeBId(elementObjectId, nodeB.getId());

			editedElement.setVersionId(nodeB.getVersionId());
		} else {
			this.editedElement = new InvThreeGCell();
			this.isEditView = false;
			this.editedElement.setVersionId(getSelectedVersionId());
		}

		if (nodeB != null && editedElement.getNodebId() == null)
			editedElement.setNodebId(nodeB.getId());

		editedElement.setParent(nodeB);
		invElementBinder = new Binder<>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

}
