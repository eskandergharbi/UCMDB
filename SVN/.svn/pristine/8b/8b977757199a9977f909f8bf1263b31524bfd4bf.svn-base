package com.nettom.ace.ucmdb.ui.form;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell.DuplexMode;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLteCell;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.service.view.InvTrackingAreaService;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class FourGCellEditComponent extends AbstractAceElementEditComponent<InvLteCell> {
	private static final long serialVersionUID = 1L;

	private static final String CELL_NAME = getTranslation("ucmdb.page.tab.cell.name");
	private static final String OBJECT_ID = getTranslation("ucmdb.view.object.id");
	private static final String CID = getTranslation("ucmdb.page.tab.cid");
	private static final String CELL_TECHNOLOGY = getTranslation("ucmdb.page.tab.cell.technology");
	private static final String NODE_ID = getTranslation("ucmdb.page.tab.node.id");
	private static final String PARENT_SITE_ID = getTranslation("ucmdb.page.tab.parent.site.id");
	private static final String SELECT_CELL_PROPERTIES = getTranslation("ucmdb.page.tab.threeg.select.cell.properties");
	private static final String TAC = getTranslation("ucmdb.view.threegcell.tac");
	private static final String CELL_DUPLEXING_MODE = getTranslation("ucmdb.view.threeg.cell.duplexing.mode");

	HorizontalLayout layoutTitle = new HorizontalLayout();
	private TextField cellNameField;
	private TextField objectIdField;
	private TextField cIdField;
	private TextField cellTechnologyField;
	private TextField nodeIdField;
	private TextField parentSiteIdField;
	private HorizontalLayout sacLayout;
	private ComboBox<InvTrackingArea> tacCombo;
	private ComboBox<DuplexMode> cellDuplexingModeCombo;
	private InvTrackingAreaService invTacService;

	public FourGCellEditComponent(GMapOverlay googleMapOverlay, String elementObjectId, String cellName) {
		super(UcmdbServiceProvider.getInstance().getInvLteCellService(), cellName, PossibleNodeType.eNodeB,
				elementObjectId);
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.LteCellBean;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		invTacService = UcmdbServiceProvider.getInstance().getInvTrackingAreaService();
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

		tacCombo = new ComboBox<InvTrackingArea>(TAC);
		tacCombo.setWidthFull();

		List<InvTrackingArea> tacLst = new ArrayList<>();

		for (InvTrackingArea tac : invTacService.findByVersionId(getSelectedVersionId()))
			tacLst.add(tac);

		tacCombo.setItems(tacLst);
//		tacCombo.setItems(tacLst.stream().map(o -> o.getName()).collect(Collectors.toList()));
		tacCombo.setItemLabelGenerator(new ItemLabelGenerator<InvTrackingArea>() {
			/**
			 * 
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(InvTrackingArea item) {
				if (item != null && item.getName() != null)
					return item.getName();

				return "";
			}
		});

		cellDuplexingModeCombo = new ComboBox<DuplexMode>(CELL_DUPLEXING_MODE);
		cellDuplexingModeCombo.setWidthFull();
		cellDuplexingModeCombo.setItems(DuplexMode.FDD);

		invElementBinder.forField(cellNameField).asRequired().bind(InvLteCell::getName, InvLteCell::setName);
		invElementBinder.forField(objectIdField).asRequired().bind(InvLteCell::getObjectId, InvLteCell::setObjectId);
		invElementBinder.forField(cIdField).bind(InvLteCell::getElementNodeId, InvLteCell::setElementNodeId);
		invElementBinder.forField(tacCombo).asRequired().bind(InvLteCell::getTrackingAreaValue, InvLteCell::setTrackingAreaValue);
		invElementBinder.forField(cellDuplexingModeCombo).bind(invLteCell -> {
			if (invLteCell.getCellDuplexingMode() != null)
				return invLteCell.getCellDuplexingMode();
			return DuplexMode.FDD;
		}, InvLteCell::setCellDuplexingMode);

		invElementBinder.forField(cellTechnologyField).bind(
				inv -> inv.getCellTechnology() != null ? inv.getCellTechnology().toString() : "",
				(inv, val) -> inv.setCellTechnology(CellTechnology.valueOf(val)));

		invElementBinder.forField(nodeIdField).bind(InvLteCell::getEnodeb, InvLteCell::setEnodeb);

		invElementBinder.forField(parentSiteIdField)
				.bind(inv -> inv.getParent() != null ? inv.getParent().getSiteObjectId() : "", (inv, val) -> {
					if (inv.getParent() != null) {
						inv.getParent().setSiteObjectId(val);
					}
				});

		elementDetailsLayout.add(layoutTitle);
		elementPropertiesformLayout.add(sacLayout);
		elementPropertiesformLayout.setColspan(sacLayout, 3);
		elementPropertiesformLayout.add(cellNameField, objectIdField, cIdField, cellTechnologyField, nodeIdField,
				parentSiteIdField, tacCombo, cellDuplexingModeCombo);

		cellTechnologyField.setValue(CellTechnology.LTE.toString());
		nodeIdField.setValue(neObjectId);
		parentSiteIdField.setValue(this.editedElement.getParent().getSiteObjectId());

		return elementDetailsLayout;
	}

	@Override
	protected void saveAction() throws UcmdbException, UcmdbWarning {
		this.editedElement.setFollowedAttributes(AuthenticationUtils.getUserName(), LocalDateTime.now());
		UcmdbServiceProvider.getInstance().getInvLteCellService().save(editedElement);
		this.forcePageLeaving = true;
		UcmdbUIUtils.navigateToCellEditForm("inv/"+AppRouteConstant.ENODEB_FourG_CELL_EDIT,this.editedElement.getParent().getObjectId(),this.editedElement.getName());
	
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
	protected InvLteCell loadElement(String elementObjectId) {
		InvENodeB enodeB = null;
		enodeB = UcmdbServiceProvider.getInstance().getInvENodeBService().findByObjectIdAndVersionId(neObjectId,
				getSelectedVersionId());

		if (elementObjectId != null && !elementObjectId.isEmpty()) {

			editedElement = UcmdbServiceProvider.getInstance().getInvLteCellService()
					.findByCellNameAndENodeBId(elementObjectId, enodeB.getId());

			editedElement.setVersionId(enodeB.getVersionId());
		} else {
			this.editedElement = new InvLteCell();
			this.isEditView = false;
			this.editedElement.setVersionId(getSelectedVersionId());
			this.editedElement.setCellTechnology(CellTechnology.LTE);
			this.editedElement.setCellDuplexingMode(DuplexMode.FDD);
		}

		editedElement.setParent(enodeB);
		invElementBinder = new Binder<>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public Binder<InvLteCell> getBinder() {
		return invElementBinder;
	}
}
