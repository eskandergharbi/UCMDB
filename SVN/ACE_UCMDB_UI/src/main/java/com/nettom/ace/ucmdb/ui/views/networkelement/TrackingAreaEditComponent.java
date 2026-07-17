package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrackingArea;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;

public class TrackingAreaEditComponent extends AbstractAceElementEditComponent<InvTrackingArea>{
	
	private TextField trackingAreaNameField;
	private TextField trackingAreaIdField;
	private DatePicker insertDateField;
	private DatePicker changeDateField;
	private TextField insertByField;
	private TextField changedByField;
	private TextField netStatusField;
	
	private static final String TRACKING_AREA_NAME = getTranslation("ucmdb.page.tab.tracking.area.name");
	private static final String TRACKING_AREA_ID = getTranslation("ucmdb.page.tab.tracking.area.id");
	private static final String INSERT_DATE = getTranslation("ucmdb.view.nodeb.insert.date.report");
	private static final String CHANGE_DATE = getTranslation("ucmdb.view.nodeb.change.date.report");
	private static final String INSERT_BY = getTranslation("ucmdb.form.insertedBy");
	private static final String CHANGED_BY = getTranslation("ucmdb.form.updatedBy");
	private static final String NET_STATUS = getTranslation("ucmdb.view.status");
//	private static final String THREE_G_CELL = getTranslation("ucmdb.view.threegcell.edit");

	private static final long serialVersionUID = 6953197871662760510L;

	public TrackingAreaEditComponent(String elementId,GisContext gmapBuilder) {
		super(UcmdbServices.getInstance().getInvTrackingAreaService(),elementId,PossibleNodeType.UMTS_LAC,gmapBuilder, InvTrackingArea.class);
//		addToTabs(new Tab(THREE_G_CELL), buildThreeGCellTabContent());
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getTrackingAreaService().saveTrackingArea(this.editedElement.toTrackingArea(), getSelectedVersionId());
		if(!isEditView) {
			this.forcePageLeaving=true ;
//			UcmdbUIUtils.navigate("inv/tracking-info/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_TRACKING_INFO);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.CellTrackingArea;
	}

//	@Override
//	protected NetStatus getCurrentNetStatus() {
//		if(editedElement!=null)
//			return editedElement.getInvNetStatus();
//		return null;
//	}

	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		return null;
	}
	
	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		trackingAreaNameField = new TextField(TRACKING_AREA_NAME);
		trackingAreaNameField.setWidthFull();
		
		trackingAreaIdField = new TextField(TRACKING_AREA_ID);
		trackingAreaIdField.setWidthFull();
		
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
		
		invElementBinder.forField(trackingAreaNameField).asRequired().bind(InvTrackingArea::getName, InvTrackingArea::setName);
		invElementBinder.forField(trackingAreaIdField).asRequired().bind(InvTrackingArea::getObjectId, InvTrackingArea::setObjectId);
		invElementBinder.forField(insertDateField).withConverter(new LocalDateTimeToLocalDateConverter()).bind(InvTrackingArea::getInsertdate, InvTrackingArea::setInsertdate);
		invElementBinder.forField(changeDateField).withConverter(new LocalDateTimeToLocalDateConverter()).bind(InvTrackingArea::getChangedate, InvTrackingArea::setChangedate);
		invElementBinder.forField(insertByField).bind(InvTrackingArea::getInsertBy, InvTrackingArea::setInsertBy);
		invElementBinder.forField(changedByField).bind(InvTrackingArea::getChangedby, InvTrackingArea::setChangedby);
		invElementBinder.forField(netStatusField).bind(InvTrackingArea::getNetStatus, InvTrackingArea::setNetStatus);
		addCommonFields();
		elementPropertiesformLayout.add(trackingAreaNameField,trackingAreaIdField, insertByField, changedByField, insertDateField, changeDateField);
		netStatusComponent.getFollowedAttLayout().add(insertDateField,changeDateField,insertByField,changedByField);
		elementDetailsLayout.add( new VerticalLayout(elementPropertiesformLayout,netStatusComponent.getFollowedAttLayout()));
		elementDetailsLayout.addClassName("verticalLayout-resize");
		
		storeOriginalValues(elementPropertiesformLayout.getChildren());
 		
		return elementDetailsLayout;
	
	}
	
	@Override
	protected InvTrackingArea loadElementDataById(String elementId) {
		if (elementId != null) {
			editedElement = UcmdbServices.getInstance().getInvTrackingAreaService().loadById(elementId);
			this.isEditView=true;
		} else {
			this.isEditView=false;
			editedElement = new InvTrackingArea();
		}
		invElementBinder = new Binder<InvTrackingArea>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
	
//	public Component buildThreeGCellTabContent() {	
//		if(editedElement==null)
//			return new VerticalLayout();
//		ThreeGCellView threeGCellView = null;
//		threeGCellView = new ThreeGCellView(UcmdbServices.getInstance().getInvThreeGCellService(),editedElement.getId(),null);
//		return threeGCellView;
//	}
//	@Override
//	protected List<LatLng> getLocations() {
//		List<LatLng> loctions=new ArrayList<LatLng>();
//		
//		if (editedElement == null)
//	        return loctions;
//		
//		List<InvNetworkElement> invNetworkElements= UcmdbServices.getInstance().getInvNetworkElementService().findNEByThreeGLacId(editedElement.getId());
//		
//		for (InvNetworkElement invNetworkElement : invNetworkElements) {
//			loctions.add(new LatLng(invNetworkElement.getLatitude(), invNetworkElement.getLongitude()));
//		}
//		
//		return loctions;
//	}

	@Override
	protected InvTrackingArea loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvTrackingAreaService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
		else
			this.editedElement = new InvTrackingArea();
		invElementBinder = new Binder<InvTrackingArea>();
		invElementBinder.setBean(editedElement);
		return editedElement;
		
		
	}
	
	@Override
	public boolean includeMap() {
		return true;
	}

}