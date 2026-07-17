package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.common.AbstractDetailsComponent;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.L2VpnView;
import com.nettom.ace.ucmdb.ui.explorer.views.L3VpnView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.QueryParameters;

public class VpnRouterForm extends AbstractDetailsComponent {

	private static final long serialVersionUID = 5551102186012496441L;

	private static final String L2_VPN = getTranslation("ucmdb.view.router.edit.routing-protocol.vpn.l2vpn");
	private static final String L3_VPN = getTranslation("ucmdb.view.router.edit.routing-protocol.vpn.l3vpn");

	private InvRouter editedElement;
	private Binder<InvRouter> invElementBinder;
	private Map<String, List<String>> queryParameters;

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public VpnRouterForm(String elementObjectId, PossibleNodeType possibleNodeType, Map<String, List<String>> queryParameters) {
		super();
		this.queryParameters = queryParameters;
		
		loadElement(elementObjectId);
		setWidthFull();
		
		VerticalLayout routingTable = buildRoutingTbale();
		add(routingTable);
	}

	protected VerticalLayout buildRoutingTbale() {
		VerticalLayout routing = new VerticalLayout();
		VerticalLayout routingContent = new VerticalLayout();

		routing.setSpacing(false);
		routing.setWidthFull();
		routingContent.setWidthFull();
		routingContent.setMargin(false);
		routing.setPadding(isTemplateMapped());

		Tabs routingTabs = new Tabs();
		Tab l2VpnTab = new Tab(L2_VPN);
		Tab l3VpnTab = new Tab(L3_VPN);

		routingTabs.setOrientation(Orientation.HORIZONTAL);
		routingContent.add(buildL2VpnComponent(editedElement));
		l2VpnTab.setSelected(true);

		routingTabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(l2VpnTab)) {
				routingContent.removeAll();
				routingContent.add(buildL2VpnComponent(editedElement));
			} else if (event.getSelectedTab().equals(l3VpnTab)) {
				routingContent.removeAll();
				routingContent.add(buildL3VpnComponent(editedElement));
			}
		});

		routingTabs.add(l2VpnTab, l3VpnTab);
		routing.add(routingTabs, routingContent);

		return routing;
	}

	private Component buildL2VpnComponent(InvRouter invRouter) {
//		UcmdbUIUtils.navigateToEditForm(invRouter.getObjectId(), "l2-vpn/");
		queryParameters.put("l2-vpn", Arrays.asList("true"));
		QueryParameters param = new QueryParameters(queryParameters);
		L2VpnView l2Vpn = new L2VpnView(UcmdbServiceProvider.getInstance().getInvVpnService(), invRouter.getId(),
				param, CloudTechnology.L2VPLS, CloudTechnology.L2VPWS);
		return l2Vpn;
	}

	private Component buildL3VpnComponent(InvRouter invRouter) {
//		UcmdbUIUtils.navigateToEditForm(invRouter.getObjectId(), "vpn/l3-vpn/");
		QueryParameters param = new QueryParameters(queryParameters);
		L3VpnView l3Vpn = new L3VpnView(UcmdbServiceProvider.getInstance().getInvVpnService(), invRouter.getId(),
				param, CloudTechnology.L3VPN);
		return l3Vpn;
	}

	protected InvRouter loadElement(String elementObjectId) {
		if (elementObjectId != null)
			editedElement = UcmdbServices.getInstance().getInvRouterService()
					.findByObjectIdAndVersionId(elementObjectId, getSelectedVersionId());

		invElementBinder = new Binder<InvRouter>();
		invElementBinder.setBean(editedElement);
		return editedElement;
	}
}