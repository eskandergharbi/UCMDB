package com.nettom.ace.ucmdb.ui.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.gis.support.types.LatLng;
import com.nettom.ace.gis.ui.googlemap.vaadin.components.GMapMarker;
import com.nettom.ace.gis.ui.googlemap.vaadin.components.GMapPolygon;
import com.nettom.ace.gis.ui.googlemap.vaadin.components.GMapPolyline;
import com.nettom.ace.gis.ui.googlemap.vaadin.data.MapDataProvider;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapEmbededToolbarView;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.exception.UcmdbWarning;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.SubNetStatus;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.gis.layers.SiteLayerService;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.NotFoundView;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.DetachEvent;
import com.vaadin.flow.component.HasValue;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.BeforeEnterEvent;

/**
 *
 * @author Manita
 *
 */
@JsModule("./styles/shared-styles.js")
public abstract class AbstractAceElementEditComponent<E extends PersistentEntity<?>> extends AbstractDetailsComponent {

	private static final long serialVersionUID = 1L;

	protected static final String BUTTON_OK = getTranslation("ucmdb.view.btn.ok");
	protected VerticalLayout elementDetailsLayout;
	protected FormLayout elementPropertiesformLayout = null;
	protected VerticalLayout mapLayout;
	protected GMapOverlay googleMapOverlay;
	protected GisContext gMapBuilder;
	protected Button saveButton;
	protected Button fullscreenButton;
	private List<GMapMarker> markers = new ArrayList<>();

	protected DatePicker insertDate;
	protected DatePicker updateDate;
	protected TextField insertedBy;
	protected TextField updatedBy;

	protected E editedElement;
	protected Binder<E> invElementBinder;
	protected PossibleNodeType nodeType;
	protected UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService;
	protected NetStatusComponent netStatusComponent;
	protected SplitLayout mainLayoutNew;
	protected Map<HasValue<?, ?>, Object> originalValues = new HashMap<>();
	private boolean includeZoomBtn = true;
	// old
	protected static final String PHYSICAL_CONFIGURATION = getTranslation("ucmdb.view.tab.physical.configuration");
	protected static final String CUSTOMIZABLE_CONFIGURATION = getTranslation(
			"ucmdb.view.tab.customizable_configuration");
	protected static final String H_20_PX = "20px";
	public static final String TAB_KEY = "tab";
	private Tabs tabs;
	private Map<String, Component> tabSet = new HashMap<String, Component>();
	private VerticalLayout mainLayout;
	private VerticalLayout tabContent;
	protected int seletedTab = 0;
	protected Class clazz;
	protected boolean isEditView;
	protected boolean forcePageLeaving;
	protected String neObjectId;

	protected Map<String, List<String>> paramValues = new HashMap<String, List<String>>();
	protected Map<String, List<String>> queryParameters;

