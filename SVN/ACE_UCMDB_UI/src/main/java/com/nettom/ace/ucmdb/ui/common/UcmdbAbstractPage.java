package com.nettom.ace.ucmdb.ui.common;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Qualifier;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.mobinets.nep.client.model.common.PersistentEntity;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.service.UcmdbAbstractService;
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ImportCsvContainer;
import com.nettom.ace.ucmdb.ui.errors.PermissionDeniedView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;
import com.vaadin.flow.component.tabs.TabsVariant;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.RouterLayout;
import com.vaadin.flow.router.RouterLink;

/**
 *
 * @author Manita
 *
 * @param <E>
 * @param <ID>
 */

@JsModule("./styles/shared-styles.js")
public abstract class UcmdbAbstractPage<E extends PersistentEntity<ID>, ID> extends VerticalLayout
		implements BeforeEnterObserver, RouterLayout {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	protected static final String CONFIRM = getTranslation("ucmdb.ui.page.button.confirm");
	protected static final String CANCEL = getTranslation("ucmdb.ui.page.button.cancel");
	private UcmdbAbstractService<E, String, ? extends AbstractEntityRepository<E, String>> entityService;
	protected GMapOverlay googleMapOverlay;
 	protected VerticalLayout contentLayout;
	protected VerticalLayout mainLayout;
	protected Tabs tabs;
	protected Tab editTab;
	protected Tab reportTab;
	protected Tab addTab;
	protected Tab importCsvTab;
	

  	protected E selectedElement;
	protected PossibleNodeType nodeType;

	protected HashMap<Integer, RouterLink> mapTabToLink;
	protected Integer reportTabId = null;
	protected Map<String, List<String>> queryParameters = new HashMap<>();

	

	public UcmdbAbstractPage(
			UcmdbAbstractService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
			@Qualifier("googleMapOverlayForInv") GMapOverlay googleMapOverlay) {
		super();
		this.entityService = entityService;
		this.googleMapOverlay = googleMapOverlay;
		setPadding(false);
		setMargin(false);
		setSizeFull();
		contentLayout = new VerticalLayout();
		mainLayout = new VerticalLayout();
		mainLayout.setPadding(false);
		mainLayout.setMargin(false);
		contentLayout.setPadding(false);
		contentLayout.setMargin(false);
		mainLayout.setSizeFull();
		this.tabs = new Tabs();
		tabs.addThemeVariants(TabsVariant.LUMO_HIDE_SCROLL_BUTTONS);
		tabs.setOrientation(Orientation.HORIZONTAL);
		add(tabs);
		mapTabToLink = new HashMap<Integer, RouterLink>();
		tabs.addClassName("page-sticky-tabs");
		tabs.setWidthFull();
		getStyle().set("margin-top", "10px");
		setId("ucmdb-abstract-page");
	}

	public UcmdbAbstractPage(
			UcmdbAbstractService<E, String, ? extends AbstractEntityRepository<E, String>> entityService) {
		super();
		this.entityService = entityService;
		setPadding(false);
		setMargin(false);
		setSizeFull();
		contentLayout = new VerticalLayout();
		mainLayout = new VerticalLayout();
		mainLayout.setPadding(false);
		mainLayout.setMargin(false);
		contentLayout.setPadding(false);
		contentLayout.setMargin(false);
		mainLayout.setSizeFull();
		this.tabs = new Tabs();
		tabs.addThemeVariants(TabsVariant.LUMO_HIDE_SCROLL_BUTTONS);
		tabs.setOrientation(Orientation.HORIZONTAL);
		add(tabs);
		mapTabToLink = new HashMap<Integer, RouterLink>();
		tabs.addClassName("page-sticky-tabs");
		tabs.setWidthFull();
		getStyle().set("margin-top", "10px");
		setId("ucmdb-abstract-page");
	}

	protected String getReportTabTitle() {
		return "Edit ";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		queryParameters= event.getLocation().getQueryParameters().getParameters();
		if (!canActivate())
			event.rerouteTo(PermissionDeniedView.class);
	}

	protected String getObjectId(E selectedElement) {
		return null;
	}

	protected E loadSelectedElement(String editedelementId) {
		return null;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	public UcmdbAbstractService<E, String, ? extends AbstractEntityRepository<E, String>> getEntityService() {
		return entityService;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
	}

	
	protected Tab openTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId, boolean enabled, boolean isCreate,Map<String,List<String>> params) {
		for (Tab tab : tabs.getChildren().map(Tab.class::cast).collect(Collectors.toList()))
			if (tab.getLabel().equals(title)) {
				tabs.setSelectedTab(tab);
				return tab;
			}

		return createTab(title, viewClass, closableTab, elementId, enabled, isCreate,params);
	}
	
	
	protected Tab openTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId) {
		return openTab(title, viewClass, closableTab,elementId,true);
	}
	protected Tab openTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId,boolean enabled) {
		for (Tab tab : tabs.getChildren().map(Tab.class::cast).collect(Collectors.toList()))
			if (tab.getLabel().equals(title)) {
				tabs.setSelectedTab(tab);
				return tab;
			}

		return createTab(title, viewClass, closableTab, elementId,enabled, false,queryParameters);
	}
	protected Tab openTab(String title, Class<? extends Component> viewClass, boolean closableTab,boolean enabled) {
		for (Tab tab : tabs.getChildren().map(Tab.class::cast).collect(Collectors.toList()))
			if (tab.getLabel().equals(title)) {
				tabs.setSelectedTab(tab);
				tab.setEnabled(enabled);
				return tab;
			}
		Tab newTab= createTab(title, viewClass, closableTab, null,enabled, false,queryParameters);
		newTab.setEnabled(true);
		return newTab;
	}
	protected Tab openTab(String title, Class<? extends Component> viewClass, boolean closableTab) {
		return openTab(title, viewClass, closableTab,true);
	}
	protected Tab openTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId,
			String permission_name,Map<String,List<String>> params) {
		for (Tab tab : tabs.getChildren().map(Tab.class::cast).collect(Collectors.toList())) {
			if (tab.getLabel().equals(title)) {
				tabs.setSelectedTab(tab);
				return tab;
			}

			if (!SecurityUtils.isAccessGranted(permission_name))
				tab.setEnabled(false);
		}

		return createTab(title, viewClass, closableTab, elementId,SecurityUtils.isAccessGranted(permission_name), false,params);
	}
	protected Tab openTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId,
			String permission_name) {
		for (Tab tab : tabs.getChildren().map(Tab.class::cast).collect(Collectors.toList())) {
			if (tab.getLabel().equals(title)) {
				tabs.setSelectedTab(tab);
				return tab;
			}

			if (!SecurityUtils.isAccessGranted(permission_name))
				tab.setEnabled(false);
		}

		return createTab(title, viewClass, closableTab, elementId,SecurityUtils.isAccessGranted(permission_name), false,queryParameters);
	}
	protected Tab createTab(String title, Class<? extends Component> viewClass, boolean closableTab) {
		return createTab(title, viewClass, closableTab,null,true, false,queryParameters);
	}
	protected Tab createTab(String title, Class<? extends Component> viewClass, boolean closableTab,boolean enabled) {
		return createTab(title, viewClass, closableTab,null,enabled, false,queryParameters);
	}

	private Tab createTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId,boolean enabled,  boolean isCreate,Map<String,List<String>> params) {
		Icon closeButton = new Icon(VaadinIcon.CLOSE_SMALL);
		closeButton.setClassName("button-close-ucmdb-abstract-page");
		RouterLink link = new RouterLink(title, viewClass);
		if (elementId != null) {
			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(elementId));
			QueryParameters param = new QueryParameters(parameters);
			link.setQueryParameters(param);
		}
		
		if (isCreate) {
			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			link.setQueryParameters(param);
		}
		if (params != null) {
			Map<String, List<String>> existingParams = new HashMap<>();
			if (link.getQueryParameters().isPresent()) {
				existingParams.putAll(link.getQueryParameters().get().getParameters());
			}
			existingParams.putAll(params);
			QueryParameters param = new QueryParameters(existingParams);
			link.setQueryParameters(param);
		}

		if (!closableTab)
			closeButton.setVisible(false);
		HorizontalLayout tabLayout = new HorizontalLayout(link, closeButton);
		tabLayout.setSpacing(false);
		tabLayout.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);

		Tab tab = new Tab(tabLayout);
		closeButton.addClickListener(event -> {

			if (reportTab != null) {
				RouterLink reportLink = mapTabToLink.get(tabs.indexOf(reportTab));
				reportLink.getElement().callJsFunction("click");
			}

		});

		tabs.add(tab);
 		mapTabToLink.put(tabs.indexOf(tab), link);		
		 
		return tab;

	}

	protected void buidTabBeforeEnter(String newElementTabTitle, String editElementTabTitle, Class newContainer,
			Class editContainer, Class<? extends ImportCsvContainer<?>> importContainer, BeforeEnterEvent event) {

		if (event.getLocation().getSegments().get(event.getLocation().getSegments().size() - 1)
				.equals(AppRouteConstant.CSV_IMPORT)) {
			if(importCsvTab==null || !mapTabToLink.containsKey(tabs.indexOf(importCsvTab))) {
				importCsvTab = openTab("Import Csv", importContainer, true);
			} 
			tabs.setSelectedTab(importCsvTab);
			 
			 
		} else
			buidTabBeforeEnter(newElementTabTitle, editElementTabTitle, newContainer, editContainer, event);
	}
	

	protected void buidTabBeforeEnterComponent(
	        String newElementTabTitle,
	        String editElementTabTitle,
	        Class newContainer,
	        Class editContainer,
	        Class<? extends ImportCsvContainer<?>> firstImportContainer,
	        Class<? extends ImportCsvContainer<?>> secondImportContainer,   
	        BeforeEnterEvent event) {

	   
	    if (event.getLocation().getSegments()
	            .get(event.getLocation().getSegments().size() - 1)
	            .equals(AppRouteConstant.CSV_IMPORT)) {

	        
	        if (importCsvTab == null || !mapTabToLink.containsKey(tabs.indexOf(importCsvTab))) {
	            importCsvTab = openTab("Import Csv", firstImportContainer, true);
	        }
	        tabs.setSelectedTab(importCsvTab);
	    }

	    else if (event.getLocation().getSegments()
	            .get(event.getLocation().getSegments().size() - 1)
	            .equals("ont-logical-configuration-page")) {

	  
	        if (importCsvTab == null || !mapTabToLink.containsKey(tabs.indexOf(importCsvTab))) {
	            importCsvTab = openTab("Import Logical Config", secondImportContainer, true);
	        }
	        tabs.setSelectedTab(importCsvTab);
	    }

	    else {
	        // fallback standard
	        buidTabBeforeEnter(newElementTabTitle, editElementTabTitle, newContainer, editContainer, event);
	    }
	}

	protected void buidTabBeforeEnter(String newElementTabTitle, String editElementTabTitle, Class newContainer, Class editContainer,
			BeforeEnterEvent event) {		
		Optional<String> elementId = event.getLocation()
               .getQueryParameters()
               .getParameters()
               .getOrDefault(AppConst.ELEMENT_ID, Collections.emptyList())
               .stream()
               .findFirst(); 
		
		if (elementId.isPresent())
			elementId = Optional.of(UcmdbUIUtils.urlDecode(elementId.get()));
		
		if (elementId.isPresent()) {
			if (editTab == null || !mapTabToLink.containsKey(tabs.indexOf(editTab))) {
				try {
					editTab = openTab(editElementTabTitle + " : " + elementId.get(), editContainer, true, elementId.get(),true);
					tabs.setSelectedTab(editTab);
					if (this.addTab != null) {
						this.mapTabToLink.remove(tabs.indexOf(addTab));
						this.tabs.remove(addTab);
						
						Map<Integer, RouterLink> newMap = new LinkedHashMap<>();

					    List<Component> tabList = this.tabs.getChildren()
					                                       .collect(Collectors.toList());

					    for (int i = 0; i < tabList.size(); i++) {
					        RouterLink link = this.mapTabToLink.get(i);
					        newMap.put(i, link);
					    }

					    this.mapTabToLink.clear();
					    this.mapTabToLink.putAll(newMap);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
//			tabs.setSelectedTab(importCsvTab);
		} 
		
		else
		{
			List<String> createParam = event.getLocation().getQueryParameters().getParameters().get(AppConst.CREATE);
			if (createParam != null && createParam.size() > 0 && Boolean.parseBoolean(createParam.get(0))) {
				if (Boolean.parseBoolean(createParam.get(0)) == true) {
					if (addTab == null || !mapTabToLink.containsKey(tabs.indexOf(addTab))) {
						addTab = openTab(newElementTabTitle, newContainer, true, null,true, true,queryParameters);
						tabs.setSelectedTab(addTab);
						if (this.editTab != null) {
							this.mapTabToLink.remove(tabs.indexOf(editTab));
							this.tabs.remove(editTab);
						}
					}
				}
			} else {
				if (this.editTab != null) {
					this.mapTabToLink.remove(tabs.indexOf(editTab));
					this.tabs.remove(editTab);
				}
				if (this.addTab != null) {
					this.mapTabToLink.remove(tabs.indexOf(addTab));
					this.tabs.remove(addTab);
				}
				if (this.importCsvTab != null) {
					this.mapTabToLink.remove(tabs.indexOf(importCsvTab));
					this.tabs.remove(importCsvTab);
				}
				if(reportTab!=null) {
					tabs.setSelectedTab(reportTab);
				}
			}
		}

	}

	protected boolean canActivate() {
		return true;
	}
}
