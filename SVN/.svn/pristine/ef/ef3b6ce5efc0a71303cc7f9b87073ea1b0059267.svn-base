package com.nettom.ace.ucmdb.domain.model.graphicalportmapping;

import java.io.Serializable;

import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.physicalconfiguration.BoardBean.PossibleBoardTypes;

public class InterfaceBoardMapping implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public static String getPortCaption(NodeType nodeType, String boardType, int slotIndex, int indexOnSlot, int indexOnBoard) {
		if(boardType == null || boardType.isEmpty() || nodeType == null || nodeType.getModel() == null || nodeType.getName() == null)
			return null;
		StringBuffer sb;
		if(boardType.equalsIgnoreCase(PossibleBoardTypes.PRP2.toString())
		        && (nodeType.getModel().equalsIgnoreCase(EquipmentTypes.Cisco_12410.toString()) || nodeType.getModel().equalsIgnoreCase(EquipmentTypes.Cisco_12416.toString()))
		        && indexOnBoard >= 2)
		{
			sb = new StringBuffer();
			sb.append("Ethernet");
			sb.append((indexOnBoard - 2));
			return sb.toString();
		}
		if(nodeType.getModel().equalsIgnoreCase(EquipmentTypes.ciscoCatalyst2950G.toString()) && indexOnBoard >= 25)
		{
			sb = new StringBuffer();
			sb.append("GigabitEthernet");
			sb.append(slotIndex);
			sb.append("/");
			sb.append((indexOnBoard - 24));
			return sb.toString();
		}
		if((nodeType.getName().equalsIgnoreCase("Cisco 1900 Wireless Router BlackBox") || nodeType.getName().equalsIgnoreCase("Cisco 2651 Router BlackBox")
		        || nodeType.getName().equalsIgnoreCase("Cisco 1841 Router BlackBox") || nodeType.getName().equalsIgnoreCase("Cisco 2610 Router BlackBox")
		        || nodeType.getName().equalsIgnoreCase("Cisco 2611 Router BlackBox") || nodeType.getName().equalsIgnoreCase("Cisco 1721 Router BlackBox"))
		        && indexOnBoard >= 10 && indexOnBoard <= 14)
		{
			sb = new StringBuffer();
			sb.append("Serial");
			sb.append((indexOnBoard - 10));
			return sb.toString();
		}
		if((nodeType.getName().equalsIgnoreCase("Cisco 1900 Wireless Router BlackBox") || nodeType.getName().equalsIgnoreCase("Cisco 2651 Router BlackBox")
		        || nodeType.getName().equalsIgnoreCase("Cisco 1841 Router BlackBox") || nodeType.getName().equalsIgnoreCase("Cisco 2610 Router BlackBox")
		        || nodeType.getName().equalsIgnoreCase("Cisco 2611 Router BlackBox") || nodeType.getName().equalsIgnoreCase("Cisco 1721 Router BlackBox"))
		        && indexOnBoard == 15)
		{
			return "Cellular0/0/0";
		}
		if(nodeType.getModel().equalsIgnoreCase(EquipmentTypes.ciscoRouterASA5540.toString()) && indexOnBoard == 4 && boardType.equalsIgnoreCase(PossibleBoardTypes.ASA5540_K8.toString()))
		{
			return "Management0/0";
		}
		if(nodeType.getModel().equalsIgnoreCase(EquipmentTypes.ciscoNexus7010.toString()) && slotIndex == 5 && indexOnBoard == 4)
		{
			return "mgmt0";
		}
		if(nodeType.getModel().equalsIgnoreCase(EquipmentTypes.Cisco_7206_VXR.toString()) && indexOnBoard == 7 && boardType.equalsIgnoreCase(PossibleBoardTypes.NPE_G2.toString()))
		{
			return "FastEthernet0/2";
		}
		if(nodeType.getModel().equalsIgnoreCase(EquipmentTypes.ciscoCatalyst3750.toString()) && boardType.equalsIgnoreCase(PossibleBoardTypes.WS_C3750X_48T_S.toString()))
		{
			if(indexOnBoard == 0)
				return "FastEthernet0/2";
			if(indexOnBoard < 48) {
				sb = new StringBuffer();
				sb.append("GigabitEthernet");
				sb.append(slotIndex);
				sb.append("/0/");
				sb.append(indexOnBoard);
				return sb.toString();
			}
			if(indexOnBoard > 52) {
				sb = new StringBuffer();
				sb.append("TengigabitEthernet");
				sb.append(slotIndex);
				sb.append("/1/");
				sb.append((indexOnBoard - 52));
				return sb.toString();
			}
			if(indexOnBoard > 48) {
				sb = new StringBuffer();
				sb.append("GigabitEthernet");
				sb.append(slotIndex);
				sb.append("/1/");
				sb.append((indexOnBoard - 48));
				return sb.toString();
			}
		}
		if((nodeType.getModel().equalsIgnoreCase(EquipmentTypes.ciscoCatalyst2960.toString()) && boardType.equalsIgnoreCase(PossibleBoardTypes.WS_C2960_48PST_L.toString()))
		        || (nodeType.getModel().equalsIgnoreCase(EquipmentTypes.CISCO_CATALYST_3560.toString()) && (boardType.equalsIgnoreCase(PossibleBoardTypes.WS_C3560_48PS_S.toString()) || boardType
		                .equalsIgnoreCase(PossibleBoardTypes.WS_C3560_48PS_E.toString())))
		        || (nodeType.getModel().equalsIgnoreCase(EquipmentTypes.ciscoCatalyst3750.toString()) && (boardType.equalsIgnoreCase(PossibleBoardTypes.WS_C3560_48PS_S.toString()) || boardType
		                .equalsIgnoreCase(PossibleBoardTypes.WS_C3750_48PS_S.toString()))))
		{
			if(indexOnBoard > 48) {
				sb = new StringBuffer();
				sb.append("GigabitEthernet");
				sb.append(slotIndex);
				sb.append("/");
				sb.append((indexOnBoard - 48));
				return sb.toString() ;
			}
		}
		if(nodeType.getModel().equalsIgnoreCase(EquipmentTypes.ciscoRouterME_3600X_24FS_M.toString()) && boardType.equalsIgnoreCase(PossibleBoardTypes.ME_3600X_24FS_M.toString()))
		{
			if(indexOnBoard > 24) {
				sb = new StringBuffer();
				sb.append("TengigabitEthernet");
				sb.append(slotIndex);
				sb.append("/");
				sb.append((indexOnBoard - 24));
				return  sb.toString();
			}
		}
		return null;
		
	}
}
