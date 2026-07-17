package com.nettom.ace.ucmdb.ui.views.dwdm;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.InvOspConnection;
import com.nettom.ace.ucmdb.domain.model.view.dwdm.QInvOspConnection;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.form.osp.PhysicalConnectivityViewer;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.GridUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

/**
 * 
 * @author Manita
 *
 */
@Route(value = AppRouteConstant.OSP_CONNECTIONS, layout = InventoryLayout.class)
public class OspConnectionView extends GenericEntityCrudView<InvOspConnection, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2635766284222182334L;
	private static final String NEW_OSP_CONNECTION = "New Osp Connection";
	private PossibleNodeType nodeType;
	private String neObjectId;

	public OspConnectionView(String objectId, PossibleNodeType nodeType) {
		super(QInvOspConnection.invOspConnection, UcmdbServiceProvider.getInstance().getInvOspConnectionService());
		this.nodeType = nodeType;
		this.neObjectId = objectId;
 		setFilter(QInvOspConnection.invOspConnection.nodeObjectId.eq(objectId)
				.and(QInvOspConnection.invOspConnection.nodeType.eq(nodeType).and(QInvOspConnection.invOspConnection.versionId.eq(getSelectedVersionId())))
				.or(QInvOspConnection.invOspConnection.node2ObjectId.eq(objectId)
						.and(QInvOspConnection.invOspConnection.nodeType2.eq(nodeType).and(QInvOspConnection.invOspConnection.versionId.eq(getSelectedVersionId())))));
	}

	public OspConnectionView() {
		super(QInvOspConnection.invOspConnection, UcmdbServiceProvider.getInstance().getInvOspConnectionService());
		addVersionFilter(QInvOspConnection.invOspConnection.versionId);
	}

	@Override
	protected void addButtons() {

		Button newBtn = new Button(NEW_OSP_CONNECTION);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_OSP_CONNECTION))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			DialogUtils.createOptionsDialog("Create new osp connection :",
					new HashSet<>(Arrays.asList("Internal Connection", "External Connection")), (selectedValue) -> {
						Map<String, List<String>> parameters = new HashMap();
						parameters.put(AppConst.CREATE, Arrays.asList("true"));
						parameters.put("outside", Arrays.asList(selectedValue.equals("External Connection") + ""));
						parameters.put(AppConst.ELEMENT_ID, Arrays.asList(neObjectId));
						QueryParameters param = new QueryParameters(parameters);
						UcmdbUIUtils.navigate(UcmdbUIUtils.getEditPath(null, nodeType, neObjectId), param);
						//UcmdbUIUtils.navigateToFormPath(null, nodeType, neObjectId);
					});

		});
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {

		addActionsColumn(element -> {
//			UcmdbUIUtils.navigate(UcmdbUIUtils.buildEditFormPath(element, nodeType, neObjectId));
			UcmdbUIUtils.navigateToFormPath(element, nodeType, neObjectId);

		}, element -> {
			delete(element);
		});

		addColumn(InvOspConnection::getNodeTypeCategory, "Element 1 Type", "Element 1 Type",
				QInvOspConnection.invOspConnection.nodeTypeCategory);
		addColumn(InvOspConnection::getNodeName, "Element 1 Name", "Element 1 Name",
				QInvOspConnection.invOspConnection.nodeName);
		
		addColumn(InvOspConnection::getNode2TypeCategory, "Element 2 Type", "Element 2 Type",
				QInvOspConnection.invOspConnection.node2TypeCategory);
		addColumn(InvOspConnection::getNode2Name, "Element 2 Name", "Element 2 Name",
				QInvOspConnection.invOspConnection.node2Name);
		 
		addColumn(InvOspConnection::getInfo, "Main Status", "Main Status",
				QInvOspConnection.invOspConnection.netStatusName);
		addColumn(InvOspConnection::getInfo, "Info", "Info", QInvOspConnection.invOspConnection.info);
		addColumn(InvOspConnection::getChangedby, "Changed By", "Changed By",
				QInvOspConnection.invOspConnection.changedby);
		addLocaleDateColumn(InvOspConnection::getInsertdate, "insertdate", "Insert Date",
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvOspConnection.invOspConnection.insertdate);

		super.setupGrid();
	}

	private void delete(InvOspConnection element) {
		try {

			UcmdbServiceProvider.getInstance().getOspConnectionService().deleteOspConnection(element.getId(), false,
					getSelectedVersionId());

			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting osp connection", e);
			NotificationManager.autoCloseableErrorNotification("Error while deleting Osp Connection", 5000);

		}
	}

	public static String buildEditFormPath(InvOspConnection element, PossibleNodeType nodeType, String neObjectId) {
		String path = "";
		if (PossibleNodeType.MDF.equals(nodeType)) {
			path = "inv/copper-distribution-page/";
		} else if (PossibleNodeType.ODF.equals(nodeType)) {
			path = "inv/fiber-distribution-page/";
		}
		if (element != null)
			path = path + neObjectId + "/ospconnection/" + element.getId() + "/general";
		else
			path = path + neObjectId + "/ospconnection/general";
		return path;
	}
	 
	@Override
	protected List<Button> getAdditionalActions(InvOspConnection element) {

		List<Button> buttons=new ArrayList<Button>();
		Button showButton = GridUtils.createShowButton("Physical Connectivity",entity -> {
			showPhysicalConnectivity(entity);
		}, element);

		 buttons.add(showButton);
		
		return buttons;

	}
	
	public void showPhysicalConnectivity(InvOspConnection ospConnection) {
		String sourceId=null ;
		if(PossibleNodeType.MDF.equals(ospConnection.getNodeType()) || PossibleNodeType.ODF.equals(ospConnection.getNodeType())) {
			sourceId=ospConnection.getElement1Id();
		}
		else
			sourceId=ospConnection.getElement2Id();
		
		getLogger().info(sourceId);
		DialogUtils.showView(new PhysicalConnectivityViewer(sourceId),"Physical Connectivity View");
	}

}
