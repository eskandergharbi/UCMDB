package com.nettom.ace.ucmdb.ui.views.location;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

import com.bilgi.geokit.kernel.coordsys.GKCoordSysWarehouse;
import com.bilgi.geokit.kernel.coordsys.model.GKICoordinateSystem;
import com.bilgi.geokit.kernel.feature.geom.GKPoint;
import com.bilgi.geokit.kernel.util.GKDistance;
import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.gis.ui.googlemap.vaadin.events.SupportMapEvents.MapClickEvent;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.DemarcationTypeView;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.network.zone.AreaLevel;
import com.nettom.ace.ucmdb.domain.model.network.zone.NpsZone;
import com.nettom.ace.ucmdb.domain.model.view.site.InvSite;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.LocalDateTimeToLocalDateConverter;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.LocalDateToLocalDateTimeConverter;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.frame.GisFactoryType;
import com.nettom.ace.ucmdb.ui.gis.frame.GisSystem;
import com.nettom.ace.ucmdb.ui.gis.transform.GisCoordinate;
import com.nettom.ace.ucmdb.ui.gis.utils.GisCoordinateTransformation;
import com.nettom.ace.ucmdb.ui.gis.utils.GisUtilsFactory;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.DMS;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.ImtUtils;
import com.nettom.ace.ucmdb.ui.utils.MathematicalUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.RegionsSearchForm;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.ItemLabelGenerator;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.NumberField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;

public class SiteEditComponent extends AbstractAceElementEditComponent<InvSite>  {

	private static final long serialVersionUID = 1L;
	private static final String OBJECT_ID = getTranslation("ucmdb.view.object.id");
	private static final String RADIO_DD = getTranslation("ucmdb.view.radio.dd");
	private static final String RADIO_DMS = getTranslation("ucmdb.view.radio.dms");
	private static final String LOCATION_FORMAT = getTranslation("ucmdb.view.location.format");
	private static final String SITE_NAME = getTranslation("ucmdb.view.siteEditComponent.name");
	private static final String COORDINATE_SYSTEM = getTranslation("ucmdb.view.coordinate.system");
	private static final String ADDRESS = getTranslation("ucmdb.view.address");
	private static final String LATITUDE_VALIDATOR=getTranslation("ucmdb.exception.latitude.validator");
	private static final String LONGITUDE_VALIDATOR=getTranslation("ucmdb.exception.longitude.validator");
	
	private static final String SEC = getTranslation("ucmdb.view.siteComponentView.sec");
	private static final String MIN = getTranslation("ucmdb.view.siteComponentView.min");
	private static final String DEG = getTranslation("ucmdb.view.siteComponentView.deg");
	private static final String COORD_SYS_EXP = getTranslation("ucmdb.view.siteComponentView.coordSys.exception");
	private static final String COORD_SYS_LOG = getTranslation("ucmdb.view.siteComponentView.coordSys.log");
	private static final String COORD_SYS_CONV = getTranslation(
			"ucmdb.view.siteComponentView.coordSys.convert.exception");
	private static final String SITE_ID = getTranslation("ucmdb.view.siteEditComponent.siteId");
	private static final String ADDRESS_MSG = getTranslation("ucmdb.siteEditComponent.message.address");
	private static final String SITES_DISTANCE=getTranslation("ucmdb.view.sites.distance");
	private static final String CHOOSE_LOCATION=getTranslation("ucmdb.view.title.map");
	private static final String TITLE=getTranslation("ucmdb.view.title");

	private TextField objectId;
	private TextField siteName;
	private TextField siteId;
	private RadioButtonGroup<String> radioDDMSGroup;
	private ComboBox<String> coordSysCombo;
	private NumberField latitude;
	private NumberField longitude;
	private TextField address;
	private IntegerField degLat;
	private IntegerField minLat;
	private NumberField secLat;
	private IntegerField degLong;
	private IntegerField minLong;
	private NumberField secLong;
	private DatePicker insertDate;
	private DatePicker updateDate;
	private TextField insertedBy;
	private TextField updatedBy;
	private RegionsSearchForm regionsSearchForm;
	private ComboBox<String> demarcationCombo;
	private ComboBox<DemarcationTypeView> demarcationInstanceCombo;
	private boolean beforeLeaveCheck=false;
	public SiteEditComponent(String elementObjectId, GisContext mapBuilder) {
		super(UcmdbServices.getInstance().getInvSiteService(), elementObjectId, PossibleNodeType.Site, mapBuilder,InvSite.class);
	}

