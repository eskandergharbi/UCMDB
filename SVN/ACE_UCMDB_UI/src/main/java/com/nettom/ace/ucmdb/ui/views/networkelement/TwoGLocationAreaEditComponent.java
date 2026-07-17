package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLocationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.explorer.views.GsmCellView;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class TwoGLocationAreaEditComponent extends AbstractAceElementEditComponent<InvLocationArea> {

	private TextField twoGLacNameField;
	private TextField twoGLacIdField;
	private DatePicker insertDateField;
	private DatePicker changeDateField;
	private TextField insertByField;
	private TextField changedByField;
	private TextField netStatusField;

	private static final String TWOG_LAC_NAME = getTranslation("ucmdb.page.tab.two-lac-name");
	private static final String TWOG_LAC_ID = getTranslation("ucmdb.page.tab.two-lac-id");
	private static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	private static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	private static final String INSERT_BY = getTranslation("ucmdb.form.insertedBy");
	private static final String CHANGED_BY = getTranslation("ucmdb.form.updatedBy");
	private static final String NET_STATUS = getTranslation("ucmdb.view.status");

	private static final long serialVersionUID = 5092358537040033938L;
//	private static final String GSM_CELL = getTranslation("ucmdb.view.gsmcell.edit");

	public TwoGLocationAreaEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvLocationAreaService(), elementId, PossibleNodeType.GSM_LAC,
				gmapBuilder, InvLocationArea.class);
//		addToTabs(new Tab(GSM_CELL), buildGsmCellTabContent());
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getGsmLocationAreaService().saveGsmLocation(this.getEditedElement().toGsmLocationArea(), getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/twoglac/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_TWOGLAC);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Gsm_Lac;
	}

	@Override
	protected NetStatus getCurrentNetStatus() {
		if (editedElement != null)
			return editedElement.getInvNetStatus();
		return null;
	}

	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		return null;
	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		twoGLacNameField = new TextField(TWOG_LAC_NAME);
		twoGLacNameField.setWidthFull();
		twoGLacIdField = new TextField(TWOG_LAC_ID);
		twoGLacIdField.setWidthFull();
		insertDateField = new DatePicker(INSERT_DATE);
		insertDateField.setWidthFull();
		insertDateField.setReadOnly(true);
		changeDateField = new DatePicker(CHANGE_DATE);
		changeDateField.setWidthFull();
		changeDateField.setReadOnly(true);
		insertByField = new TextField(INSERT_BY);
		insertByField.setWidthFull();
		insertByField.setReadOnly(true);
		changedByField = new TextField(CHANGED_BY);
		changedByField.setWidthFull();
		changedByField.setReadOnly(true);
		netStatusField = new TextField(NET_STATUS);
		netStatusField.setWidthFull();

		invElementBinder.forField(twoGLacNameField).asRequired().bind(InvLocationArea::getName, InvLocationArea::setName);
		invElementBinder.forField(twoGLacIdField).asRequired().bind(InvLocationArea::getObjectId, InvLocationArea::setObjectId);
		invElementBinder.forField(insertDateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvLocationArea::getInsertdate, InvLocationArea::setInsertdate);
		invElementBinder.forField(changeDateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvLocationArea::getChangedate, InvLocationArea::setChangedate);
		invElementBinder.forField(insertByField).bind(InvLocationArea::getInsertBy, InvLocationArea::setInsertBy);
		invElementBinder.forField(changedByField).bind(InvLocationArea::getChangedby, InvLocationArea::setChangedby);
		invElementBinder.forField(netStatusField).bind(InvLocationArea::getNetStatus, InvLocationArea::setNetStatus);
		elementPropertiesformLayout.add(twoGLacNameField, twoGLacIdField);
		addCommonFields();
		netStatusComponent.getFollowedAttLayout().add(insertDateField, changeDateField, insertByField, changedByField);
		elementDetailsLayout
				.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));
		storeOriginalValues(elementPropertiesformLayout.getChildren());
		return elementDetailsLayout;
	}

	@Override
	protected InvLocationArea loadElementDataById(String elementId) {
		if (elementId != null) {
			editedElement = UcmdbServices.getInstance().getInvLocationAreaService().loadById(elementId);
			this.isEditView = true;
		} else {
			this.isEditView = false;
			editedElement = new InvLocationArea();
		}
		invElementBinder = new Binder<InvLocationArea>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public Component buildGsmCellTabContent() {
		if (editedElement == null)
			return new VerticalLayout();
		GsmCellView gsmCellView = null;
		gsmCellView = new GsmCellView(UcmdbServices.getInstance().getInvGsmCellService(), editedElement.getId(), null, null,true);
		return gsmCellView;
	}

	@Override
	protected List<LatLng> getLocations() {
		List<LatLng> loctions = new ArrayList<LatLng>();

		if (editedElement == null)
			return loctions;

		List<InvNetworkElement> invNetworkElements = UcmdbServices.getInstance().getInvNetworkElementService()
				.findNEByGsmLacId(editedElement.getId());

		for (InvNetworkElement invNetworkElement : invNetworkElements) {
			loctions.add(new LatLng(invNetworkElement.getLatitude(), invNetworkElement.getLongitude()));
		}

		return loctions;
	}

	@Override
	public boolean includeMap() {
		return true;
	}

	@Override
	protected InvLocationArea loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvLocationAreaService()
					.findTwoGByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
		else
			this.editedElement = new InvLocationArea();

		invElementBinder = new Binder<InvLocationArea>();
		invElementBinder.setBean(editedElement);
		return editedElement;

	}
}
