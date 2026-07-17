package com.nettom.ace.ucmdb.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;

public class CustomNeMappingUtils {
	
	 
	 
	public static List<ElementType> getCustomNeTypeValues() {
		List<ElementType> customNeTypes=new ArrayList<ElementType>();
		customNeTypes.add(ElementType.Router);
		customNeTypes.add(ElementType.MDU);
		customNeTypes.add(ElementType.ADM);
		customNeTypes.add(ElementType.MultiTechnologyAccess);
		customNeTypes.add(ElementType.IDU);
		customNeTypes.add(ElementType.EthernetSwitch);
		customNeTypes.add(ElementType.WDM);
		return customNeTypes;
	}
	
	public static List<ElementType> getHistoryCustomNeTypeValues() {
		List<ElementType> customNeTypes=new ArrayList<ElementType>();
		customNeTypes.add(ElementType.BTS);
		customNeTypes.add(ElementType.NodeB);
		customNeTypes.add(ElementType.eNodeB);
		customNeTypes.add(ElementType.MSS);
		customNeTypes.add(ElementType.BSC);
		customNeTypes.add(ElementType.MGW);
		customNeTypes.add(ElementType.SRanBS);
		customNeTypes.add(ElementType.SGSN);
		customNeTypes.add(ElementType.GGSN);
		customNeTypes.add(ElementType.RNC);
		customNeTypes.add(ElementType.Dxx);
		customNeTypes.add(ElementType.MME);
		customNeTypes.add(ElementType.SGW);
		customNeTypes.add(ElementType.CoreElement);
		customNeTypes.add(ElementType.HSS);
		customNeTypes.add(ElementType.HLR);
		customNeTypes.add(ElementType.PGW);
		
		customNeTypes.add(ElementType.ADM);
		customNeTypes.add(ElementType.WDM);
		customNeTypes.add(ElementType.IDU);
		customNeTypes.add(ElementType.MDU);
		customNeTypes.add(ElementType.Router);
		customNeTypes.add(ElementType.EthernetSwitch);
		customNeTypes.add(ElementType.ONT);
		customNeTypes.add(ElementType.Optical_Splitter);
		customNeTypes.add(ElementType.MultiTechnologyAccess);
		customNeTypes.add(ElementType.Odf);
		customNeTypes.add(ElementType.MDF);
		customNeTypes.add(ElementType.Device);
		return customNeTypes;
	}
	
	public static void registerNeTypes(Set<PossibleNodeType> standardNodeTypes, Set<PossibleNodeType> customNodeTypes, Set<String> allNodeTypes) {
		standardNodeTypes.add(PossibleNodeType.Router);
		standardNodeTypes.add(PossibleNodeType.EthernetSwitch);
		standardNodeTypes.add(PossibleNodeType.ADM);
		standardNodeTypes.add(PossibleNodeType.WDM);
		standardNodeTypes.add(PossibleNodeType.MDU);
		standardNodeTypes.add(PossibleNodeType.MultiTechnologyAccess);
		customNodeTypes.add(PossibleNodeType.IDU);
		for (PossibleNodeType nodeType : standardNodeTypes) {
			allNodeTypes.add(nodeType.toString());
		}
		for (PossibleNodeType nodeType : customNodeTypes) {
			allNodeTypes.add(nodeType.toString());
		}
	}


}
