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

public class ThreeGLocationAreaEditComponent extends AbstractAceElementEditComponent<InvLocationArea> {

	private TextField threeGLacNameField;
	private TextField threeGLacIdField;
	private DatePicker insertDateField;
	private DatePicker changeDateField;
	private TextField insertByField;
	private TextField changedByField;
	private TextField netStatusField;

	private static final String THREEG_LAC_NAME = getTranslation("ucmdb.page.tab.threeg-lac-name");
	private static final String THREEG_LAC_ID = getTranslation("ucmdb.page.tab.threeg-lac-id");
	private static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	private static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	private static final String INSERT_BY = getTranslation("ucmdb.form.insertedBy");
	private static final String CHANGED_BY = getTranslation("ucmdb.form.updatedBy");
	private static final String NET_STATUS = getTranslation("ucmdb.view.status");
//	private static final String THREE_G_CELL = getTranslation("ucmdb.view.threegcell.edit");

	private static final long serialVersionUID = 6953197871662760510L;

	public ThreeGLocationAreaEditComponent(String elementId, GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvLocationAreaService(), elementId, PossibleNodeType.UMTS_LAC,
				gmapBuilder, InvLocationArea.class);
//		addToTabs(new Tab(THREE_G_CELL), buildThreeGCellTabContent());
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getThreeGLocationAreaService()
				.saveThreeGLocationArea(this.editedElement.toThreeGLocationArea(), getSelectedVersionId());
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/threeglac/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_THREEGLAC);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.ThreeGCell;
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
		threeGLacNameField = new TextField(THREEG_LAC_NAME);
		threeGLacNameField.setWidthFull();

		threeGLacIdField = new TextField(THREEG_LAC_ID);
		threeGLacIdField.setWidthFull();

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

		invElementBinder.forField(threeGLacNameField).asRequired().bind(InvLocationArea::getName,
				InvLocationArea::setName);
		invElementBinder.forField(threeGLacIdField).asRequired().bind(InvLocationArea::getObjectId,
				InvLocationArea::setObjectId);
		invElementBinder.forField(insertDateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvLocationArea::getInsertdate, InvLocationArea::setInsertdate);
		invElementBinder.forField(changeDateField).withConverter(new LocalDateTimeToLocalDateConverter())
				.bind(InvLocationArea::getChangedate, InvLocationArea::setChangedate);
		invElementBinder.forField(insertByField).bind(InvLocationArea::getInsertBy, InvLocationArea::setInsertBy);
		invElementBinder.forField(changedByField).bind(InvLocationArea::getChangedby, InvLocationArea::setChangedby);
		invElementBinder.forField(netStatusField).bind(InvLocationArea::getNetStatus, InvLocationArea::setNetStatus);
		addCommonFields();
		elementPropertiesformLayout.add(threeGLacNameField, threeGLacIdField);
		netStatusComponent.getFollowedAttLayout().add(insertDateField, changeDateField, insertByField, changedByField);
		elementDetailsLayout
				.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));
		elementDetailsLayout.addClassName("verticalLayout-resize");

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

	public Component buildThreeGCellTabContent() {
		if (editedElement == null)
			return new VerticalLayout();
		ThreeGCellView threeGCellView = null;
		threeGCellView = new ThreeGCellView(UcmdbServices.getInstance().getInvThreeGCellService(),
				editedElement.getId(), null, null,true);
		return threeGCellView;
	}

	@Override
	protected List<LatLng> getLocations() {
		List<LatLng> loctions = new ArrayList<LatLng>();

		if (editedElement == null)
			return loctions;

		List<InvNetworkElement> invNetworkElements = UcmdbServices.getInstance().getInvNetworkElementService()
				.findNEByThreeGLacId(editedElement.getId());

		for (InvNetworkElement invNetworkElement : invNetworkElements) {
			loctions.add(new LatLng(invNetworkElement.getLatitude(), invNetworkElement.getLongitude()));
		}

		return loctions;
	}

	@Override
	protected InvLocationArea loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvLocationAreaService()
					.findThreeGByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());
		else
			this.editedElement = new InvLocationArea();
		invElementBinder = new Binder<InvLocationArea>();
		invElementBinder.setBean(editedElement);
		return editedElement;

	}

	@Override
	public boolean includeMap() {
		return true;
	}

}