	private void dmsButtonAction() {
		DMS dms = ImtUtils.convertToDMS(longitude.getValue());
		degLong.setValue(dms.getDegree());
		minLong.setValue(dms.getMin());
		secLong.setValue(dms.getSec());
		dms = ImtUtils.convertToDMS(latitude.getValue());
		degLat.setValue(dms.getDegree());
		minLat.setValue(dms.getMin());
		secLat.setValue(dms.getSec());

	}



	@Override
	protected List<LatLng> getLocations() {
		if(editedElement!=null && this.editedElement.getId()!=null)
			return Arrays.asList(new LatLng(this.editedElement.getLatitude(), this.editedElement.getLongitude()));
		return Collections.emptyList();
	}

	@Override
	protected String getGMapMarkerDescription() {
		return this.editedElement.getName();
	}
	private GisCoordinate convertFrom(String srcCoordSys, String destCoordSys, Double longitude, Double latitude)
			throws Exception {
		GisSystem pGisSystem = GisSystem.instance();
		GisUtilsFactory pGisFactory = pGisSystem.getUtilsFactory(GisFactoryType.CSRGIS);
		GisCoordinateTransformation pTransformation = pGisFactory.getCoordinateTransformation();
		try {

			GisCoordinate p = new GisCoordinate(longitude, latitude);
			pTransformation.setCoordSys(srcCoordSys, destCoordSys);
			pTransformation.transform(p);
			return p;

		} catch (Exception e) {
			throw new Exception(COORD_SYS_CONV);
		}
	}
	@Override
	public CompletableFuture<Boolean> handleSaveAction() {
		CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();


		if (demarcationCombo.getValue() == null) {
			demarcationCombo.setInvalid(true);
			resultFuture.complete(false);
			return resultFuture;
		} else if (!demarcationCombo.getValue().equals("Site")) {
			if (demarcationInstanceCombo.getValue() == null) {
				demarcationInstanceCombo.setInvalid(true);
				resultFuture.complete(false);
				return resultFuture;
			}
		}
		invElementBinder.validate();
		if (!invElementBinder.isValid()) {
			resultFuture.complete(false);
			return resultFuture;
		}
		NpsZone zoneBean = regionsSearchForm.getCityCombo().getValue();
		String zoneName = zoneBean == null ? null : zoneBean.getName();
		try {
			List<AreaLevel> areaLevels = UcmdbServices.getInstance().getAreaLevelService().findAll();
			Collections.sort(areaLevels);
			if(editedElement.getId()==null)
				UcmdbServices.getInstance().getInvSiteService().testSite(objectId.getValue(), siteName.getValue(), zoneName,regionsSearchForm.getRegionNameByLevel(1),regionsSearchForm.getRegionNameByLevel(2),areaLevels,getSelectedVersionId());

			else
				UcmdbServices.getInstance().getNpsZoneService().testSiteRegions(zoneName, regionsSearchForm.getRegionNameByLevel(1), regionsSearchForm.getRegionNameByLevel(2), areaLevels);

		} catch (UcmdbException e) {
			Span errorMsg = new Span(e.getMessage());
			errorMsg.addClassName("color-red");
			regionsSearchForm.getError().add(errorMsg);
			regionsSearchForm.getError().setVisible(true);
			resultFuture.complete(false);
			return resultFuture;
		}

		List<InvSite> myList = validateNearSiteCoordination(longitude.getValue(), latitude.getValue(), getSelectedVersionId());
		if(editedElement.getId()!=null) {
			myList=myList.stream().filter(elt->!elt.getId().equals(editedElement.getId())).collect(Collectors.toList());
		}
		if (myList.size() > 0) {
			Grid<InvSite> grid = new Grid<>();
			grid.addColumn(InvSite::getName).setHeader(SITE_NAME);
			grid.addColumn(InvSite::getObjectId).setHeader(OBJECT_ID);
			grid.setItems(myList);
			grid.setHeightByRows(true);
			VerticalLayout layout = new VerticalLayout();
			layout.setSpacing(true);
			layout.setMargin(true);
			Label label = new Label(SITES_DISTANCE);
			layout.add(label, grid);
			Dialog dialog = new Dialog();
			dialog.setWidth("50%");
			dialog.add(layout);

			Button okButton = new Button(UcmdbConstant.OK, event -> dialog.close());
			HorizontalLayout buttonsLayout = new HorizontalLayout(okButton);
			buttonsLayout.setJustifyContentMode(JustifyContentMode.END);
			layout.add(buttonsLayout);
			dialog.open();
			CompletableFuture<Boolean> userResponseFuture = new CompletableFuture<>();
			okButton.addClickListener(event -> {
				userResponseFuture.complete(true);
				dialog.close();
			});
			userResponseFuture.thenAccept(userResponse -> {
				proceedWithValidation(resultFuture);
			});

			return resultFuture;
		}
		String message = netStatusComponent.netStatusComponentvalidation();
		if (message != null) {
			if (message.equals(UcmdbConstant.CHANGE_STATUS_OR_SUB_NET_STATUS)) {
				statusDialog(resultFuture, message);
			} else {
				netStatusValidation(resultFuture, message);
			}
		} else {
			if(beforeLeaveCheck) {
				try {
					saveAction();
					beforeLeaveCheck =false;
					resultFuture.complete(true);
				} catch (UcmdbException e) {
					e.printStackTrace();
					resultFuture.complete(false);
				}
			}else
				saveConfirmDialog(resultFuture);
		}

		return resultFuture;
	}

