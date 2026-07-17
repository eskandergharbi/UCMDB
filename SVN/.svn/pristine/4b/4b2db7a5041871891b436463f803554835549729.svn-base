package com.nettom.ace.ucmdb.ui.common;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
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
import com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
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
public abstract class AbstractSubPage<E extends PersistentEntity<ID>, ID> extends VerticalLayout
implements BeforeEnterObserver, RouterLayout {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	protected static final String CONFIRM = getTranslation("ucmdb.ui.page.button.confirm");
	protected static final String CANCEL = getTranslation("ucmdb.ui.page.button.cancel");
	private UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService;
	protected GMapOverlay googleMapOverlay;
	protected VerticalLayout contentLayout;
	protected VerticalLayout mainLayout;
	protected Tabs tabs;
 	protected Tab editTab;
	protected Tab reportTab;
 	protected Tab addTab;
 	

	protected E selectedElement;
	protected PossibleNodeType nodeType;
	protected HashMap<Integer, RouterLink> mapTabToLink;
	protected Integer reportTabId = null;

	protected String elementObjectId;
	
	

	public AbstractSubPage(
			UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService,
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
		tabs.addClassName("sticky-tabs");
		tabs.setWidthFull();
		getStyle().set("margin-top", "10px");
	}

	public AbstractSubPage(UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> entityService) {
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
		tabs.addClassName("sticky-tabs");
		getStyle().set("margin-top", "10px");
		tabs.setWidthFull();
	}

	protected String getReportTabTitle() {
		return "Elements ";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		Map<String, List<String>> queryParameters = event.getLocation().getQueryParameters().getParameters();
		Optional<String> elementId = queryParameters.getOrDefault(AppConst.ELEMENT_ID, Collections.emptyList())
                                  .stream()
                                  .findFirst();
		if(elementId.isPresent()) {
			elementObjectId = UcmdbUIUtils.urlDecode(elementId.get());
		}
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

	public UcmdbGenericEntityService<E, String, ? extends AbstractEntityRepository<E, String>> getEntityService() {
		return entityService;
	}

	public void setNodeType(PossibleNodeType nodeType) {
		this.nodeType = nodeType;
	}

	@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
	}

	protected Tab openTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId) {
		for (Tab tab : tabs.getChildren().map(Tab.class::cast).collect(Collectors.toList())) {
			if (tab.getLabel().equals(title)) {
				tabs.setSelectedTab(tab);
				return tab;
			}
		}

		return createTab(title, viewClass, closableTab, elementId);
	}

	private Tab createTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId) {
		Icon closeButton = new Icon(VaadinIcon.CLOSE_SMALL);
		closeButton.setClassName("button-close-ucmdb-abstract-sub-page");
		RouterLink link = new RouterLink(title, viewClass);
		if (elementId != null) {
			Map<String, List<String>> params = new HashMap<String, List<String>>();
			params.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(elementId, AppConst.ELEMENT_ID)));
			link.setQueryParameters(new QueryParameters(params));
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
		tabs.setSelectedTab(tab);
		mapTabToLink.put(tabs.indexOf(tab), link);

		return tab;

	}

	protected void buidTabBeforeEnter(String newNode, String editNode, Class newContainer, Class editContainer,
			BeforeEnterEvent event) {
			Optional<String> elementId = event.getLocation()
                   .getQueryParameters()
                   .getParameters()
                   .getOrDefault(getSubParamName(), Collections.emptyList())
                   .stream()
                   .findFirst(); 
		if (elementId.isPresent()) {
			if (editTab == null || !mapTabToLink.containsKey(tabs.indexOf(editTab))) {
				try {
					String decodedElementId = UcmdbUIUtils.urlDecode(elementId.get());
					editTab = openTab(editNode + " : " + decodedElementId, editContainer, true, decodedElementId);
					if (this.addTab != null) {
						this.mapTabToLink.remove(tabs.indexOf(addTab));
						this.tabs.remove(addTab);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} else {
			List<String> createParam = event.getLocation().getQueryParameters().getParameters().get(AppConst.CREATE);
			if (createParam != null && createParam.size() > 0 && Boolean.parseBoolean(createParam.get(0))) {
				if (Boolean.parseBoolean(createParam.get(0)) == true) {
					addTab = openTab(newNode, newContainer, true, elementObjectId);

					if (this.editTab != null) {
						this.mapTabToLink.remove(tabs.indexOf(editTab));
						this.tabs.remove(editTab);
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
			}
		}

	}

	protected abstract String getSubParamName();

}
