package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRegistrationArea;
import com.nettom.ace.ucmdb.domain.service.network.threeg.InvRegistrationAreaService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

public class ThreeGUraForm extends CommonEditForm<InvRegistrationArea> {

	private static final long serialVersionUID = 1L;

	private static final String URA_NAME = getTranslation("ucmdb.page.tab.threeg-ura-name");
	private static final String URA_ID = getTranslation("ucmdb.page.tab.threeg-ura-id");
	private static final String RAC = getTranslation("ucmdb.page.tab.threeg-rac");
	private static final String SELECT_URA_PROPERTIES = getTranslation("ucmdb.page.tab.threeg.select.ura.properties");
	private static final String NEW = getTranslation("ucmdb.views.new");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");
	private static final String THREEG_URA = getTranslation("ucmdb.view.threeg.ura");
	
	HorizontalLayout layoutTitle = new HorizontalLayout();
	private TextField uraNameField;
	private TextField uraIdField;
	private TextField racIdField;
	private HorizontalLayout sacLayout;
	H3 title = new H3();

	public ThreeGUraForm(InvRegistrationAreaService service) {
		super();

		TextField id = new TextField("id");
		id.setVisible(false);
 		
		TextField elementId = new TextField("Element Id");
		elementId.setVisible(false);

		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.add(title);
		
		sacLayout = new HorizontalLayout();
		H4 sacTitle = new H4(SELECT_URA_PROPERTIES);
		Hr sacHr = new Hr();
		sacHr.setWidth("75%");
		
		sacLayout.add(sacTitle, sacHr);
		sacLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		sacLayout.setWidthFull();
		
		uraNameField = new TextField(URA_NAME);
		uraNameField.setWidthFull();
		uraNameField.setEnabled(false);
		
		uraIdField = new TextField(URA_ID);
		uraIdField.setWidthFull();
		
		racIdField = new TextField(RAC);
		racIdField.setWidthFull();
		racIdField.setEnabled(false);

		uraIdField.addValueChangeListener(listener -> {
			if(listener.getValue() != null)
				uraNameField.clear();
				uraNameField.setValue(listener.getValue());
		});
		
		binder.forField(uraNameField).asRequired().bind(InvRegistrationArea::getName, InvRegistrationArea::setName);
		binder.forField(uraIdField).asRequired().bind(InvRegistrationArea::getObjectId, InvRegistrationArea::setObjectId);
//		binder.forField(racIdField).asRequired().bind(InvRegistrationArea::getId, InvServiceArea::setId);
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public void setItem(InvRegistrationArea item, String id) {
		this.removeAll();
		if (item.getId() == null)
			title.setText(NEW + " " + THREEG_URA);
		else
			title.setText(EDIT + " " + THREEG_URA);
		
		this.add(layoutTitle, 2);
		this.add(sacLayout, 2);
		this.add(uraNameField, uraIdField, racIdField);

		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		item.setRac(id);
		racIdField.setValue(id);
	}

	public InvRegistrationArea getItem(InvRegistrationArea item, String elementId) {
		if (item != null) {
			item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		}
		return item;
	}
}