	private void netStatusValidation(CompletableFuture<Boolean> resultFuture, String message) {
		netStatusComponent.getProvisionnedDate().setInvalid(true);
		netStatusComponent.getProvisionnedDate().setErrorMessage(message);
		resultFuture.complete(false);
	}

	private void saveConfirmDialog(CompletableFuture<Boolean> resultFuture) {
		Dialog confirmDialog = new Dialog();
		confirmDialog.add(new Text(UcmdbI18NProvider.getTranslation("ace.ucmdb.save.confirm.message")));

		Button confirmButton = new Button(CONFIRM_BUTTON, event -> {
			try {
				saveAction();
				resultFuture.complete(true);
			} catch (UcmdbException e) {
				e.printStackTrace();
				resultFuture.complete(false);
			}
			confirmDialog.close();
		});
		Button cancelButton = new Button(BUTTON_CANCEL, event -> {
			resultFuture.complete(false);
			confirmDialog.close();
		});
		cancelButton.addClassName("margin-left-10");
		HorizontalLayout btns = new HorizontalLayout();
		btns.add(confirmButton, cancelButton);
		btns.setJustifyContentMode(JustifyContentMode.CENTER);
		confirmDialog.add(btns);

		confirmDialog.open();
	}

	private void statusDialog(CompletableFuture<Boolean> resultFuture, String message) {
		Dialog confirmDialog = new Dialog();
		confirmDialog.add(new Text(message));

		Button confirmButton = new Button(CONFIRM_BUTTON, event -> {
			try {
				saveAction();
				resultFuture.complete(true);
			} catch (UcmdbException e) {
				e.printStackTrace();
				resultFuture.complete(false);
			}
			confirmDialog.close();
		});
		Button cancelButton = new Button(BUTTON_CANCEL, event -> {
			resultFuture.complete(false);
			confirmDialog.close();
		});
		cancelButton.addClassName("margin-left-10");
		HorizontalLayout btns = new HorizontalLayout();
		btns.add(confirmButton, cancelButton);
		btns.setJustifyContentMode(JustifyContentMode.CENTER);
		confirmDialog.add(btns);

		confirmDialog.open();
	}

