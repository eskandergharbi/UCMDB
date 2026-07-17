package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.ipaddress.IPData;
import com.nettom.ace.ucmdb.domain.model.network.threeg.Router;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNeighbordRecord;
import com.nettom.ace.ucmdb.domain.service.IPDataService;
import com.nettom.ace.ucmdb.domain.service.RouterService;
import com.nettom.ace.ucmdb.domain.service.view.InvNeighbordRecordService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.textfield.TextField;

public class InvNeighborRecordEditForm extends CommonEditForm<InvNeighbordRecord> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2162745902281640324L;
	public static final String LOCAL_PORT = getTranslation("ucmdb.view.neighbor.record.form.localPort");
    public static final String FAR_NODE = getTranslation("ucmdb.view.neighbor.record.form.farNode");
    public static final String FAR_PORT = getTranslation("ucmdb.view.neighbor.record.form.farPort");
    public static final String DESCRIPTION = getTranslation("ucmdb.view.neighbor.record.form.description");
    public static final String HOLD_TIME = getTranslation("ucmdb.view.neighbor.record.form.holdTime");
    public static final String LINK_COST = getTranslation("ucmdb.view.neighbor.record.form.linkCost");
	public static final String NONE = getTranslation("ucmdb.view.neighbor.record.none.router");
	public static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	public static final String REQUIRED = getTranslation("ucmdb.view.neighbor.record.required");
	private Router noneRouter, localRouter;
	private ComboBox<IPData> localPortComboBox;
	private ComboBox<Router> farNodeComboBox;
	private ComboBox<IPData> farPortComboBox;
	private TextField descriptionField;
	private TextField holdTimeField;
	private TextField LinkCostField;
	
	private RouterService routerService;
	private IPDataService ipDataService;
	private InvNeighbordRecordService neighborService;

	public InvNeighborRecordEditForm(InvNeighbordRecordService service) {
		super();
		neighborService = service;
		routerService = UcmdbServiceProvider.getInstance().getRouterService();
		ipDataService = UcmdbServiceProvider.getInstance().getIpDataService();
		noneRouter = new Router();
		noneRouter.setName(NONE);
		
		localPortComboBox = new ComboBox<IPData>(LOCAL_PORT);
		localPortComboBox.setRequired(true);
		localPortComboBox.setRequiredIndicatorVisible(true);
		localPortComboBox.setItemLabelGenerator(IPData::getIpAddress);
//		localPortComboBox.setItems(getNodePortsOfRouter(localRouter));
		
		farNodeComboBox = new ComboBox<Router>(FAR_NODE);
		farNodeComboBox.setRequired(true);
		farNodeComboBox.setRequiredIndicatorVisible(true);
		farNodeComboBox.setItemLabelGenerator(Router::getName);
//		fillFarNodesComboBox();
		
		farPortComboBox = new ComboBox<IPData>(FAR_PORT);
		farPortComboBox.setRequired(true);
		farPortComboBox.setRequiredIndicatorVisible(true);
		farPortComboBox.setItemLabelGenerator(IPData::getIpAddress);
		farPortComboBox.setEnabled(false);
		
		farNodeComboBox.addValueChangeListener(event -> {
		    Router selected = event.getValue();
		    if (selected != null && !selected.getName().equals(NONE)) {
		        farPortComboBox.setItems(getNodePortsOfRouter(selected));
		        farPortComboBox.setEnabled(true);
		    } else {
		        farPortComboBox.clear();
		        farPortComboBox.setItems(new ArrayList<>());
		        farPortComboBox.setEnabled(false);
		    }
		});
		
		descriptionField = new TextField(DESCRIPTION);
		holdTimeField = new TextField(HOLD_TIME);
		LinkCostField = new TextField(LINK_COST);
		setResponsiveSteps(new FormLayout.ResponsiveStep("0", 2));
		
		// local port combox binder
		getBinder().forField(localPortComboBox)
		.asRequired(REQUIRED)
	    .withConverter(
	        ipData -> ipData != null ? ipData.getIpAddress() : null,
	        ip -> {
	            if (ip == null) return null;
	            return getNodePortsOfRouter(localRouter).stream()
	                    .filter(p -> p.getIpAddress().equals(ip))
	                    .findFirst()
	                    .orElse(null);
	        })
	    .bind(InvNeighbordRecord::getLocalPortIP, InvNeighbordRecord::setLocalPortIP);
		
		// far node combox binder
		getBinder().forField(farNodeComboBox)
	    .asRequired(REQUIRED)
	    .withConverter(
	        router -> {
	            if (router == null || NONE.equals(router.getName())) return null;
	            return router.getId();
	        },
	        id -> {
	            if (id == null) return noneRouter; // default to NONE
	            return routerService.loadById(id);
	        }
	    )
	    .bind(InvNeighbordRecord::getFarNodeId, InvNeighbordRecord::setFarNodeId);

		// far port combox binder
		getBinder().forField(farPortComboBox)
	    .asRequired(REQUIRED)
	    .withConverter(
	        ipData -> ipData != null ? ipData.getIpAddress() : null,
	        ip -> {
	            if (ip == null) return null;
	            Router farNode = farNodeComboBox.getValue();
	            if (farNode == null) return null;
	            return getNodePortsOfRouter(farNode).stream()
	                    .filter(p -> p.getIpAddress().equals(ip))
	                    .findFirst()
	                    .orElse(null);
	        }
	    )
	    .bind(InvNeighbordRecord::getFarPortIP, InvNeighbordRecord::setFarPortIP);
		
		// rest of the binders
		getBinder().forField(descriptionField).bind(InvNeighbordRecord::getDescription, InvNeighbordRecord::setDescription);
		getBinder().forField(holdTimeField).bind(InvNeighbordRecord::getHoldTime, InvNeighbordRecord::setHoldTime);
		getBinder().forField(LinkCostField).bind(InvNeighbordRecord::getLinkCost, InvNeighbordRecord::setLinkCost);
		localPortComboBox.setWidthFull();
		farNodeComboBox.setWidthFull();
		farPortComboBox.setWidthFull();
		descriptionField.setWidthFull();
		holdTimeField.setWidthFull();
		LinkCostField.setWidthFull();
		add(localPortComboBox, farNodeComboBox, farPortComboBox, descriptionField, holdTimeField, LinkCostField);
	}
	
	private void fillFarNodesComboBox() {
		if (localRouter == null) {
	        farNodeComboBox.setItems(new ArrayList<>());
	        return;
	    }
		// without the current local one
		List<Router> farNodes = routerService.findByVersionId(getSelectedVersionId(), localRouter.getId());
		farNodes.add(noneRouter);
		farNodeComboBox.setItems(farNodes);
	}
	
	private List<IPData> getNodePortsOfRouter(Router router) {	
		List<IPData> result  = new ArrayList<IPData>();
		try {
			if(router != null)
				result = ipDataService.findByNodeIdAndVersionId(router.getId(), getSelectedVersionId());
		}
		catch(Exception ex) {
			NotificationManager.showErrorNotification(ex.getMessage(), ex);
		}
		return result;	
	}
	
	public void clearForm() {
	    localPortComboBox.clear();
	    farNodeComboBox.clear();
	    farPortComboBox.clear();
	    descriptionField.clear();
	    holdTimeField.clear();
	    LinkCostField.clear();
	}
	
	public void setFieldsValues(InvNeighbordRecord invNeighborRecord) {
		localPortComboBox.setValue(ipDataService.findByVersionIdAndIpAddress(getSelectedVersionId(), invNeighborRecord.getLocalPortIP()));
        farNodeComboBox.setValue(routerService.loadById(invNeighborRecord.getFarNodeId()));
        farPortComboBox.setItems(getNodePortsOfRouter(farNodeComboBox.getValue()));
        farPortComboBox.setValue(ipDataService.findByVersionIdAndIpAddress(getSelectedVersionId(), invNeighborRecord.getFarPortIP()));
        if(invNeighborRecord.getDescription() != null)
        	descriptionField.setValue(invNeighborRecord.getDescription());
        if(invNeighborRecord.getHoldTime() != null)
        	holdTimeField.setValue(invNeighborRecord.getHoldTime());
        if(invNeighborRecord.getLinkCost() != null)
        LinkCostField.setValue(invNeighborRecord.getLinkCost());
	}
	
	public void fillRemainingProperties(InvNeighbordRecord invNeighborRecord) {
		if(localPortComboBox.getValue() != null) {
			invNeighborRecord.setLocalPortCaption(localPortComboBox.getValue().getNetworkInterfaceName());
			invNeighborRecord.setLocalPortIP(localPortComboBox.getValue().getIpAddress());
		}
		
		if(farPortComboBox.getValue() != null) {
			invNeighborRecord.setFarPortCaption(farPortComboBox.getValue().getNetworkInterfaceName());
		}
	}

	public void setItem(InvNeighbordRecord item, String routerId) {
		this.removeAll();
		localRouter = routerService.loadById(routerId);	
		item.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
		item.setNodeId(routerId);	
		localPortComboBox.setItems(getNodePortsOfRouter(localRouter));
	    fillFarNodesComboBox();
	    add(localPortComboBox, farNodeComboBox, farPortComboBox, 
	            descriptionField, holdTimeField, LinkCostField);
	}

	public InvNeighbordRecord getItem(InvNeighbordRecord record, String routerId) {
		if (record != null) {
			record.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
			record.setNodeId(routerId);
		}		
		return record;
	}
	
	// handling save
	public void saveNeighborRecord(InvNeighbordRecord item) {
		try {
			InvNeighbordRecord recordToSave = null;
			if (item != null) {
				recordToSave = item;
			} else {
				recordToSave = new InvNeighbordRecord();
				recordToSave.setNodeId(localRouter.getId());
				recordToSave.setVersionId(getSelectedVersionId());
				recordToSave.setId(InvNeighbordRecordService.getIdStatic());
			}
			getBinder().writeBean(recordToSave);	
			fillRemainingProperties(recordToSave);
			neighborService.saveInvNeighborRecord(recordToSave);
			NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
			getBinder().readBean(null);
		} catch (Exception e) {
			e.printStackTrace();
			NotificationManager.autoCloseableErrorNotification("Error:" + e.getMessage(), 3000, e);
		}
	}
}
