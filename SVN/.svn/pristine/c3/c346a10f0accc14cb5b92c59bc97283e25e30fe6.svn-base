package com.nettom.ace.ucmdb.ui.views.location;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.ZoneType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsArea;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.view.InvZone;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.ColorPicker;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.data.provider.Query;

public class ZoneEditComponent extends AbstractAceElementEditComponent<InvZone> {

	
	private static final long serialVersionUID = 5960196500387603050L;
	public static final String DISPLAY_NAME = getTranslation("ucmdb.form.zone.display-name");
	public static final String NAME = getTranslation("ucmdb.form.zone.name");
	public static final String NEP_STATUS = getTranslation("ucmdb.form.zone.nep-status");
	public static final String CATEGORY = getTranslation("ucmdb.form.zone.category");
	public static final String ZONE_TYPE = getTranslation("ucmdb.form.zone.type");
	private static final String BACKGROUND_COLOR = getTranslation("ucmdb.form.zone.background-color");
	private static final String BORDER_COLOR = getTranslation("ucmdb.form.zone.border-color");
	private static final String ZONE_AREA = getTranslation("ucmdb.form.zone.zone-area");
	
	private TextField displayNameField;
	private TextField nameField;
	private ComboBox<ZoneType> zoneTypeCombo;
	private ColorPicker backgroundColorCombo;
	private ColorPicker borderColorCombo;
	private TextField categoryField;
	protected DatePicker insertDate;
	protected DatePicker updateDate;
	protected Binder<InvZone> invZoneBinder;
	//private List<ZonePoint> zonePoints = new ArrayList<ZonePoint>();
//	private GMapPolygon gMapPolygon;
	private ComboBox<NpsArea> zoneAreaCombo;

	public ZoneEditComponent(String elementId, GisContext mapBuilder) {
		super(UcmdbServices.getInstance().getInvZoneService(), elementId, PossibleNodeType.Zone, mapBuilder,
				InvZone.class);
		initMap(); 
		
	}

	@Override
	protected Component getElementPropertiesLayout() {
		invZoneBinder = new Binder<>(InvZone.class);
		invZoneBinder.setBean(editedElement);
		super.getElementPropertiesLayout();
		displayNameField = new TextField();
		displayNameField.setWidthFull();
		nameField = new TextField();
		nameField.setWidthFull();
		nameField.setReadOnly(true);
		categoryField = new TextField();
		categoryField.setWidthFull();
		zoneTypeCombo = createZoneTypeField();
		zoneAreaCombo = createZoneAreaField();
		
		backgroundColorCombo = new ColorPicker();
		borderColorCombo = new ColorPicker();
		elementPropertiesformLayout.addFormItem(displayNameField, DISPLAY_NAME);
		elementPropertiesformLayout.addFormItem(nameField, NAME);
		elementPropertiesformLayout.addFormItem(zoneTypeCombo, ZONE_TYPE);
		elementPropertiesformLayout.addFormItem(zoneAreaCombo, ZONE_AREA);
		elementPropertiesformLayout.addFormItem(categoryField, CATEGORY);
		elementPropertiesformLayout.addFormItem(borderColorCombo, BORDER_COLOR);
		elementPropertiesformLayout.addFormItem(backgroundColorCombo, BACKGROUND_COLOR);
		addCommonFields();
		insertDate = new DatePicker(UcmdbConstant.INSERT_DATE);
		insertDate.setWidthFull();
		insertDate.setReadOnly(true);

		updateDate = new DatePicker(UcmdbConstant.UPDATE_DATE);
		updateDate.setWidthFull();
		updateDate.setReadOnly(true);
		netStatusComponent.getFollowedAttLayout().add(insertDate, updateDate);

		if (invZoneBinder != null) {
			invZoneBinder.forField(displayNameField).bind(InvZone::getDisplayName, InvZone::setDisplayName);
			invZoneBinder.forField(nameField).bind(InvZone::getName, InvZone::setName);
			invZoneBinder.forField(categoryField).bind(InvZone::getCategory, InvZone::setCategory);
			invZoneBinder.forField(backgroundColorCombo).bind(InvZone::getBackGrougColor, InvZone::setBackGrougColor);
			invZoneBinder.forField(borderColorCombo).bind(InvZone::getBorderColor, InvZone::setBorderColor);
			invZoneBinder.forField(insertDate).withConverter(new LocalDateTimeToLocalDateConverter())
					.bind(InvZone::getInsertDate, InvZone::setInsertDate);
			invZoneBinder.forField(updateDate).withConverter(new LocalDateTimeToLocalDateConverter())
					.bind(InvZone::getChangeDate, InvZone::setChangeDate);
			invZoneBinder.forField(zoneTypeCombo).bind(InvZone::getZoneType, InvZone::setZoneType);
			
			invZoneBinder.forField(zoneAreaCombo)
				.withConverter(npsArea -> npsArea != null ? npsArea.getId() : null, 
							 	areaId -> zoneAreaCombo.getDataProvider()
											.fetch(new Query<>())
		                					.filter(area -> area.getId().equals(areaId))
		                					.findFirst()
		                					.orElse(null))
				.bind(InvZone::getAreaId, InvZone::setAreaId);
			
			invElementBinder.forField(netStatusComponent.getNepStatusCombo()).bind(InvZone::getInvNetStatus,
					InvZone::setInvNetStatus);

		} else {
			throw new IllegalStateException("invZoneBinder is not initialized");
		}
		elementDetailsLayout
				.add(new VerticalLayout(elementPropertiesformLayout, netStatusComponent.getFollowedAttLayout()));
		elementDetailsLayout.addClassName("verticalLayout-resize");
		return elementDetailsLayout;
	}

