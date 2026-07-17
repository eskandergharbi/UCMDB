package com.nettom.ace.ucmdb.ui.utils;

import com.nettom.ace.ucmdb.domain.dto.LightBoardDTO;
import com.nettom.ace.ucmdb.domain.dto.LightCustomer;
import com.nettom.ace.ucmdb.domain.dto.LightInterfaceDTO;
import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceInfo;
import com.nettom.ace.ucmdb.domain.dto.LightNetworkServiceTrafficPlan;
import com.nettom.ace.ucmdb.domain.dto.LightNode;
import com.nettom.ace.ucmdb.domain.dto.LightNodeInterface;
import com.nettom.ace.ucmdb.domain.dto.LightNodeSiteDto;
import com.nettom.ace.ucmdb.domain.dto.LightServiceAccount;
import com.nettom.ace.ucmdb.domain.dto.LightShelf;
import com.nettom.ace.ucmdb.domain.dto.LightSlot;
import com.nettom.ace.ucmdb.domain.dto.LightWdmDTO;
import com.nettom.ace.ucmdb.domain.model.NetStatus;
import com.nettom.ace.ucmdb.domain.model.catalog.CircuitType;
import com.nettom.ace.ucmdb.domain.model.catalog.preferences.ServiceBandwidth;
import com.nettom.ace.ucmdb.domain.model.network.Site;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.vaadin.flow.component.ItemLabelGenerator;

public final class LabelGenerators {

	private LabelGenerators() {
	}

	public static ItemLabelGenerator<LightCustomer> customerLabelGenerator() {
		return item -> (item != null && item.getCustomerName() != null) ? item.getCustomerName() : "";
	}

	public static ItemLabelGenerator<InvRouter> routerLabelGenerator() {
		return item -> (item != null && item.getName() != null) ? item.getName() : "";
	}

	public static ItemLabelGenerator<LightNodeInterface> interfaceLabelGenerator() {
		return item -> (item != null && item.getInterfaceName() != null) ? item.getInterfaceName() : "";
	}

	public static ItemLabelGenerator<LightNodeInterface> nodeInterfacePortCaptionLabelGenerator() {
		return item -> (item != null && item.getPortCaption() != null) ? item.getPortCaption() : "";
	}

	public static ItemLabelGenerator<NetStatus> netStatusLabelGenerator() {
		return item -> (item != null && item.getName() != null) ? item.getName() : "";
	}

	public static ItemLabelGenerator<LightNode> nodeLabelGenerator() {
		return item -> (item != null && item.getName() != null) ? item.getNodeType() + " : " + item.getName() : "";
	}

	public static ItemLabelGenerator<LightShelf> shelfLabelGenerator() {
		return item -> (item != null && item.getShelfIndex() != null) ? item.getShelfIndex() + "" : "";
	}

	public static ItemLabelGenerator<LightSlot> slotLabelGenerator() {
		return item -> (item != null && item.getSlotIndex() != null) ? item.getSlotIndex() + "" : "";
	}

	public static ItemLabelGenerator<Site> siteLabelGenerator() {
		return item -> (item != null && item.getName() != null) ? item.getName() : "";
	}

	public static ItemLabelGenerator<LightServiceAccount> serviceAccountLabelGenerator() {
		return item -> (item != null && item.getAccountNumber() != null) ? item.getAccountNumber() : "";
	}

	public static ItemLabelGenerator<LightNetworkServiceInfo> networkServiceInfoLabelGenerator() {
		return item -> (item != null && item.getServiceName() != null) ? item.getServiceName() : "";
	}

	public static ItemLabelGenerator<ServiceBandwidth> serviceBandwidthLabelGenerator() {
		return item -> (item != null && item.getBwName() != null) ? item.getBwName() : "";
	}

	public static ItemLabelGenerator<CircuitType> circuitTypeLabelGenerator() {
		return item -> (item != null && item.getName() != null) ? item.getName() : "";
	}

	public static ItemLabelGenerator<LightNetworkServiceTrafficPlan> trafficPlanAEndMdfPortLabelGenerator() {
		return item -> (item != null && item.getaEndMdfPort() != null) ? item.getaEndMdfPort() : "";
	}


	public static ItemLabelGenerator<LightNodeSiteDto> lightNodeSiteDtoLabelGenerator() {
		return item -> (item != null && item.getName() != null) ? item.getName() : "";
	}

	public static ItemLabelGenerator<LightWdmDTO> lightWdmDtoLabelGenerator() {
		return item -> (item != null && item.getName() != null) ? item.getName() : "";
	}

	public static ItemLabelGenerator<LightBoardDTO> lightBoardDtoLabelGenerator() {
		return item -> (item != null) ? item.getDisplayText() : "";
	}

	public static ItemLabelGenerator<LightInterfaceDTO> lightInterfaceDtoLabelGenerator() {
		return item -> (item != null && item.getInterfaceName() != null) ? item.getInterfaceName() : "";
	}
}