	private void proceedWithValidation(CompletableFuture<Boolean> resultFuture) {
		String message = netStatusComponent.netStatusComponentvalidation();
		if (message != null) {
			if (message.equals(UcmdbConstant.CHANGE_STATUS_OR_SUB_NET_STATUS)) {
				statusDialog(resultFuture, message);
			} else {
				netStatusValidation(resultFuture, message);
			}
		} else {
			saveConfirmDialog(resultFuture);
			resultFuture.complete(true);
		}
	}
	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.Site;
	}

	@Override
	protected void saveAction() throws UcmdbException {
		try {
			UcmdbServices.getInstance().getInvSiteService().saveSite(this.editedElement, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);

 				this.forcePageLeaving=true ;
 				UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.SITE_PAGE);
			 } catch (Exception e) {
			getLogger().error("Error while Saving Element :", e);
			NotificationManager.autoCloseableErrorNotification(
					e.getMessage() != null ? e.getMessage() : "Error while saving", 3000);

		}

	}

	@Override
	protected Component getElementPropertiesLayout() {
		super.getElementPropertiesLayout();
		objectId = new TextField(OBJECT_ID);
		objectId.getElement().executeJs("this.shadowRoot.querySelector('label').style.fontWeight='bold'");
		siteName = new TextField(SITE_NAME);
		siteId = new TextField(SITE_ID);
		TextField id = new TextField("id");
		id.setVisible(false);
		elementPropertiesformLayout.add(id);
		invElementBinder.forField(id).bind(InvSite::getId, (invSite, value) -> {
			if (!"".equals(value.trim()))
				invSite.setId(value.trim());

		});

		invElementBinder.forField(siteName).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServices.getInstance().getSiteService().validateName(id.getValue(), value, getSelectedVersionId());
				return ValidationResult.ok();
			} catch (UcmdbException ex) {
				return ValidationResult.error(ex.getMessage());
			}

		}).bind(InvSite::getName, InvSite::setName);
		invElementBinder.forField(siteId).bind(InvSite::getElementNodeId, InvSite::setElementNodeId);
		invElementBinder.forField(objectId).asRequired().withValidator((value, context) -> {
			try {
				UcmdbServices.getInstance().getSiteService().validateObjectId(id.getValue(), value,
						getSelectedVersionId());
				return ValidationResult.ok();
			} catch (UcmdbException ex) {
				return ValidationResult.error(ex.getMessage());
			}

		}).bind(InvSite::getObjectId, InvSite::setObjectId);

		radioDDMSGroup = new RadioButtonGroup<>();
		radioDDMSGroup.setLabel(LOCATION_FORMAT);
		radioDDMSGroup.setItems(RADIO_DD, RADIO_DMS);
		radioDDMSGroup.setValue(RADIO_DD);

		coordSysCombo = new ComboBox<String>(COORDINATE_SYSTEM);
		coordSysCombo.setItems(ImtUtils.getAllCoordinateSysNames());
		coordSysCombo.setValue(UcmdbConstant.DEFAULT_CORDINATE_SYSTEM);
		coordSysCombo.addValueChangeListener(listener -> {
			if(longitude.getValue()!=null && latitude.getValue()!=null) {
				String lastSelected = listener.getOldValue();
				String currentSysCoord = coordSysCombo.getValue();
				if (currentSysCoord != null && lastSelected != null) {
					double longitudeVal = (Math.round(longitude.getValue() * 1000000)) / (double) 1000000;;
					double latitudeVal =  (Math.round(latitude.getValue() * 1000000)) / (double) 1000000;

					GisCoordinate p = new GisCoordinate(longitudeVal, latitudeVal);

					try {
						p = convertFrom(lastSelected, currentSysCoord, longitudeVal, latitudeVal);
					} catch (Exception e1) {
						getLogger().error(COORD_SYS_LOG, e1);
						showErrorNotification(COORD_SYS_EXP);
					}
					Double convLat = (Math.round(p.y * 1000000)) / (double) 1000000;
					Double conlong = (Math.round(p.x * 1000000)) / (double) 1000000;
					latitude.setValue(convLat);
					longitude.setValue(conlong);

					if (radioDDMSGroup.getValue().equals(RADIO_DMS)) {
						dmsButtonAction();
					}
				}

			}	});
		address = new TextField(ADDRESS);
		invElementBinder.forField(address).withValidator((value, context) -> {


			if(value==null || value.length()<255)
				return ValidationResult.ok();

			return ValidationResult.error(ADDRESS_MSG);


		}).bind(InvSite::getAddress, InvSite::setAddress);
		Button mapButton = new Button();
		mapButton.getElement().setProperty(TITLE, CHOOSE_LOCATION);
		mapButton.setIcon(VaadinIcon.MAP_MARKER.create());
		mapButton.addThemeVariants(ButtonVariant.LUMO_ICON);
		mapButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		HorizontalLayout hl = new HorizontalLayout(radioDDMSGroup,mapButton);
		hl.setFlexGrow(1, radioDDMSGroup);
		hl.setFlexGrow(0, mapButton);
		hl.setAlignItems(Alignment.BASELINE);
		elementPropertiesformLayout.add(objectId, siteName, siteId,coordSysCombo,address,hl);
		latitude = new NumberField(UcmdbConstant.LATITUDE);
		invElementBinder.forField(latitude).asRequired().withValidator(
		        value -> value >= -90 && value <= 90,
		        LATITUDE_VALIDATOR
		    ).bind((invSite) ->{
			if(editedElement.getId()!=null)
				return (Math.round(invSite.getLatitude() * 100000)) / (double) 100000;
			return null;

		}, (invSite,latitude) -> {
			invSite.setLatitude(Double.valueOf(latitude));
		});
		longitude = new NumberField(UcmdbConstant.LONGTITUDE);
		invElementBinder.forField(longitude).asRequired().withValidator(
		        value -> value >= -180 && value <= 180,
		        LONGITUDE_VALIDATOR
		    ).bind((invSite) ->{
			if(editedElement.getId()!=null)

				return (Math.round(invSite.getLongitude() * 100000)) / (double) 100000;

			return null;
		}, (invSite,longitude) -> {
			invSite.setLongitude(Double.valueOf(longitude));
		});
		googleMapOverlay.addEventListener(MapClickEvent.class,(event) -> {
			LatLng clickedPosition = event.getLatLng();
			double latitud= clickedPosition.getLat();
			double longitud = clickedPosition.getLng();
			latitude.setValue(latitud);
			longitude.setValue(longitud);
			dmsButtonAction();
		});
		FormLayout formLayout = new FormLayout();
		formLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 2, LabelsPosition.TOP));
		formLayout.add(latitude,longitude);
		elementPropertiesformLayout.add(formLayout,3);
		Label latitudeLabel = new Label(UcmdbConstant.LATITUDE);
		latitudeLabel.addClassName("lat-long-label-color");
		degLat = new IntegerField(DEG);
		minLat = new IntegerField(MIN);
		secLat = new NumberField(SEC);

		HorizontalLayout latitudeHL = new HorizontalLayout();
		latitudeHL.add(latitudeLabel);
		latitudeHL.addClassName("margin-top-10");
		elementPropertiesformLayout.add(latitudeHL, 3);
		elementPropertiesformLayout.add(degLat, minLat, secLat);
		Label longitudeLabel = new Label(UcmdbConstant.LONGTITUDE);
		longitudeLabel.addClassName("lat-long-label-color");
		degLong = new IntegerField(DEG);
		minLong = new IntegerField(MIN);
		secLong = new NumberField(SEC);
		HorizontalLayout longitudeHL = new HorizontalLayout();
		longitudeHL.add(longitudeLabel);
		longitudeHL.addClassName("margin-top-10");
		elementPropertiesformLayout.add(longitudeHL, 3);
		elementPropertiesformLayout.add(degLong, minLong, secLong);
		latitude.setVisible(true);
		longitude.setVisible(true);
		latitudeLabel.setVisible(false);
		degLat.setVisible(false);
		minLat.setVisible(false);
		secLat.setVisible(false);
		longitudeLabel.setVisible(false);
		degLong.setVisible(false);
		minLong.setVisible(false);
		secLong.setVisible(false);
		radioDDMSGroup.addValueChangeListener(listener -> {
			if (listener != null) {
				if (listener.getValue().equals(RADIO_DD)) {
					latitude.setVisible(true);
					longitude.setVisible(true);
					latitudeLabel.setVisible(false);
					degLat.setVisible(false);
					minLat.setVisible(false);
					secLat.setVisible(false);
					longitudeLabel.setVisible(false);
					degLong.setVisible(false);
					minLong.setVisible(false);
					secLong.setVisible(false);
					double longitudeVal = MathematicalUtils.convertToDd(degLong.getValue(), minLong.getValue(),
							secLong.getValue());
					longitude.setValue(longitudeVal);
					double latitudeVal = MathematicalUtils.convertToDd(degLat.getValue(), minLat.getValue(),
							secLat.getValue());
					latitude.setValue(latitudeVal);

				} else {
					latitude.setVisible(false);
					longitude.setVisible(false);
					latitudeLabel.setVisible(true);
					degLat.setVisible(true);
					minLat.setVisible(true);
					secLat.setVisible(true);
					longitudeLabel.setVisible(true);
					degLong.setVisible(true);
					minLong.setVisible(true);
					secLong.setVisible(true);
					dmsButtonAction();
				}
			}
		});
		NpsZone npsZone = null;
		if (editedElement!=null && editedElement.getZoneId() != null && !editedElement.getZoneId().equals("")) {
			npsZone = UcmdbServices.getInstance().getNpsZoneService().loadById(editedElement.getZoneId());
		}

		regionsSearchForm = new RegionsSearchForm(npsZone,editedElement.getLongitude(),editedElement.getLatitude());
		elementPropertiesformLayout.add(regionsSearchForm.getFormLayout(), 3);
		elementPropertiesformLayout.add(regionsSearchForm.getError(),3);
		invElementBinder.forField(regionsSearchForm.getCityCombo()).bind(InvSite::getZone, InvSite::setZone);
		demarcationCombo=new ComboBox<String>();
		demarcationCombo.setLabel("Demarcation Point Type");
		demarcationCombo.setItems(new ArrayList<String>(Arrays.asList("Site", "HandHole", "ManHole", "Pole", "Street Cabinet", "Custom" )));
		demarcationInstanceCombo = new ComboBox<DemarcationTypeView>();
		demarcationInstanceCombo.setLabel("Location Type");
		demarcationInstanceCombo.setVisible(false);
		demarcationInstanceCombo.setItemLabelGenerator(new ItemLabelGenerator<DemarcationTypeView>() {
			private static final long serialVersionUID = 1L;

			@Override
			public String apply(DemarcationTypeView item) {
				return item != null && item.getName() != null ? item.getName() : "";
			}
		});
		demarcationCombo.addValueChangeListener(listener->{

			List<DemarcationTypeView> items = new ArrayList<>();
			if(listener!=null) {
				switch(listener.getValue()) {
				case "Site":
					demarcationInstanceCombo.setVisible(false);
					demarcationInstanceCombo.setVisible(false);
					break;
				case "HandHole":
					items= UcmdbServices.getInstance().getDemarcationTypeViewService().findByDType("HandHoleType");
					demarcationInstanceCombo.setVisible(true);
					break;
				case  "ManHole":
					items= UcmdbServices.getInstance().getDemarcationTypeViewService().findByDType("ManHoleType");
					demarcationInstanceCombo.setVisible(true);
					break;
				case "Pole" :
					items= UcmdbServices.getInstance().getDemarcationTypeViewService().findByDType("PoleType");
					demarcationInstanceCombo.setVisible(true);
					break;
				case "Street Cabinet" :
					items= UcmdbServices.getInstance().getDemarcationTypeViewService().findByDType("StreetCabinetType");
					demarcationInstanceCombo.setVisible(true);
					break;
				case "Custom" :
					items= UcmdbServices.getInstance().getDemarcationTypeViewService().findByDType("CustomDemarcationType");
					demarcationInstanceCombo.setVisible(true);
					break;
				default :
					break;
				}
				demarcationInstanceCombo.setItems(items);
			}
		});
		if(editedElement.getDemarcationTypeId()!=null) {
			DemarcationTypeView demarcationType = UcmdbServices.getInstance().getDemarcationTypeViewService().loadById(editedElement.getDemarcationTypeId());
			if(demarcationType.getDtype().equals("HandHoleType"))
			{
				demarcationCombo.setValue("HandHole");


			}
			else if(demarcationType.getDtype().equals("ManHoleType"))
			{
				demarcationCombo.setValue("ManHole");
			}
			else if(demarcationType.getDtype().equals("PoleType"))
			{
				demarcationCombo.setValue("Pole");
			}
			else if(demarcationType.getDtype().equals("StreetCabinetType"))
			{
				demarcationCombo.setValue("Street Cabinet");
			}
			else if(demarcationType.getDtype().equals("CustomDemarcationType"))
			{
				demarcationCombo.setValue("Custom");
			}}
		else
		{
			demarcationCombo.setValue("Site");
			demarcationInstanceCombo.setVisible(false);
		}
		invElementBinder.forField(demarcationInstanceCombo).bind(InvSite::getDemarcationType,InvSite::setDemarcationType);
		elementPropertiesformLayout.add(demarcationCombo,demarcationInstanceCombo);
		insertDate = new DatePicker(UcmdbConstant.INSERT_DATE);
		insertDate.setWidthFull();
		insertDate.setReadOnly(true);

		updateDate = new DatePicker(UcmdbConstant.UPDATE_DATE);
		updateDate.setWidthFull();
		updateDate.setReadOnly(true);

		insertedBy = new TextField(UcmdbConstant.INSERTED_BY);
		insertedBy.setWidthFull();
		insertedBy.setReadOnly(true);

		updatedBy = new TextField(UcmdbConstant.UPDATED_BY);
		updatedBy.setWidthFull();
		updatedBy.setReadOnly(true);
		if(editedElement.getId()!=null) {
			addCommonFields();
			invElementBinder.forField(insertedBy).bind(InvSite::getInsertBy, InvSite::setInsertBy);
			invElementBinder.forField(updatedBy).bind(InvSite::getChangedby, InvSite::setChangedby);
			invElementBinder.forField(netStatusComponent.getNepStatusCombo()).bind(InvSite::getInvNetStatus, InvSite::setInvNetStatus);
			invElementBinder.forField(insertDate).withConverter(new LocalDateTimeToLocalDateConverter()).bind(InvSite::getInsertdate, InvSite::setInsertdate);
			invElementBinder.forField(updateDate).withConverter(new LocalDateTimeToLocalDateConverter()).bind(InvSite::getChangedate, InvSite::setChangedate);
			invElementBinder.forField(netStatusComponent.getProvisionnedDate()).withConverter(new LocalDateToLocalDateTimeConverter()).bind(InvSite::getProvisionedDate, InvSite::setProvisionedDate);
			invElementBinder.forField(netStatusComponent.getSubNetStatusCombo()).bind(InvSite::getInvSubNetStatus,InvSite::setInvSubNetStatus);
			elementPropertiesformLayout.add(insertDate,updateDate,insertedBy,updatedBy);
			storeOriginalValues(elementPropertiesformLayout.getChildren());
			storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());
		}
		return elementDetailsLayout;
	}

	@Override
	protected InvSite loadElement(String elementObjectId) {
		if (elementObjectId != null) {
			editedElement = UcmdbServices.getInstance().getInvSiteService().findByObjectIdAndVersionId(elementObjectId,getSelectedVersionId());
			this.isEditView=true;
		} else {
			editedElement = new InvSite();
			this.isEditView = false;
			this.editedElement.setVersionId(getSelectedVersionId());
		}


		invElementBinder = new Binder<InvSite>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	@Override
	public boolean includeMap() {
		// TODO Auto-generated method stub
		return true;
	}

	public List<InvSite> validateNearSiteCoordination(double longitude, double latitude, String versionId)  {

		List<InvSite> sites = UcmdbServices.getInstance().getInvSiteService().findAllByVersionId(versionId);
		GKICoordinateSystem coordSys = GKCoordSysWarehouse.getGeographicCoordinateSystem("geo_wgs84");
		List<InvSite> results = new ArrayList<>();
		for (InvSite site : sites)
		{
			if(GKDistance.distance(coordSys, new GKPoint(longitude, latitude), new GKPoint(site.getLongitude(), site.getLatitude())) <= 10)
			{
				results.add(site);
			}
		}
		return results;
	}
	@Override
	protected NetStatus getCurrentNetStatus() {
		return editedElement.getInvNetStatus();
	}
	@Override
	protected SubNetStatus getCurrentSubNetStatus() {
		return editedElement.getInvSubNetStatus();
	}
	@Override
	public CompletableFuture<Boolean> beforeLeaveCheck() {
		CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
		if(forcePageLeaving) {
			resultFuture.complete(true);
			return resultFuture;
		}
		if (!invElementBinder.isValid()) {
			resultFuture.complete(false);
			return resultFuture;
		}

		DialogUtils.beforeLeaveConfirmDialog(event -> {
			try {
				beforeLeaveCheck=true;
				handleSaveAction();
				resultFuture.complete(true);
			} catch (Exception e) {
				NotificationManager.autoCloseableErrorNotification(
						e.getMessage() != null ? e.getMessage() : UcmdbConstant.ERROR, 3000);
				resultFuture.complete(false);
			}

		}, event -> {
			resultFuture.complete(false);

		}, event -> {
			resultFuture.complete(true);
		});

		return resultFuture;
	}
	
	@Override
	protected void initMap() {
		if(editedElement != null && editedElement.getId() != null ) {
			googleMapOverlay.selectItem(UcmdbServices.getInstance().getSiteLayerService().getLayerId(), editedElement.getId(), true,feature -> {
				feature.setIcon(AppConst.GMAP_DEFAULT_ICON);
				feature.setTitle(editedElement.getName());
			});
		}
	}
}