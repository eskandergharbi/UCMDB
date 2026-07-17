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
import com.nettom.ace.ucmdb.domain.model.view.network.InvGsmCell;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;

public class GsmCellEditComponent extends AbstractAceElementEditComponent<InvGsmCell> {

	private static final long serialVersionUID = 1L;

	private static final String CELL_NAME = getTranslation("ucmdb.page.tab.cell.name");
	private static final String OBJECT_ID = getTranslation("ucmdb.view.object.id");
	private static final String CID = getTranslation("ucmdb.page.tab.cid");
	private static final String CELL_TECHNOLOGY = getTranslation("ucmdb.page.tab.cell.technology");
	private static final String NODE_ID = getTranslation("ucmdb.page.tab.node.id");
	private static final String PARENT_SITE_ID = getTranslation("ucmdb.page.tab.parent.site.id");
	private static final String SELECT_CELL_PROPERTIES = getTranslation("ucmdb.page.tab.threeg.select.cell.properties");

	HorizontalLayout layoutTitle = new HorizontalLayout();
	private TextField cellNameField;
	private TextField objectIdField;
	private TextField cIdField;
	private TextField cellTechnologyField;
	private TextField nodeIdField;
	private TextField parentSiteIdField;
	private HorizontalLayout sacLayout;

	public GsmCellEditComponent(GMapOverlay googleMapOverlay, String elementObjectId, String cellName) {
		super(UcmdbServiceProvider.getInstance().getInvGsmCellService(), cellName, PossibleNodeType.BTS,
				elementObjectId);
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.GSMCell;
	}

	@Override
	protected Component getElementPropertiesLayout() {

		super.getElementPropertiesLayout();
		H3 title = new H3();
		TextField id = new TextField("id");
		id.setVisible(false);

		TextField elementId = new TextField("Element Id");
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
		sacLayout.setAlignItems(FlexComponent.Alignment.CENTER);
		sacLayout.setWidthFull();
		sacLayout.setAlignSelf(FlexComponent.Alignment.CENTER, sacHr);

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

		invElementBinder.forField(id).bind(InvGsmCell::getId, (invGsmCell, value) -> {
			if (!"".equals(value.trim()))
				invGsmCell.setId(value.trim());
		});

		invElementBinder.forField(cellNameField).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServiceProvider.getInstance().getInvGsmCellService().validateName(id.getValue(), value);
				return ValidationResult.ok();
			} catch (Exception ex) {
				return ValidationResult.error(ex.getMessage());
			}

		}).bind(InvGsmCell::getCellName, InvGsmCell::setCellName);
		
		invElementBinder.forField(objectIdField).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServiceProvider.getInstance().getInvGsmCellService().validateObjectId(id.getValue(), value);
				return ValidationResult.ok();
			} catch (Exception ex) {
				return ValidationResult.error(ex.getMessage());
			}

		}).bind(InvGsmCell::getObjectId, InvGsmCell::setObjectId);
		
		invElementBinder.forField(cIdField).asRequired().bind(InvGsmCell::getElementNodeId, InvGsmCell::setElementNodeId);
		elementDetailsLayout.add(layoutTitle);
		elementPropertiesformLayout.add(sacLayout);
		elementPropertiesformLayout.setColspan(sacLayout, 3);
		elementPropertiesformLayout.add(cellNameField, objectIdField, cIdField, cellTechnologyField, nodeIdField,
				parentSiteIdField);

		cellTechnologyField.setValue(CellTechnology.GSM.toString());
		nodeIdField.setValue(neObjectId);
		parentSiteIdField.setValue(this.editedElement.getParent().getSiteObjectId());

		editedElement.setCellTechnology(CellTechnology.GSM);
		editedElement.setNodeId(nodeIdField.getValue());
		editedElement.getParent().setSiteId(parentSiteIdField.getValue());

		return elementDetailsLayout;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		UcmdbServiceProvider.getInstance().getInvGsmCellService().save(editedElement);
		this.forcePageLeaving = true;
		UcmdbUIUtils.navigateToCellEditForm("inv/"+AppRouteConstant.BTS_GSM_CELL_EDIT,this.editedElement.getParent().getObjectId(),this.editedElement.getCellName());
	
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
	protected InvGsmCell loadElement(String elementObjectId) {
		InvBts bts = null;
		bts = UcmdbServiceProvider.getInstance().getInvBtsService().findByObjectIdAndVersionId(neObjectId,
				getSelectedVersionId());
         if(bts==null)
			{
        	 UcmdbUIUtils.navigate("error/not-found");
			}
		if (elementObjectId != null && !elementObjectId.isEmpty()) {

			editedElement = UcmdbServiceProvider.getInstance().getInvGsmCellService()
					.findByCellNameAndBtsId(elementObjectId, bts.getId());

			editedElement.setVersionId(bts.getVersionId());
		} else {
			this.editedElement = new InvGsmCell();
			this.isEditView = false;
			this.editedElement.setVersionId(getSelectedVersionId());
		}

		editedElement.setParent(bts);
		editedElement.setBtsId(bts.getId());
		invElementBinder = new Binder<>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

}
