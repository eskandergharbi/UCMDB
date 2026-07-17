package com.nettom.ace.ucmdb.ui.views;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPData;
import com.nettom.ace.ucmdb.domain.model.view.ipmpls.QInvIPDataV6;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataService;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataV6Service;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.explorer.views.IPDataV6View;
import com.nettom.ace.ucmdb.ui.explorer.views.IPDataView;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.component.tabs.Tabs.Orientation;
//TO BE REVIEW TABS
public class IpDataTabView extends HorizontalLayout {

	private static final String IP_DATA_V4 = getTranslation("ucmdb.view.tab.ip.data.v4");

	private static final String IP_DATA_V6 =getTranslation("ucmdb.view.tab.ip.data.v6");

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	private VerticalLayout contentLayout;
	private IPDataV6View ipDataV6View;
	private IPDataView ipDataView;

	private Tabs tabs;
	public IpDataTabView(String objectId,PossibleNodeType possibleNodeType,InvIPDataService invIPDataService, InvIPDataV6Service invIPDataV6Service) {
		NepObject object=UcmdbServices.
				getInstance().
				getVersionService().
				loadNepObject(possibleNodeType,
						objectId, UcmdbConstantUtils.getSelectedVersionId());
		String telecomNodeId="" ;
		if(object!=null)
			telecomNodeId=object.getId() ;
		this.tabs = new Tabs();
		this.tabs.setOrientation(Orientation.VERTICAL);
		this.tabs.setMaxWidth("100px");
		this.tabs.setWidthFull();
		Tab ipDataV4Tab = new Tab(IP_DATA_V4);
		Tab ipDataV6Tab = new Tab(IP_DATA_V6);
		tabs.add(ipDataV4Tab, ipDataV6Tab);
		contentLayout = new VerticalLayout();
		this.ipDataView = new IPDataView(invIPDataService);
		this.ipDataView.setFilter(QInvIPData.invIPData.nodeId.eq(telecomNodeId));
		this.ipDataV6View = new IPDataV6View(invIPDataV6Service);
		this.ipDataV6View.setFilter(QInvIPDataV6.invIPDataV6.nodeId.eq(telecomNodeId));

		add(tabs);
		add(contentLayout);

		tabs.addSelectedChangeListener(event -> {
			if (event.getSelectedTab().equals(ipDataV4Tab)) {
				this.contentLayout.removeAll();
				this.contentLayout.add(ipDataView);

			} else if (event.getSelectedTab().equals(ipDataV6Tab)) {
				this.contentLayout.removeAll();
				this.contentLayout.add(ipDataV6View);
			}
		});
		ipDataV4Tab.setSelected(true);
		this.contentLayout.add(ipDataView);
		setFlexGrow(1, this);
		setSizeFull();
		setWidthFull();

	}

}
