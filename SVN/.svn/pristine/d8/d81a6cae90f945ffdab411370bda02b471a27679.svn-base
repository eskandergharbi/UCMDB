package com.nettom.ace.ucmdb.ui.views.container;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapEmbededToolbarView;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.common.AbstractAceElementEditComponent;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.errors.PermissionDeniedView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.BeforeLeaveEvent;
import com.vaadin.flow.router.BeforeLeaveObserver;

public abstract class ContentContainer<E extends PersistentEntity<?>> extends VerticalLayout
		implements BeforeEnterObserver, BeforeLeaveObserver {

	private static final long serialVersionUID = 1L;

	protected int pageNum=0;
	protected int pageSize=5;
	protected String category="ALL";
	
	protected String elementObjectId;
	protected Component component;
	protected Map<String, List<String>> queryParameters;
 
	public ContentContainer() {
		super();
		setId("content-container");
	}

	public void setContent(Component component) {
		this.removeAll();
		this.component = component;
		if (component != null)
			add(component);
		setFlexGrow(1, this);
		setSizeFull();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		if (!canActivate())
			event.rerouteTo(PermissionDeniedView.class);
		this.elementObjectId = null;
		queryParameters = new HashMap<>();
		if(event.getLocation().getQueryParameters().getParameters()!=null)
         queryParameters.putAll(event.getLocation().getQueryParameters().getParameters()) ;

		Optional<String> elementIdOpt = queryParameters
                    .getOrDefault(AppConst.ELEMENT_ID, Collections.emptyList())
                    .stream()
                    .findFirst();
		
		if (elementIdOpt.isPresent())	 
			this.elementObjectId = UcmdbUIUtils.urlDecode(elementIdOpt.get());
		Optional<String> pageNumOpt = queryParameters
                .getOrDefault(AppConst.PAGE_NUM, Collections.emptyList())
                .stream()
                .findFirst();
	
	if (pageNumOpt.isPresent())	 
		this.pageNum = Integer.valueOf(UcmdbUIUtils.urlDecode(pageNumOpt.get()));

	Optional<String> pageSizeOpt = queryParameters
            .getOrDefault(AppConst.PAGE_SIZE, Collections.emptyList())
            .stream()
            .findFirst();

if (pageSizeOpt.isPresent())	 
	this.pageSize = Integer.valueOf(UcmdbUIUtils.urlDecode(pageSizeOpt.get()));

Optional<String> categoryOpt = queryParameters
.getOrDefault(AppConst.CATEGORY, Collections.emptyList())
.stream()
.findFirst();

if (categoryOpt.isPresent())	 
this.category = UcmdbUIUtils.urlDecode(categoryOpt.get());
	}

	@Override
	public void beforeLeave(BeforeLeaveEvent event) {
		if (component instanceof AbstractAceElementEditComponent<?>) {

			AbstractAceElementEditComponent<E> editComponent = (AbstractAceElementEditComponent<E>) component;

			if (editComponent.isDirty()) {
				BeforeLeaveEvent.ContinueNavigationAction action = event.postpone();

				CompletableFuture<Boolean> saveFuture = editComponent.beforeLeaveCheck();
				saveFuture.thenAccept(saveSuccessful -> {
					if (saveSuccessful) {
						action.proceed();
					} else {
						getParent().ifPresent(parent -> {
							AbstractTabComponent<E> parentView = (AbstractTabComponent<E>) parent;
							parentView.getTabs().setSelectedIndex(parentView.getPreviousTabIndex());
							event.rerouteTo(event.getLocation().getPath());
						});
					}
				});
			}
		}
	}

	protected boolean canActivate() {
		return true;
	}
	
	public VerticalLayout getMapComponent(GMapOverlay googleMapOverlay) {
		GMapEmbededToolbarView mapLayout = new GMapEmbededToolbarView(googleMapOverlay);
		mapLayout.setupSearchPlacesControl();
		mapLayout.setupLayerSelectionControl();
		mapLayout.setupLabelFilterControl();
		
		mapLayout.addClassName("border-resize");
		googleMapOverlay.setHeightFull();
		googleMapOverlay.getStyle().set("margin", "10px");
		mapLayout.add(googleMapOverlay);
		
 		return mapLayout;
	}
}
