package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.history.HistoryContainer;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NETWORK_ELEMENTS_HISTORY,layout = InventoryLayout.class)
public class NetworkElementsHistoryView extends HistoryContainer{
	/**
	 * 
	 */
	private static final long serialVersionUID = -6449212277324837733L;
	

	@Override
	protected List<String> getElemenType() {
	    List<PossibleNodeType> types = Arrays.asList(
	        PossibleNodeType.BTS,
	        PossibleNodeType.PGW,
	        PossibleNodeType.SGW,
	        PossibleNodeType.eNodeB,
	        PossibleNodeType.DXX,
	        PossibleNodeType.RNC,
	        PossibleNodeType.SGSN,
	        PossibleNodeType.ADM,
	        PossibleNodeType.RanBs,
	        PossibleNodeType.HLR,
	        PossibleNodeType.Optical_Splitter,
	        PossibleNodeType.BSC,
	        PossibleNodeType.ONT,
	        PossibleNodeType.GGSN,
	        PossibleNodeType.IDU,
	        PossibleNodeType.NodeB,
	        PossibleNodeType.MDU,
	        PossibleNodeType.FIBER_DISTRIBUTION_FRAME,
	        PossibleNodeType.WDM,
	        PossibleNodeType.COREELEMENT,
	        PossibleNodeType.MME,
	        PossibleNodeType.MultiTechnologyAccess,
	        PossibleNodeType.HSS,
	        PossibleNodeType.Router,
	        PossibleNodeType.MSS,
	        PossibleNodeType.EthernetSwitch,
	        PossibleNodeType.COPPER_DISTRIBUTION_FRAME,
	        PossibleNodeType.MGW
	    );
	    return types.stream()
	                .map(Enum::name)
	                .collect(Collectors.toList());
	}
	@Override
	protected Boolean isGlobalReport() {
		return true;
	}

	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.NETWORK_ELEMENTS_SHOW_HISTORY);
	}

}
