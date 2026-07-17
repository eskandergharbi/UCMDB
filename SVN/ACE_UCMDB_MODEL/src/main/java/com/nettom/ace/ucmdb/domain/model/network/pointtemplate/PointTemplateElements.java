package com.nettom.ace.ucmdb.domain.model.network.pointtemplate;


import java.util.Arrays;
import java.util.Comparator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlIDREF;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;

@Entity
@Table(name = "POINT_TEMPLATE_ELEMENTS")
public class PointTemplateElements extends NepObject {
	
	/**verionId*/private static final long serialVersionUID = 1L;
   
	/**
	 * Add only at end of enum,order is very important
	 * @author ttalib
	 *
	 */
	public enum PointElementType {
		Site,BTS,BSC,MSC,MGW,MSS,DDF,DXX,ADM,MFS,ATMSwitch,NodeB,eNodeB,RNC,SGSN,GGSN,Router,EthernetSwitch,TRAU,SmartExtension, ODF, WDM,IDU,BATTERY, GENERATOR, MDU,ONT,RanBs,MDF,MultiTechnologyAccess,CELL, 
		BTS_Type,BSC_Type,MSC_Type,MGW_Type,MSS_Type,DXX_Type,ADM_Type,MFS_Type,ATMSwitch_Type,NodeB_Type,ENodeB_Type,RNC_Type,SGSN_Type,GGSN_Type,Router_Type,EthernetSwitch_Type,TRAU_Type,SmartExtension_Type, ODF_Type, WDM_Type,IDU_Type,BATTERY_Type, GENERATOR_Type, MDU_Type,ONT_Type,RanBs_Type,MME,SGW,MME_Type,SGW_Type,
		SRAN_Controllor, SRAN_Controllor_Type,COREELEMENT,COREELEMENT_Type,GSMCell,Misc_Traffic,Misc_TrafficDestination,Misc_Traffic_Type,Misc_TrafficDestination_Type,Optical_Splitter,Optical_Splitter_Type,Gsm_Rac,GsmRac_Type,Sync_Traffic,Sync_Traffic_Type,trlink,trlink_Type,CopperCable,CopperCable_Type,PcuCard,PcuCard_Type,FoCable,FoCable_Type,OspPathway,OspPathway_Type,MASK,MASK_Type
		,Trx,SpliceModule,SpliceModule_Type,ThreeGCell,ThreeGCarrier,Cell,Default,Trau_Board,Gsm_Lac,NodeInterface,CellTrackingArea,LteCellBean,CELLNEIGHBOR, CellRadioBandwidth,BOARD, TrxArfcn,SAC,URA,MultiTechnologyAccess_Type,AntennaSupport,GsmCellMaio, RadioAntenna, RadioAntennaBand,Repeater,Combiner,Splitter,TMA,TMB,SplitterBand, Feeder, Jumper, LogicalCircuit, HLR, CGP, IPCLK,MPLS_DETAILS,
		Sector,PlannedNode,NETWORK_SERVICE_PROVISIONING,CONFIGURED_RING, PlannedSiteTacticalNode, PlannedSiteStrategicNode ,AntennaArm, NECONNECTION, HSS,PGW,IPCLK_Type,HSS_Type,HLR_Type,PGW_Type, XDSL_BOX, XDSL_SPLITTER,Zone,COAX_CABLE,Repeater_Type,AntennaSupport_Type,RadioAntenna_Type,AntennaArm_Type,Combiner_Type,Jumper_Type,HqCeRelation,Dot1QVlan,FIXED_LINE_SERVICE_PROFILE,QinQMplsVlan,QINQ_P2P_ILL_VLAN,NEP_PROJECT, MULTITECHNOLOGYACCESS_TYPE,
		MPI,PASSIVENODE,CATALOG_WARRANTY, Customer, Pair, Exchange, PassiveCatalog, gNodeB;	
		//convert TemplateElementType to PossibleNodeType
		public static PossibleNodeType getPossibleNodeType(PointElementType type)
		{
			PossibleNodeType possibleNodeType = null;
			try
			{
				possibleNodeType = PossibleNodeType.valueOf(type.name());
			}
			catch(Exception e)
			{
				 
			}
			
			switch(type)
			{
				case SRAN_Controllor:
					return PossibleNodeType.SRanController;
				case GSMCell:
					return PossibleNodeType.GSM_CELL;
				case LteCellBean:
					return PossibleNodeType.LTE_CELL;
				case ThreeGCell:
					return PossibleNodeType.ThreeGCell;

				default:
					break;
			}
			
			return possibleNodeType;
		}
		