	public AbstractAceElementEditComponent() {
		super();
	}
	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementObjectId, PossibleNodeType nodeType, GisContext gmapBuilder) {
		this();
		this.gMapBuilder = gmapBuilder;
		this.nodeType = nodeType;
		this.entityService = entityService;
		E nepObject = loadElement(elementObjectId);
		if (nepObject == null) {
			UcmdbUIUtils.navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
		// initUI();
	}
	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementObjectId, PossibleNodeType nodeType, GisContext gmapBuilder,Map<String,List<String>> params) {
		this();
		this.gMapBuilder = gmapBuilder;
		this.nodeType = nodeType;
		this.entityService = entityService;
		this.queryParameters=params ;
		E nepObject = loadElement(elementObjectId);
		if (nepObject == null) {
			UcmdbUIUtils.navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
		// initUI();
	}
	
	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementObjectId, PossibleNodeType nodeType, GisContext mapBuilder, Class clazz) {
		this();
		this.clazz = clazz;
 		this.nodeType = nodeType;
		this.entityService = entityService;
		this.gMapBuilder = mapBuilder;
		E nepObject = loadElement(elementObjectId);
		if (nepObject == null) {
			UI.getCurrent().navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
	}
	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementObjectId, Class clazz) {
		this();
		this.clazz = clazz;
		this.entityService = entityService;
 		E nepObject = loadElement(elementObjectId);
		if (nepObject == null) {
			UI.getCurrent().navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
	}
	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementObjectId, PossibleNodeType nodeType, GisContext mapBuilder, Class clazz,
			Map<String, List<String>> queryParameters) {
		this();
		this.clazz = clazz;
		this.gMapBuilder = mapBuilder;
		this.nodeType = nodeType;
		this.entityService = entityService;
		this.queryParameters = queryParameters;
		// E nepObject = loadElementData(elementObjectId);
		E nepObject = loadElement(elementObjectId);
		if (nepObject == null) {
			UcmdbUIUtils.navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
		// initUI();
	}
	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementObjectId, PossibleNodeType nodeType,Class clazz) {
		this();
		this.nodeType = nodeType;
		this.entityService = entityService;
		this.clazz = clazz;
		E nepObject = loadElement(elementObjectId);
		if (nepObject == null) {
			UI.getCurrent().navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
	}

	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementObjectId, PossibleNodeType nodeType) {
		this();
		this.nodeType = nodeType;
		this.entityService = entityService;
		E nepObject = loadElement(elementObjectId);
		if (nepObject == null) {
			UcmdbUIUtils.navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
	}
	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			String elementObjectId) {
		this();
 		this.entityService = entityService;
		E nepObject = loadElement(elementObjectId);
		if (nepObject == null) {
			UI.getCurrent().navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
	}

	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> service,
			String subEntityName, PossibleNodeType possibleNodeType, String elementObjectId) {
		this();
		this.nodeType = possibleNodeType;
		this.entityService = service;
		neObjectId = elementObjectId;
		E nepObject = loadElement(subEntityName);
		if (nepObject == null) {
			UcmdbUIUtils.navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());

	}

	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> service,
			String elementObjectId, PossibleNodeType nodeType, boolean includeZoomBtn) {
		this();
		this.nodeType = nodeType;
		this.entityService = service;
		this.includeZoomBtn = includeZoomBtn;
		E nepObject = loadElement(elementObjectId);
		if (nepObject == null) {
			UcmdbUIUtils.navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
	}

	public AbstractAceElementEditComponent(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> service,
			String subEntityName, PossibleNodeType possibleNodeType, String elementObjectId,
			Map<String, List<String>> paramsValues) {
		this();
		this.nodeType = possibleNodeType;
		this.entityService = service;
		neObjectId = elementObjectId;
		this.paramValues = paramsValues;
		E nepObject = loadElement(subEntityName);
		if (nepObject == null) {
			UcmdbUIUtils.navigate(NotFoundView.class);
			return;
		}
		originalValues = new HashMap<>();
		netStatusComponent = new NetStatusComponent(getPointElementType(), getCurrentNetStatus(),
				getCurrentSubNetStatus());
		add(toolBarLayout(), getContent());
	}

	protected Button createSaveButton() {
		Image floppyDiskIcon = new Image("images/save-16x16.png", "Floppy Disk Icon");

		Button saveButton = new Button(floppyDiskIcon);
		saveButton.addClickListener(event -> {
			handleSaveAction();

		});
		saveButton.getElement().getStyle().set("padding", "5px");
		saveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		return saveButton;
	}

	public CompletableFuture<Boolean> handleSaveAction() {
		CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
		invElementBinder.validate();
		if (!invElementBinder.isValid()) {
			resultFuture.complete(false);
			return resultFuture;
		}
		DialogUtils.createConfirmDialog("", UcmdbI18NProvider.getTranslation("ace.ucmdb.save.confirm.message"), "Save",
				event -> {
					try {
						this.invElementBinder.validate();
						if (this.invElementBinder.isValid()) {
							this.saveAction();
							this.invElementBinder.setBean(this.editedElement);
							storeOriginalValues(elementPropertiesformLayout.getChildren());
							if (netStatusComponent != null && netStatusComponent.getFollowedAttLayout() != null)
								storeOriginalValues(netStatusComponent.getFollowedAttLayout().getChildren());
						}

						NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully",
								3000);
						this.invElementBinder = new Binder<>();
						this.invElementBinder.readBean(editedElement);
						resultFuture.complete(true);
					} catch (Exception e) {
						getLogger().error("Error while Saving Element :", e);
						NotificationManager.autoCloseableErrorNotification(
								e.getMessage() != null ? e.getMessage() : "Error while saving", 5000);
						resultFuture.complete(false);
					}

				}, event -> {
					resultFuture.complete(false);

				});

		return resultFuture;
	}

	public CompletableFuture<Boolean> beforeLeaveCheck() {
		CompletableFuture<Boolean> resultFuture = new CompletableFuture<>();
		if (forcePageLeaving || !isDirty()) {
			resultFuture.complete(true);
			return resultFuture;
		}
		/*
		 * if(!this.invElementBinder.validate().isOk()) { resultFuture.complete(false);
		 * return resultFuture; }
		 */
		DialogUtils.beforeLeaveConfirmDialog(event -> {
			try {
				if (this.invElementBinder.validate().isOk()) {

					this.saveAction();
					NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully",
							3000);
					resultFuture.complete(true);
				} else {
					resultFuture.complete(false);
				}
			} catch (Exception e) {
				getLogger().error("Error while Saving Element :", e);
				NotificationManager.autoCloseableErrorNotification(
						e.getMessage() != null ? e.getMessage() : "Error while saving", 5000);
				resultFuture.complete(false);
			}

		}, event -> {
			resultFuture.complete(false);

		}, event -> {
			resultFuture.complete(true);
		});

		return resultFuture;
	}

	protected E loadElementDataById(String elementId) {
		if (elementId != null)
			editedElement = this.entityService.loadById(elementId);
		invElementBinder = new Binder<E>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}

	public SplitLayout getMainLayoutNewLayout() {
		return mainLayoutNew;
	}

	protected VerticalLayout getMapElement() {
		return this.mapLayout;
	}

	protected Component getElementPropertiesLayout() {
		elementDetailsLayout = new VerticalLayout();
		elementDetailsLayout.addClassName("element-properties");
		elementPropertiesformLayout = new FormLayout();
		elementPropertiesformLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));

		Image fullscreenIcon = new Image("images/fullscreen.png", "Fullscreen Icon");

		fullscreenButton = new Button(fullscreenIcon, event -> toggleFullScreen(elementDetailsLayout));
		fullscreenButton.addClassName("icon-button");
		fullscreenButton.getElement().setProperty("title", "Toggle fullscreen");

		fullscreenButton.getElement()
				.executeJs("var buttonElement = this;" + "var imageElement = buttonElement.querySelector('img');"
						+ "document.addEventListener('fullscreenchange', function() {"
						+ "   if (document.fullscreenElement) {"
						+ "       buttonElement.setAttribute('title', 'Back to normal screen');"
						+ "       imageElement.setAttribute('src', 'images/notfullscreen.png');" + "   } else {"
						+ "       buttonElement.setAttribute('title', 'Toggle fullscreen');"
						+ "       imageElement.setAttribute('src', 'images/fullscreen.png');" + "   }" + "});");

		if (includeZoomBtn)
			elementDetailsLayout.add(fullscreenButton, elementPropertiesformLayout);
		else
			elementDetailsLayout.add(elementPropertiesformLayout);

		return elementDetailsLayout;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	
	public static String getTranslationWithParams(String key,Object ...params) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale(),params);
	}

	protected void deleteAction() throws UcmdbException {

	}

	protected void initMap() {
		this.googleMapOverlay.clearMarkers(markers.stream());
		markers.clear();
		
		for (LatLng loc : getLocations()) {
			GMapMarker gMapMarker = new GMapMarker(loc.toString(), getGMapMarkerDescription(), loc);
			gMapMarker.addInfoWindow(getGMapMarkerDescription());
			markers.add(gMapMarker);

			this.googleMapOverlay.setCenter(loc);
		}

		this.googleMapOverlay.addMarkers(markers);
		this.googleMapOverlay.zoomToDefault();
		applyThemeFromLocalStorage();
//		new GetGoogleMapDiv(googleMapOverlay);
	}
 
	private void applyThemeFromLocalStorage() {
		UI.getCurrent().getPage().executeJs("return localStorage.getItem('darkMode') === 'true'").then(result -> {
			boolean isDarkMode = result.asBoolean();
			this.googleMapOverlay.setDarkMode(isDarkMode);
		});
	}

	protected String getGMapMarkerDescription() {
		return "";
	}

	protected List<LatLng> getLocations() {
		return Arrays
				.asList(new LatLng(UcmdbServices.getInstance().getNepGeneralPreferencesService().getDefaultLatitude(),
						UcmdbServices.getInstance().getNepGeneralPreferencesService().getDefaultLongitude()));
	}

	@Override
	protected void onDetach(DetachEvent detachEvent) {
		if (this.markers != null && !this.markers.isEmpty() && this.googleMapOverlay != null) {
			this.googleMapOverlay.clearMarkers(this.markers.stream());
		}
		super.onDetach(detachEvent);
		this.removeAll();
	}

	@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
		if (includeMap())
			this.initMap();

	}

	@Override
	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		System.out.println(event);
	}

	protected abstract PointElementType getPointElementType();

	protected NetStatus getCurrentNetStatus() {
		return null;
	}

	protected SubNetStatus getCurrentSubNetStatus() {
		return null;
	}

	public PossibleNodeType getNodeType() {
		return nodeType;
	}

	protected void addCommonFields() {
		netStatusComponent.getFollowedAttLayout().add(netStatusComponent.getNepStatusCombo(),
				netStatusComponent.getProvisionnedDate(), netStatusComponent.getSubNetStatusCombo());
		elementPropertiesformLayout.add(netStatusComponent.getFollowedAttLayout(), 3);

	}

	public E getEditedElement() {
		return editedElement;
	}

	protected GMapPolyline createStyledPolyline(List<LatLng> points, String color) {
		GMapPolyline polyline = new GMapPolyline(points);
		if (color != null)
			polyline.setStrokeColor(color);
		return polyline;
	}

	protected GMapPolygon createStyledPolygon(List<LatLng> points, String color, String backgroundColor) {
		GMapPolygon polygon = new GMapPolygon(points);
		if (color != null)
			polygon.setStrokeColor(color);
		if (backgroundColor != null)
			polygon.setFillColor(backgroundColor);
		return polygon;
	}

	public List<GMapMarker> getMarkers() {
		return markers;
	}

	@Override
	protected Component getContent() {

		setMargin(false);
		setPadding(false);
		setSizeFull();
		setHeightFull();
		if (includeMap()) {

			mapLayout = new VerticalLayout(buildGmapToolbarView());
			mapLayout.setSizeFull();
			mapLayout.setHeightFull();
			initMap();
			mainLayoutNew = new SplitLayout(getElementPropertiesLayout(), mapLayout);

			mainLayoutNew.setSplitterPosition(70);
			mainLayoutNew.setSizeFull();
			mainLayoutNew.setHeightFull();

			mainLayoutNew.getStyle().set("margin-top", "0px");
			mainLayoutNew.getStyle().set("padding-top", "0px");
			mainLayoutNew.getStyle().set("border-top", "0px");

			return mainLayoutNew;
		} else {
			googleMapOverlay = null;
			return getElementPropertiesLayout();
		}
	}

	private GMapEmbededToolbarView buildGmapToolbarView() {
		if (googleMapOverlay == null) {
			MapDataProvider mapDataProvider = new MapDataProvider(this.gMapBuilder.getLayers());
			googleMapOverlay = new GMapOverlay(this.gMapBuilder.getMapConfig(), mapDataProvider);
			googleMapOverlay.setWorkingAreaLayer(SiteLayerService.SITE_LAYERID);
			googleMapOverlay.setLayerfilterControl(true);// hide layer elements filter.
			googleMapOverlay.setLayerselectionControl(true);// hide layers selection control
			googleMapOverlay.setFitboundsControl(true);// hide fitbounds button
		}

		GMapEmbededToolbarView mapLayout = new GMapEmbededToolbarView(googleMapOverlay);
		mapLayout.setupLayerSelectionControl();

		mapLayout.addClassName("border-resize");
		googleMapOverlay.setHeightFull();
		googleMapOverlay.getStyle().set("margin", "10px");
		applyThemeFromLocalStorage();

//		}
		return mapLayout;
	}


	@Override
	protected HorizontalLayout toolBarLayout() {
		if (includeSave()) {
			super.toolBarLayout();

			saveButton = createSaveButton();
			actionsLayout.add(saveButton);

			return actionsLayout;
		}
		return super.toolBarLayout();
	}

	private void toggleFullScreen(Component component) {
		component.getElement().executeJs("if (!document.fullscreenElement) {" + "   this.requestFullscreen();"
				+ "} else if (document.exitFullscreen) {" + "   document.exitFullscreen();" + "}");

		component.getElement().executeJs(
				"this.style.backgroundColor = 'white';" + "this.style.width = '100%';" + "this.style.height = '100%';");
	}

	protected abstract void saveAction() throws UcmdbException, UcmdbWarning;

	protected void storeOriginalValues(Stream<Component> children) {
		children.forEach(component -> {
			if (component instanceof HasValue<?, ?>) {
				HasValue<?, ?> field = (HasValue<?, ?>) component;
				originalValues.put(field, field.getValue());
			}
		});
	}

	@Override
	public boolean isDirty() {
		for (Map.Entry<HasValue<?, ?>, Object> entry : originalValues.entrySet()) {
			HasValue<?, ?> field = entry.getKey();
			Object originalValue = entry.getValue();
			if (!Objects.equals(originalValue, field.getValue())) {
				return true;
			}
		}
		return false;
	}

	public VerticalLayout getMainLayout() {
		return mainLayout;
	}

	protected void addToTab(Tab... addedTabs) {
		this.tabs.add(addedTabs);
	}

	protected void setTabContent(Component component) {
		if (this.tabContent == null)
			this.tabContent = new VerticalLayout();
		this.tabContent.removeAll();
		this.tabContent.add(component);
	}

	public VerticalLayout getLayout() {
		return elementDetailsLayout;
	}

	public abstract boolean includeMap();

	private boolean save = true;

	public boolean includeSave() {
		return save;
	}

	/**
	 *
	 * @param elementObjectId represent an unique identifier of the element( it is
	 *                        <> from the databse id) , for some case we use name of
	 *                        the object
	 * @return
	 */
	protected abstract E loadElement(String elementObjectId);

	public Binder<E> getBinder() {
		return invElementBinder;
	}

	protected boolean isEdit() {
		return this.getEditedElement() != null && this.editedElement.getId() != null;
	}

}
