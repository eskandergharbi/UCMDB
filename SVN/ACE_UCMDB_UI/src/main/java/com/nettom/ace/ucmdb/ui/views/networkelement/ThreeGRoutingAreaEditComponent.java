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
import com.nettom.ace.ucmdb.ui.explorer.views.ThreeGCellView;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class ThreeGRoutingAreaEditComponent extends AbstractAceElementEditComponent<InvRoutingArea> {

	private TextField threeGRacNameField;
	private TextField threeGRacIdField;
	private DatePicker insertDateField;
	private DatePicker changeDateField;
	private TextField insertByField;
	private TextField changedByField;
	private TextField netStatusField;

	private static final String THREEG_RAC_NAME = getTranslation("ucmdb.page.tab.threeg-rac-name");
	private static final String THREEG_RAC_ID = getTranslation("ucmdb.page.tab.threeg-rac-id");
	private static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	private static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	private static final String INSERT_BY = getTranslation("ucmdb.form.insertedBy");
	private static final String CHANGED_BY = getTranslation("ucmdb.form.updatedBy");
	private static final String NET_STATUS = getTranslation("ucmdb.view.status");

	private static final long serialVersionUID = -4967898086296448058L;
	private static final String THREE_G_CELL = getTranslation("ucmdb.view.threegcell.edit");

	public ThreeGRoutingAreaEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvRoutingAreaService(), elementId, PossibleNodeType.UMTS_RAC,
				gmapBuilder, InvRoutingArea.class);
//		addToTabs(new Tab(THREE_G_CELL), buildThreeGCellTabContent());
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getThreeGRoutingAreaService()
				.saveThreeGRoutingArea(this.editedElement.toThreeGRoutingArea(), getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/threegrac/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_THREEGRAC);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.ThreeGCarrier;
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
		threeGRacNameField = new TextField(THREEG_RAC_NAME);
		threeGRacNameField.setWidthFull();
		threeGRacIdField = new TextField(THREEG_RAC_ID);
		threeGRacIdField.setWidthFull();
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

		invElementBinder.forField(threeGRacNameField).asRequired().bind(InvRoutingArea::getName,
				InvRoutingArea::setName);
		invElementBinder.forField(threeGRacIdField).asRequired().bind(InvRoutingArea::getObjectId,
				InvRoutingArea::setObjectId);
		invElementBinder.forField(insertDateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvRoutingArea::getInsertdate, InvRoutingArea::setInsertdate);
		invElementBinder.forField(changeDateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvRoutingArea::getChangedate, InvRoutingArea::setChangedate);
		invElementBinder.forField(insertByField).bind(InvRoutingArea::getInsertBy, InvRoutingArea::setInsertBy);
		invElementBinder.forField(changedByField).bind(InvRoutingArea::getChangedby, InvRoutingArea::setChangedby);
		invElementBinder.forField(netStatusField).bind(InvRoutingArea::getNetStatus, InvRoutingArea::setNetStatus);
		elementPropertiesformLayout.add(threeGRacNameField, threeGRacIdField);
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

	public Component buildThreeGCellTabContent() {
		if (editedElement == null)
			return new VerticalLayout();
		ThreeGCellView threeGCellView = null;
		threeGCellView = new ThreeGCellView(UcmdbServices.getInstance().getInvThreeGCellService(), null,
				editedElement.getId(), null,true);
		return threeGCellView;
	}

	@Override
	protected List<LatLng> getLocations() {
		List<LatLng> loctions = new ArrayList<LatLng>();

		if (editedElement == null)
			return loctions;

		List<InvNetworkElement> invNetworkElements = UcmdbServices.getInstance().getInvNetworkElementService()
				.findNEByThreeGCellRacId(editedElement.getId());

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
	protected InvRoutingArea loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvRoutingAreaService()
					.findThreeGByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
		else
			this.editedElement = new InvRoutingArea();
		invElementBinder = new Binder<InvRoutingArea>();
		invElementBinder.setBean(editedElement);
		return editedElement;

	}
}
