package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRoutingArea;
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

public class TwoGRoutingAreaEditComponent extends AbstractAceElementEditComponent<InvRoutingArea> {

	private TextField twoGRacNameField;
	private TextField twoGRacIdField;
	private DatePicker insertDateField;
	private DatePicker changeDateField;
	private TextField insertByField;
	private TextField changedByField;
	private TextField netStatusField;

	private static final String TWOG_RAC_NAME = getTranslation("ucmdb.page.tab.two-rac-name");
	private static final String TWOG_RAC_ID = getTranslation("ucmdb.page.tab.two-rac-id");
	private static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	private static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	private static final String INSERT_BY = getTranslation("ucmdb.form.insertedBy");
	private static final String CHANGED_BY = getTranslation("ucmdb.form.updatedBy");
	private static final String NET_STATUS = getTranslation("ucmdb.view.status");
	private static final String GSM_CELL = getTranslation("ucmdb.view.gsmcell.edit");

	private static final long serialVersionUID = 1701954902949044444L;

	public TwoGRoutingAreaEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvRoutingAreaService(), elementId, PossibleNodeType.GSM_RAC,
				gmapBuilder, InvRoutingArea.class);
//		addToTabs(new Tab(GSM_CELL), buildGsmCellTabContent());
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getGsmRoutingAreaService().saveGsmRoutingArea(this.editedElement.toGsmRoutingArea(), getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/twograc/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_TWOGRAC);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Gsm_Rac;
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
		twoGRacNameField = new TextField(TWOG_RAC_NAME);
		twoGRacNameField.setWidthFull();
		twoGRacIdField = new TextField(TWOG_RAC_ID);
		twoGRacIdField.setWidthFull();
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

		invElementBinder.forField(twoGRacNameField).asRequired().bind(InvRoutingArea::getName, InvRoutingArea::setName);
		invElementBinder.forField(twoGRacIdField).asRequired().bind(InvRoutingArea::getObjectId, InvRoutingArea::setObjectId);
		invElementBinder.forField(insertDateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvRoutingArea::getInsertdate, InvRoutingArea::setInsertdate);
		invElementBinder.forField(changeDateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvRoutingArea::getChangedate, InvRoutingArea::setChangedate);
		invElementBinder.forField(insertByField).bind(InvRoutingArea::getInsertBy, InvRoutingArea::setInsertBy);
		invElementBinder.forField(changedByField).bind(InvRoutingArea::getChangedby, InvRoutingArea::setChangedby);
		invElementBinder.forField(netStatusField).bind(InvRoutingArea::getNetStatus, InvRoutingArea::setNetStatus);
		elementPropertiesformLayout.add(twoGRacNameField, twoGRacIdField);
		addCommonFields();
		netStatusComponent.getFollowedAttLayout().add(insertDateField, changeDateField, insertByField, changedByField);
		elementDetailsLayout
				.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));

		storeOriginalValues(elementPropertiesformLayout.getChildren());

		return elementDetailsLayout;
	}

	@Override
	protected InvRoutingArea loadElementDataById(String elementId) {
		if (elementId != null)
			editedElement = this.entityService.loadById(elementId);
		invElementBinder = new Binder<InvRoutingArea>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public Component buildGsmCellTabContent() {
		if (editedElement == null)
			return new VerticalLayout();
		GsmCellView gsmCellView = null;
		gsmCellView = new GsmCellView(UcmdbServices.getInstance().getInvGsmCellService(), null, editedElement.getId(), null,true);
		return gsmCellView;
	}

	@Override
	protected List<LatLng> getLocations() {
		List<LatLng> loctions = new ArrayList<LatLng>();

		if (editedElement == null)
			return loctions;

		List<InvNetworkElement> invNetworkElements = UcmdbServices.getInstance().getInvNetworkElementService()
				.findNEByGsmCellRacId(editedElement.getId());

		for (InvNetworkElement invNetworkElement : invNetworkElements) {
			loctions.add(new LatLng(invNetworkElement.getLatitude(), invNetworkElement.getLongitude()));
		}

		return loctions;
	}

	@Override
	protected InvRoutingArea loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvRoutingAreaService()
					.findTwoGByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
		else
			this.editedElement = new InvRoutingArea();
		invElementBinder = new Binder<InvRoutingArea>();
		invElementBinder.setBean(editedElement);
		return editedElement;

	}

	@Override
	public boolean includeMap() {
		return true;
	}
}
