package com.nettom.ace.ucmdb.ui.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterface;
import com.nettom.ace.ucmdb.domain.model.view.logical.QInvRanInterface;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBsc;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvBts;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvENodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNodeB;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvRnc;
import com.nettom.ace.ucmdb.domain.service.view.InvRanInterfaceService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;

public class RanLogicalInterfaceView extends GenericEntityCrudView<InvRanInterface, String> {

	private static final long serialVersionUID = 1L;

	private static final String EDIT_ITEM = "Edit Ran Interface";
	private static final String NEW_RAN_INTERFACE = "New Ran Interface";
	private String telecomNodeObjectId;
	private String exportPermission;
	private String url;

	public RanLogicalInterfaceView(String elementObjectId, PossibleNodeType possibleNodeType,
			InvRanInterfaceService service) {
		super(QInvRanInterface.invRanInterface, service);
		this.telecomNodeObjectId = elementObjectId;

		url = UcmdbServices.getInstance().getVersionService().getElementPrefixUrl(possibleNodeType);
		NepObject element = UcmdbServices.getInstance().getVersionService().loadNepObject(possibleNodeType,
				elementObjectId, UcmdbConstantUtils.getSelectedVersionId());
		setSizeFull();
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		BooleanExpression p = QInvRanInterface.invRanInterface.node1Id.eq(element.getId())
				.or(QInvRanInterface.invRanInterface.node2Id.eq(element.getId()))
				.and(QInvRanInterface.invRanInterface.versionId.eq(selectedVersion.getIdVersion()));

		if (PossibleNodeType.SRanController.equals(possibleNodeType)) {
			InvBsc role2G = UcmdbServices.getInstance().getInvBscService().findByRoleContainer(element.getId(),
					getSelectedVersionId());
			
			if (role2G != null) {
				p = p.or(QInvRanInterface.invRanInterface.node1Id.eq(role2G.getId())
						.or(QInvRanInterface.invRanInterface.node2Id.eq(role2G.getId()))
						.and(QInvRanInterface.invRanInterface.versionId.eq(selectedVersion.getIdVersion())));
			}
			
			InvRnc role3G = UcmdbServices.getInstance().getInvRncService().findByRoleContainer(element.getId(),
					getSelectedVersionId());
			if (role3G != null) {
				p = p.or(QInvRanInterface.invRanInterface.node1Id.eq(role3G.getId())
						.or(QInvRanInterface.invRanInterface.node2Id.eq(role3G.getId()))
						.and(QInvRanInterface.invRanInterface.versionId.eq(selectedVersion.getIdVersion())));
			}

		}
		
		if (PossibleNodeType.RanBs.equals(possibleNodeType)) {
			InvBts role2G = UcmdbServices.getInstance().getInvBtsService().findByRoleContainer(element.getId(),
					getSelectedVersionId());
			
			if (role2G != null) {
				p = p.or(QInvRanInterface.invRanInterface.node1Id.eq(role2G.getId())
						.or(QInvRanInterface.invRanInterface.node2Id.eq(role2G.getId()))
						.and(QInvRanInterface.invRanInterface.versionId.eq(selectedVersion.getIdVersion())));
			}
			
			InvNodeB role3G = UcmdbServices.getInstance().getInvNodeBService().findByRoleContainer(element.getId(),
					getSelectedVersionId());
			
			if (role3G != null) {
				p = p.or(QInvRanInterface.invRanInterface.node1Id.eq(role3G.getId())
						.or(QInvRanInterface.invRanInterface.node2Id.eq(role3G.getId()))
						.and(QInvRanInterface.invRanInterface.versionId.eq(selectedVersion.getIdVersion())));
			}
			
			InvENodeB role4G = UcmdbServices.getInstance().getInvENodeBService().findByRoleContainer(element.getId(),
					getSelectedVersionId());
			
			if (role4G != null) {
				p = p.or(QInvRanInterface.invRanInterface.node1Id.eq(role4G.getId())
						.or(QInvRanInterface.invRanInterface.node2Id.eq(role4G.getId()))
						.and(QInvRanInterface.invRanInterface.versionId.eq(selectedVersion.getIdVersion())));
			}
		}

		dataProvider.setFilter(p);
		exportPermission = UcmdbActionConst.getInterfacesPermission(possibleNodeType).get("export");
		exportItem(exportPermission);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button("New Ran Interface");
		newBtn.setId("ADD_RAN_INTERFACE");

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put("create", Arrays.asList("true"));
			parameters.put(AppConst.ELEMENT_ID, Arrays.asList(telecomNodeObjectId));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(url +  AppRouteConstant.RAN_INTERFACE_GENERAL, param);
		});
		
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			BuilRanInterfacesDetailsPath(element.getName());
		}, (element) -> {
			delete(element);
		});
		
		super.setupGrid();
	}

	private void BuilRanInterfacesDetailsPath(String interfaceName) {
		Map<String, List<String>> parameters = new HashMap<String, List<String>>();
		parameters.put(AppConst.ELEMENT_ID, Arrays.asList(telecomNodeObjectId));
		parameters.put(AppConst.INTERFACE_NAME, Arrays.asList(interfaceName));
		QueryParameters param = new QueryParameters(parameters);
		url=url +  AppRouteConstant.RAN_INTERFACE_GENERAL;
		UcmdbUIUtils.navigate( url, param);
	}

	 
	public void delete(InvRanInterface ran) {
		try {
			UcmdbServices.getInstance().getRanLogicalInterfaceService().deleteRanLogicalInterface(ran.getId(),
					getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting ", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	public void addNew(Consumer<InvRanInterface> addAction) {
		Button newBtn = new Button(NEW_RAN_INTERFACE);
		newBtn.setId(NEW_RAN_INTERFACE);
		newBtn.addClickListener(element -> {
			addAction.accept(new InvRanInterface());
		});
		
		addToolbarButton(newBtn);
	}

}
