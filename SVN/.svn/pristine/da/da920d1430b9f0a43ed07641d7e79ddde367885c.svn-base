package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.UserTypes.CellTechnology;
import com.nettom.ace.ucmdb.domain.model.view.network.InvThreeGCell;
import com.nettom.ace.ucmdb.domain.service.view.InvThreeGCellService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

public class ThreeGCellForm extends CommonEditForm<InvThreeGCell> {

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
	H3 title = new H3();

	public ThreeGCellForm(InvThreeGCellService service) {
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

		binder.forField(cellNameField).asRequired().bind(InvThreeGCell::getCellName, InvThreeGCell::setCellName);
		binder.forField(objectIdField).asRequired().bind(InvThreeGCell::getObjectId, InvThreeGCell::setObjectId);
//		binder.forField(cIdField).asRequired().bind(InvThreeGCell::getObjectId, InvThreeGCell::setObjectId);
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public void setItem(InvThreeGCell item, String cellTechnology, String parentSiteId) {
		this.removeAll();
		if (item.getId() == null)
			title.setText(NEW + " " + THREEG_CELL);
		else
			title.setText(EDIT + " " + THREEG_CELL);

		this.add(layoutTitle, 2);
		this.add(sacLayout, 2);
		this.add(cellNameField, objectIdField, cIdField, cellTechnologyField, nodeIdField, parentSiteIdField);

//		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
//		item.setCellTechnology(cellTechnology);

		cellTechnologyField.setValue(CellTechnology.UMTS.toString());
		nodeIdField.setValue(cellTechnology);
		parentSiteIdField.setValue(parentSiteId);
		cIdField.clear();

		if (item != null && item.getId() != null)
			cIdField.setValue(
					UcmdbServiceProvider.getInstance().getCellService().findById(item.getId()).getElementNodeId());
	}

	public InvThreeGCell getItem(InvThreeGCell item, String elementId) {
		if (item != null)
			item.setElementNodeId(cIdField.getValue());

		return item;
	}
}