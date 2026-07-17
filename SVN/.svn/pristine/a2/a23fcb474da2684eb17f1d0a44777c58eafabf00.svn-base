package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvServiceArea;
import com.nettom.ace.ucmdb.domain.service.view.InvServiceAreaService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

public class ThreeGSacForm extends CommonEditForm<InvServiceArea> {

	private static final long serialVersionUID = 1L;

	private static final String SAC_NAME = getTranslation("ucmdb.page.tab.threeg-sac-name");
	private static final String SAC_ID = getTranslation("ucmdb.page.tab.threeg-sac-id");
	private static final String LAC = getTranslation("ucmdb.page.tab.threeg-lac");
	private static final String SELECT_SAC_PROPERTIES = getTranslation("ucmdb.page.tab.threeg.select.sac.properties");
	private static final String NEW = getTranslation("ucmdb.views.new");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");
	private static final String THREEG_SAC = getTranslation("ucmdb.view.threeg.sac");
	
	HorizontalLayout layoutTitle = new HorizontalLayout();
	private TextField sacNameField;
	private TextField sacIdField;
	private TextField lacField;
	private HorizontalLayout sacLayout;
	H3 title = new H3();

	public ThreeGSacForm(InvServiceAreaService service) {
		super();

		TextField id = new TextField("id");
		id.setVisible(false);
 		
		TextField elementId = new TextField("Element Id");
		elementId.setVisible(false);

		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.add(title);
		
		sacLayout = new HorizontalLayout();
		H4 sacTitle = new H4(SELECT_SAC_PROPERTIES);
		Hr sacHr = new Hr();
		sacHr.setWidth("75%");
		
		sacLayout.add(sacTitle, sacHr);
		sacLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		sacLayout.setWidthFull();
		
		sacNameField = new TextField(SAC_NAME);
		sacNameField.setWidthFull();
		sacNameField.setEnabled(false);
		
		sacIdField = new TextField(SAC_ID);
		sacIdField.setWidthFull();
		
		sacIdField.addValueChangeListener(listener -> {
			if(listener.getValue() != null)
				sacNameField.clear();
				sacNameField.setValue(listener.getValue());
		});
		
		lacField = new TextField(LAC);
		lacField.setWidthFull();
		lacField.setEnabled(false);

		binder.forField(sacNameField).asRequired().bind(InvServiceArea::getName, InvServiceArea::setName);
		binder.forField(sacIdField).asRequired().bind(InvServiceArea::getObjectId, InvServiceArea::setObjectId);
//		binder.forField(lacField).asRequired().bind(InvServiceArea::getId, InvServiceArea::setId);
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public void setItem(InvServiceArea item, String id) {
		this.removeAll();
		if (item.getId() == null)
			title.setText(NEW + " " + THREEG_SAC);
		else
			title.setText(EDIT + " " + THREEG_SAC);
		
		this.add(layoutTitle, 2);
		this.add(sacLayout, 2);
		this.add(sacNameField, sacIdField, lacField);

		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		item.setLac(id);
		lacField.setValue(id);
	}

	public InvServiceArea getItem(InvServiceArea item, String elementId) {
		if (item != null) {
			item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		}
		return item;
	}
}