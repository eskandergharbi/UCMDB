package com.nettom.ace.ucmdb.ui.common;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.AttachEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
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

public class UcmdbTabbedPage extends VerticalLayout implements BeforeEnterObserver, RouterLayout {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	protected static final String CONFIRM = getTranslation("ucmdb.ui.page.button.confirm");
	protected static final String CANCEL = getTranslation("ucmdb.ui.page.button.cancel");
	protected GMapOverlay googleMapOverlay;
	protected VerticalLayout contentLayout;
	protected VerticalLayout mainLayout;
	protected Tabs tabs;
	protected Tab viewTab;
	protected Tab editTab;
	protected Tab newTab1;
	protected PossibleNodeType nodeType;
	protected Tab reportTab;
	protected Tab EditTab;
	protected Tab addTab;
	protected HashMap<Integer, RouterLink> mapTabToLink;
	protected Integer reportTabId = null;

	public UcmdbTabbedPage() {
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
		tabs.addClassName("details-sticky-tabs");
		tabs.setWidthFull();
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}

	@Override
	protected void onAttach(AttachEvent attachEvent) {
		super.onAttach(attachEvent);
	}

	protected Tab openTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId) {
		for (Tab tab : tabs.getChildren().map(Tab.class::cast).collect(Collectors.toList()))
			if (tab.getLabel().equals(title)) {
				tabs.setSelectedTab(tab);
				return tab;
			}
		
		return createTab(title, viewClass, closableTab, elementId);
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

		return createTab(title, viewClass, closableTab, elementId);
	}

	private Tab createTab(String title, Class<? extends Component> viewClass, boolean closableTab, String elementId) {
		Icon closeButton = new Icon(VaadinIcon.CLOSE_SMALL);

		closeButton.setColor("#FF0000");
		closeButton.getStyle().set("margin", "0px");
		closeButton.getStyle().set("padding", "1px");

		RouterLink link = new RouterLink(title, viewClass);
		if (elementId != null) {
			Map<String, List<String>> params = new HashMap<String, List<String>>();
			params.put(AppConst.ELEMENT_ID, Arrays.asList(elementId));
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
		Map<String, List<String>> queryParameters = event.getLocation().getQueryParameters().getParameters();
		Optional<String> elementIdOpt = queryParameters
	            .getOrDefault(AppConst.ELEMENT_ID, Collections.emptyList())
	            .stream()
	            .findFirst();
		
		if (elementIdOpt.isPresent()) {
			if (editTab == null || !mapTabToLink.containsKey(tabs.indexOf(editTab))) {
				try {
					String decodeElementId = UcmdbUIUtils.urlDecode(elementIdOpt.get());
					editTab = openTab(editNode + " : " + decodeElementId, editContainer, true, decodeElementId);
					if (this.addTab != null) {
						this.mapTabToLink.remove(tabs.indexOf(addTab));
						this.tabs.remove(addTab);
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		} else {
			List<String> createParam = queryParameters.get(AppConst.CREATE);
			if (createParam != null && createParam.size() > 0 && Boolean.parseBoolean(createParam.get(0))) {
				if (Boolean.parseBoolean(createParam.get(0)) == true) {
					addTab = openTab(newNode, newContainer, true, null);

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

}
