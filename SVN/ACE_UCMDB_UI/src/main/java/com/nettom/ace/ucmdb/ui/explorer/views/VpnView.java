package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.mpls.MplsTypes.CloudTechnology;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvVpn;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvVpn;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.view.InvVpnService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class VpnView extends GenericEntityCrudView<InvVpn, String> {

	private static final long serialVersionUID = -8020044362167647880L;

	private static final String NEW_VPN = getTranslation("ucmdb.view.vpn.add-buttom");

	private InvVpnService service;
	private QueryParameters queryParameters;
	private String elementId;

	public VpnView(InvVpnService service) {
		super(QInvVpn.invVpn, service, PossibleNodeType.VPN);
		this.service = service;
		StringPath versionId = QInvVpn.invVpn.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_VPN);
	}

	public VpnView(InvVpnService service, String elementId, CloudTechnology... cloudTechnology) {
		super(QInvVpn.invVpn, service, PossibleNodeType.VPN);

		this.service = service;
		this.elementId = elementId;

		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);

		Predicate predicate = QInvVpn.invVpn.versionId.eq(selectedVersion.getIdVersion())
				.and(QInvVpn.invVpn.technology.in(cloudTechnology));

		dataProvider.setFilter(predicate);
		exportItem(UcmdbActionConst.EXPORT_VPN);
	}

	public VpnView(InvVpnService service, String elementId, QueryParameters queryParameters,
			CloudTechnology... cloudTechnology) {
		super(QInvVpn.invVpn, service, PossibleNodeType.VPN);

		this.queryParameters = queryParameters;
		this.service = service;
		this.elementId = elementId;
		
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);

		Predicate predicate = QInvVpn.invVpn.versionId.eq(selectedVersion.getIdVersion())
				.and(QInvVpn.invVpn.technology.in(cloudTechnology));

		dataProvider.setFilter(predicate);
		exportItem(UcmdbActionConst.EXPORT_VPN);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_VPN);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_VPN))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {
			if(elementId != null) {
				InvRouter invRouter = UcmdbServiceProvider.getInstance().getInvRouterService().loadById(elementId);
			
				if(invRouter != null) {
					Map<String, List<String>> parameters = new HashMap<>();
//					parameters.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(element.getName(), AppConst.ELEMENT_ID)));
					parameters.put(AppConst.CREATE, Arrays.asList("true"));
					parameters.put(UcmdbConstant.ROUTER_NAME,
							Arrays.asList(UcmdbUIUtils.urlEncode(invRouter.getName(), UcmdbConstant.ROUTER_NAME)));
//					parameters.put(UcmdbConstant.VPN_TECHNOLOGY,
//							Arrays.asList(UcmdbUIUtils.urlEncode(element.getTechnology().toString(), UcmdbConstant.VPN_TECHNOLOGY)));
					QueryParameters param = new QueryParameters(parameters);
					
					UcmdbUIUtils.navigate(AppRouteConstant.INV + AppRouteConstant.ROUTER_VPN + "/general"
							/*+ AppRouteConstant.CELLS_GENERAL*/, param);
				}
			}else {
				Map<String, List<String>> parameters = new HashMap();
				parameters.put(AppConst.CREATE, Arrays.asList("true"));
				QueryParameters param = new QueryParameters(parameters);
				UcmdbUIUtils.navigate(AppRouteConstant.INV_VPN_GENERAL, param);
			}
		});

		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			
			if(elementId != null) {
				InvRouter invRouter = UcmdbServiceProvider.getInstance().getInvRouterService().loadById(elementId);
			
				if(invRouter != null) {
					Map<String, List<String>> parameters = new HashMap<>();
					parameters.put(AppConst.ELEMENT_ID, Arrays.asList(UcmdbUIUtils.urlEncode(element.getName(), AppConst.ELEMENT_ID)));
					parameters.put(UcmdbConstant.ROUTER_NAME,
							Arrays.asList(UcmdbUIUtils.urlEncode(invRouter.getName(), UcmdbConstant.ROUTER_NAME)));
					parameters.put(UcmdbConstant.VPN_TECHNOLOGY,
							Arrays.asList(UcmdbUIUtils.urlEncode(element.getTechnology().toString(), UcmdbConstant.VPN_TECHNOLOGY)));
					QueryParameters param = new QueryParameters(parameters);
					
					UcmdbUIUtils.navigate(AppRouteConstant.INV + AppRouteConstant.ROUTER_VPN + "/general"
							/*+ AppRouteConstant.CELLS_GENERAL*/, param);
				}
			} else
				UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_VPN);
		}, (element) -> {
			deleteVPN(element);
		});

		super.setupGrid();

		addLocaleDateColumn(InvVpn::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvVpn.invVpn.insertdate);
		addLocaleDateColumn(InvVpn::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvVpn.invVpn.changedate);
	}

	private void deleteVPN(InvVpn node) {
		try {
			service.deleteVPN(node);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.VPN_SHOW_REPORT);
	}
}