	private ComboBox<ZoneType> createZoneTypeField() {
		zoneTypeCombo = new ComboBox<ZoneType>();
		zoneTypeCombo.setWidthFull();
		zoneTypeCombo.setItemLabelGenerator(new ItemLabelGenerator<ZoneType>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(ZoneType item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		DataProvider<ZoneType, String> zoneTypeDataProvider = getZoneTypes();
		zoneTypeCombo.setDataProvider(zoneTypeDataProvider);
		if (editedElement != null)
			zoneTypeCombo.setValue(this.editedElement.getZoneType());

		return zoneTypeCombo;
	}
	
	private ComboBox<NpsArea> createZoneAreaField() {
		zoneAreaCombo = new ComboBox<NpsArea>();
		zoneAreaCombo.setWidthFull();
		zoneAreaCombo.setItemLabelGenerator(new ItemLabelGenerator<NpsArea>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(NpsArea item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		
		DataProvider<NpsArea, String> zoneAreaDataProvider = UcmdbServices.getInstance().getUcmdbDataProvider().fetchNpsArea(1); 
		zoneAreaCombo.setDataProvider(zoneAreaDataProvider);
		
		if (editedElement != null && editedElement.getAreaId() != null)
			zoneAreaCombo.setValue(UcmdbServiceProvider.getInstance().getNpsAreaService().loadById(editedElement.getAreaId()));
		
		return zoneAreaCombo;
	}

	protected DataProvider<ZoneType, String> getZoneTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchZoneTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		NpsZone zone = this.editedElement.toZone();
		if (zone.getArea() != null) {
			NpsArea npsArea = UcmdbServiceProvider.getInstance().getNpsAreaService().loadById(zone.getArea());
			zone.setName(npsArea.getName()+"_"+zone.getDisplayName());
		}
				
		UcmdbServices.getInstance().getNpsZoneService().save(zone, getSelectedVersionId());
	
		this.forcePageLeaving = true;
		UcmdbUIUtils.navigateToEditForm(zone.getName(), AppRouteConstant.INV_ZONE);
	}

//	private List<ZonePoint> getZonePointsForCurrentZone1() {
//		if (editedElement != null)
//			return UcmdbServices.getInstance().getZonePointService().getZonePointsByZone(editedElement.getId());
//		return new ArrayList<>();
//	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Zone;
	}

	@Override
	protected NetStatus getCurrentNetStatus() {
		if (editedElement != null)
			return this.editedElement.getInvNetStatus();
		return null;
	}

	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		return null;
	}

	@Override
	protected void initMap() {
//		if (this.gMapPolygon != null)
//			this.googleMapOverlay.clearPolyObjects(this.gMapPolygon);
		//zonePoints = getZonePointsForCurrentZone();
//		getLogger().info("Points: " + zonePoints.size());

//		zonePoints.sort(new Comparator<ZonePoint>() {
//			@Override
//			public int compare(ZonePoint o1, ZonePoint o2) {
//				if (o1.getPointOrder() > o2.getPointOrder()) {
//					return 1;
//				} else if (o1.getPointOrder() < o2.getPointOrder()) {
//					return -1;
//				}
//				return 0;
//			}
//		});
		if(editedElement != null && editedElement.getId() != null ) {
			googleMapOverlay.selectItem(UcmdbServices.getInstance().getZoneLayerService().getLayerId(), editedElement.getId(), true,feature -> {
				feature.setFillColor(editedElement.getBackGrougColor());
				feature.setStrokeColor(editedElement.getBorderColor());
			});
		}
//		List<LatLng> locations = new ArrayList<>();

//		for (int i = 0; i < zonePoints.size(); i++) {
//			LatLng location = new LatLng(zonePoints.get(i).getVertexX(), zonePoints.get(i).getVertexY());
//			locations.add(location);
//		}
//		if (editedElement != null) {
//			gMapPolygon = createStyledPolygon(locations, this.editedElement.getBorderColor(),
//					this.editedElement.getBackGrougColor());
//			this.googleMapOverlay.addPolygon(gMapPolygon);
//		}
//		if (!this.zonePoints.isEmpty())
//			this.googleMapOverlay.setCenter(
//					new LatLng(this.zonePoints.stream().collect(Collectors.averagingDouble(ZonePoint::getVertexX)),
//							this.zonePoints.stream().collect(Collectors.averagingDouble(ZonePoint::getVertexY))));
//		else
//			this.googleMapOverlay.setCenter(getLocations().get(0));

//		if (locations.isEmpty())
//			googleMapOverlay.zoomToDefault();
//		else
//			googleMapOverlay.fitToBounds(new LatLngBounds(locations));
	}

	@Override
	protected void onDetach(DetachEvent detachEvent) {
		super.onDetach(detachEvent);
//		if (this.gMapPolygon != null && this.googleMapOverlay != null) {
//			this.googleMapOverlay.clearPolyObjects(this.gMapPolygon);
//		}
	}

	@Override
	public boolean includeMap() {
		return true;
	}

	@Override
	protected InvZone loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvZoneService().findByName(elementObjectId);
			this.isEditView = true;
		} else {
			this.isEditView = false;
			editedElement = new InvZone();
		}

		invElementBinder = new Binder<InvZone>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}
