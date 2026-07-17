package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.view.ipmpls.InvIPData;
import com.nettom.ace.ucmdb.domain.service.view.InvIPDataService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.UcmdbAbstractPage;
import com.nettom.ace.ucmdb.ui.csvimport.containers.IPDataCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.staticelement.StaticElementLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.InvIPDataAddressView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.AdslViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.DhcpIpViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.IPDataSearchViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.IPDataV6SearchViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.IPDataV6ViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.IPDataViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.IPPoolViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.IPRangeViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.IllViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.NgoossViewContainer;
import com.nettom.ace.ucmdb.ui.views.container.staticelement.PublicIPPrefixViewContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.IPPoolView;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(StaticElementLayout.class)
public class InvIPDataPage extends UcmdbAbstractPage<InvIPData, String> {

	private Tab ipv4SearchTab, ipv6SearchTab, ipDataTab, ipDatav6Tab, ipRangeTab, ngoossTab, illTab, adslTab,
			publicIPPrefixTab, dhcpIpTab, ipPoolTab;

	private static final long serialVersionUID = 1L;

	public InvIPDataPage(InvIPDataService invIPDataService) {
		super(invIPDataService, null);
		ipv4SearchTab = openTab("IP V4 Search", IPDataSearchViewContainer.class, false, null,
				UcmdbActionConst.IP_SEARCH_V4_ON_IP_ADDRESS_MANAGEMENT);
		ipv6SearchTab = openTab("IP V6 Search", IPDataV6SearchViewContainer.class, false, null,
				UcmdbActionConst.IP_SEARCH_V6_ON_IP_ADDRESS_MANAGEMENT);
		ipDataTab = openTab("IP Data", IPDataViewContainer.class, false, null,
				UcmdbActionConst.IP_DATA_ON_IP_ADDRESS_MANAGEMENT);
		ipDatav6Tab = openTab("IP Data v6", IPDataV6ViewContainer.class, false, null,
				UcmdbActionConst.IP_DATA_V6_ON_IP_ADDRESS_MANAGEMENT);
		ipRangeTab = openTab("IP Range", IPRangeViewContainer.class, false, null,
				UcmdbActionConst.IP_RANGE_ON_IP_ADDRESS_MANAGEMENT);
		ngoossTab = openTab("NGOOSS IP Management", NgoossViewContainer.class, false, null,
				UcmdbActionConst.NGOOSS_IP_MANAGEMENT_ON_IP_ADDRESS_MANAGEMENT);
		adslTab = openTab("ADSL", AdslViewContainer.class, false, null, UcmdbActionConst.ADSL_ON_IP_ADDRESS_MANAGEMENT);
		illTab = openTab("ILL", IllViewContainer.class, false, null, UcmdbActionConst.ILL_ON_IP_ADDRESS_MANAGEMENT);
		publicIPPrefixTab = openTab("Public IP Prefix", PublicIPPrefixViewContainer.class, false, null,
				UcmdbActionConst.PUBLIC_IP_PREFIX_ON_IP_ADDRESS_MANAGEMENT);
		dhcpIpTab = openTab("DHCP IP", DhcpIpViewContainer.class, false, null,
				UcmdbActionConst.DHCP_IP_ON_IP_ADDRESS_MANAGEMENT);
		ipPoolTab =  openTab("IP Pool", IPPoolViewContainer.class, false, null,
				UcmdbActionConst.IP_POOL);
		tabs.setSelectedTab(ipDataTab);
	}

	@Override
	protected String getReportTabTitle() {
		return UcmdbConstant.IPDATA;
	}

	@Override
	protected String getObjectId(InvIPData selectedElement) {
		return selectedElement.getObjectId();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IP_DATA_SHOW_REPORT);
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		buidTabBeforeEnter(null, null, InvIPDataAddressView.class, InvIPDataAddressView.class, IPDataCsvImportContainer.class, event);
	}
}
