package com.nettom.ace.ucmdb.ui.form;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.network.fourg.ENodeB;
import com.nettom.ace.ucmdb.domain.model.network.fourg.LteCell.DuplexMode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLteCell;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTrackingArea;
import com.nettom.ace.ucmdb.domain.service.network.InvLteCellService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

public class FourGCellForm extends CommonEditForm<InvLteCell> {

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
	private static final String FourG_CELL = getTranslation("ucmdb.view.fourgcell.number");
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
	H3 title = new H3();

	public FourGCellForm(InvLteCellService service) {
		super();

		TextField id = new TextField("id");
		id.setVisible(false);

		TextField elementId = new TextField("Element Id");
		elementId.setVisible(false);

		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.add(title);

		sacLayout = new HorizontalLayout();
		H4 sacTitle = new H4(SELECT_CELL_PROPERTIES);
		Hr sacHr = new Hr();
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

		for (InvTrackingArea tac : UcmdbServiceProvider.getInstance().getInvTrackingAreaService()
				.findAnyMatching(QInvTrackingArea.invTrackingArea.versionId.eq(getSelectedVersionId())))
			tacLst.add(tac);

		tacCombo.setItems(tacLst);

		tacCombo.setItemLabelGenerator(new ItemLabelGenerator<InvTrackingArea>() {
			@Override
			public String apply(InvTrackingArea item) {
				if (item != null)
					return item.getName();
				return "";
			}
		});

		cellDuplexingModeCombo = new ComboBox<DuplexMode>(CELL_DUPLEXING_MODE);
		cellDuplexingModeCombo.setWidthFull();
		cellDuplexingModeCombo.setItems(DuplexMode.FDD);

		binder.forField(cellNameField).asRequired().bind(InvLteCell::getName, InvLteCell::setName);
		binder.forField(objectIdField).asRequired().bind(InvLteCell::getObjectId, InvLteCell::setObjectId);
		//		binder.forField(tacCombo).asRequired().withConverter(
		//				// Converter from InvTrackingArea to String
		//				invTrackingArea -> invTrackingArea != null ? invTrackingArea.getName() : null,
		//				// Converter from String to InvTrackingArea
		//				name -> {
		//					if (name == null) {
		//						return null;
		//					}
		//					return tacCombo.getDataProvider().fetch(new Query<>())
		//							.filter(invTrackingArea -> name.equals(invTrackingArea.getName())).findFirst().orElse(null);
		//				},
		//				// Error message if conversion fails
		//				"Invalid tracking area selected").bind(InvLteCell::getTrackingArea, InvLteCell::setTrackingArea);

		binder.forField(cellDuplexingModeCombo).bind(invLteCell -> {
			if (invLteCell.getCellDuplexingMode() != null)
				return invLteCell.getCellDuplexingMode();
			return DuplexMode.FDD;
		}, InvLteCell::setCellDuplexingMode);
		//		binder.forField(cIdField).asRequired().bind(InvThreeGCell::getObjectId, InvThreeGCell::setObjectId);
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public void setItem(InvLteCell item, String eNodeBId, String parentSiteId) {
		this.removeAll();
		if (item.getId() == null)
			title.setText(NEW + " " + FourG_CELL);
		else
			title.setText(EDIT + " " + FourG_CELL);

		this.add(layoutTitle, 2);
		this.add(sacLayout, 2);
		this.add(cellNameField, objectIdField, cIdField, cellTechnologyField, nodeIdField, parentSiteIdField, tacCombo,
				cellDuplexingModeCombo);

		//		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		//		item.setCellTechnology(cellTechnology);

		if (eNodeBId != null) {
			ENodeB eNodeB = UcmdbServiceProvider.getInstance().getENodeBService().findByObjectIdAndVersionId(eNodeBId,
					getSelectedVersionId());

			if (eNodeB != null && eNodeB.getTddSupported() != null && eNodeB.getTddSupported()) {
				cellDuplexingModeCombo.clear();
				cellDuplexingModeCombo.setItems(DuplexMode.TDD, DuplexMode.FDD);
			}
		}

		cellTechnologyField.setValue(CellTechnology.LTE.toString());
		nodeIdField.setValue(eNodeBId);
		parentSiteIdField.setValue(parentSiteId);
		cIdField.clear();
		tacCombo.clear();

		if (item != null && item.getId() != null) {
			cIdField.setValue(
					UcmdbServiceProvider.getInstance().getCellService().findById(item.getId()).getElementNodeId());
			InvTrackingArea tac = UcmdbServiceProvider.getInstance()
					.getInvTrackingAreaService()
					.findByIdAndVersionId(item.getTrackingArea(), getSelectedVersionId());
			tacCombo.setValue(tac);
		}
	}

	public InvLteCell getItem(InvLteCell item, String elementId) {
		if (item != null) {
			item.setElementNodeId(cIdField.getValue());
			item.setTrackingArea(tacCombo.getValue().getId());
		}
		return item;
	}
}