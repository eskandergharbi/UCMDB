package com.nettom.ace.ucmdb.ui.views.container.router;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.service.VpnService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.L2VpnView;
import com.nettom.ace.ucmdb.ui.explorer.views.L3VpnView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;

public class VpnDataTabView extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private static final String L2_VPN = getTranslation("ucmdb.view.router.edit.routing-protocol.vpn.l2vpn");
	private static final String L3_VPN = getTranslation("ucmdb.view.router.edit.routing-protocol.vpn.l3vpn");

	private VerticalLayout contentLayout;
	private L3VpnView l3VpnView;
	private L2VpnView l2VpnView;

	private Tabs tabs;

	public VpnDataTabView(String objectId, PossibleNodeType possibleNodeType, VpnService vpnSerice) {
		NepObject object = UcmdbServices.getInstance().getVersionService().loadNepObject(possibleNodeType, objectId,
				UcmdbConstantUtils.getSelectedVersionId());
		String telecomNodeId = "";
		if (object != null)
			telecomNodeId = object.getId();
		this.tabs = new Tabs();
		this.tabs.setOrientation(Orientation.HORIZONTAL);
		this.tabs.setMaxWidth("150px");
		this.tabs.setWidthFull();
		Tab l2VpnTab = new Tab(L2_VPN);
		Tab l3VpnTab = new Tab(L3_VPN);
		tabs.add(l2VpnTab, l3VpnTab);
		contentLayout = new VerticalLayout();
		this.l2VpnView = new L2VpnView(UcmdbServiceProvider.getInstance().getInvVpnService(), telecomNodeId,
				CloudTechnology.L2VPLS, CloudTechnology.L2VPWS);

//		this.ipDataView.setFilter(QInvIPData.invIPData.nodeId.eq(telecomNodeId));

		this.l3VpnView = new L3VpnView(UcmdbServiceProvider.getInstance().getInvVpnService(), telecomNodeId,
				CloudTechnology.L3VPN);

//		this.l3VpnView.setFilter(QInvIPDataV6.invIPDataV6.nodeId.eq(telecomNodeId));

		add(tabs);
		add(contentLayout);

		tabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(l2VpnTab)) {
				this.contentLayout.removeAll();
				this.contentLayout.add(l2VpnView);

			} else if (event.getSelectedTab().equals(l3VpnTab)) {
				this.contentLayout.removeAll();
				this.contentLayout.add(l3VpnView);
			}
		});
		l2VpnTab.setSelected(true);
		this.contentLayout.add(l2VpnView);
		setFlexGrow(1, this);
		setSizeFull();
		setWidthFull();
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

//	private Component buildL2VpnComponent(InvRouter invRouter) {
////		UcmdbUIUtils.navigateToEditForm(invRouter.getObjectId(), "l2-vpn/");
////		queryParameters.put("l2-vpn", Arrays.asList("true"));
////		QueryParameters param = new QueryParameters(queryParameters);
//		L2VpnView l2Vpn = new L2VpnView(UcmdbServiceProvider.getInstance().getInvVpnService(), invRouter.getId(), param,
//				CloudTechnology.L2VPLS, CloudTechnology.L2VPWS);
//		return l2Vpn;
//	}
//
//	private Component buildL3VpnComponent(InvRouter invRouter) {
////		UcmdbUIUtils.navigateToEditForm(invRouter.getObjectId(), "vpn/l3-vpn/");
////		QueryParameters param = new QueryParameters(queryParameters);
//		L3VpnView l3Vpn = new L3VpnView(UcmdbServiceProvider.getInstance().getInvVpnService(), invRouter.getId(), param,
//				CloudTechnology.L3VPN);
//		return l3Vpn;
//	}
}