		public String toString() {
			switch (this)
			{
				case RanBs:
					return "SRAN-BS";
				case ATMSwitch:
					return "Atm Switch";
				case COREELEMENT:
					return "Core Element";
				case EthernetSwitch:
					return "Ethernet Switch";
				case MultiTechnologyAccess:
					return "Multi Technology Access";
				case Misc_TrafficDestination:
					return "IT/Misc Traffic Destination";
				case Misc_Traffic:
					return "IT/Misc Traffic";
				case AntennaSupport:
					return "Antenna Support";
				case Repeater:
					return "Repeater";
				case Combiner:
					return "Combiner";
				case Splitter:
					return "Splitter";
				case TMA:
					return "TMA";
				case CONFIGURED_RING:
					return "Configured Rings";
				case TMB:
					return "TMB";
				case Feeder:
					return "Feeder";
				case Jumper:
					return "Jumper";
				case LogicalCircuit:
					return "Tunnel";
				case PlannedNode:
					return "Planned	Node";
				case  AntennaArm:
					return "Antenna Arm";
				case LteCellBean:
					return "4G Cells";
				case ThreeGCell:
					return "3G Cells";
				case GSMCell:
					return "2G Cells";
				case Trau_Board:
					return "Trau Board";
				case ThreeGCarrier:
					return "3G Carriers";
				case SRAN_Controllor:
					return "SranController";
				case RadioAntenna:
					return "Radio Antenna";
				case NECONNECTION:
					return "Network Element Connection";
				case ODF:
					return "Fiber Distribution Frame";
				case MDF:
					return "Copper Distribution Frame";
				case HqCeRelation :
					return "HQ CE Relation";
				case Dot1QVlan :
					return "Dot1QVlan";
				case NEP_PROJECT:
					return "Project";
				case QinQMplsVlan:
					return "QinQMplsVlan";
				case MPI:
					return "MPI";
				case Customer:
					return "Customer";
				case Pair:
					return "Pair";
				case Exchange:
					return "Exchange";
					default:
					break;
			}
			
			return super.toString();
		}
		
		public static PointElementType valueOfNodeType(PossibleNodeType nodeType) {
			
			if(nodeType != null)
				for (PointElementType elementType : PointElementType.values())
				{
					if(elementType.name().equalsIgnoreCase(nodeType.name()))
						return elementType;
				}
			
			return null;
		}
		
		/**
		 * return PointElementTypeValues Sorted by name
		 * @return
		 */
		public static PointElementType[] getSortedElementType() {
			PointElementType[] elementTypes = PointElementType.values();
			Arrays.sort(elementTypes, new Comparator<PointElementType>() {
				
				@Override
				public int compare(PointElementType o1, PointElementType o2) {
					return o1.toString().compareToIgnoreCase(o2.toString());
				}
			});
			return elementTypes;
		}
	}
	private String pointTemplate;
	private String elementId;
	private String elementName;
	private PointElementType pointTemplateType;
	
	@Id
	@Column(name = "id", nullable = false)
	public String getId() {
		return this.id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	@Column(name = "pointtemplate")
	@XmlIDREF
	public String getPointTemplate() {
		return pointTemplate;
	}
	
	public void setPointTemplate(String pointTemplate) {
		this.pointTemplate = pointTemplate;
	}
	
	@Column(name="elementId")
	public String getElementId() {
		return elementId;
	}
	
	public void setElementId(String elementId) {
		this.elementId = elementId;
	}
	
	
	@Column(name = "nodetype", length = 100)
	@Enumerated(EnumType.STRING)
	public PointElementType getNode() {
		return pointTemplateType;
	}
	
	public void setNode(PointElementType pointTemplateType) {
		this.pointTemplateType = pointTemplateType;
	}
	
	@Transient
	public String getElementName() {
		return elementName;
	}
	
	public void setElementName(String elementName) {
		this.elementName = elementName;
	}
}
