package com.nettom.ace.ucmdb.domain.model.treenode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.List;

import javax.swing.Icon;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeNode;

import com.nettom.ace.ucmdb.domain.model.ImporterNeType;
import com.nettom.ace.ucmdb.domain.model.JasperEnums.ForecastElementType;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.NptObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;

public class IconNode extends DefaultMutableTreeNode implements Comparable<IconNode> {

	static final long serialVersionUID = 2;

	private Icon icon;
	public boolean selected;
	private String nodeID;
	private String nodeName;
	private Object source;

	public static void main(String[] args) {
		try {
			System.out.println(NODES.valueOf(PossibleNodeType.Board));
		} catch (Exception e) {
			// System.out.println(StringUtils.substring(ExceptionUtils.getStackTrace(e),0,300));
		}
	}

	public static enum NODES {

		Folder, Region, Project, Site, TrLink, Wdm_Link, BTS, GSMCell, TRX, BSC, BscPiece, MSC, MGW, MSS, DFD,
		DFDCabinet, DXX, ADM, MFS, ATMSwitch, L1Link, NodeB, RNC, RNC_SUBRACK, SGSN, GGSN, ROUTER, EthernetSwitch, TRAU,
		TRAUBOARD, LAC, RAC, Ring, SmartExtension, ODF, ODFCabinet, ODFMagazine, ODFPort, SyncTraffic, SyncTrafficDest,
		ItMiscTraffic, ItMiscDestination, MANUFACTURER, CodingScheme, ChannelElement, SpreadingFactor, CS_SERVICE,
		PS_SERVICE, PCU_CARD, LeasedLine, TrauBoardType4TrauType, Tributary, BTSMiscellaneous, UMTSCell, BSCTraffic,
		GSM_MSC, UMTS_MSC, Hybrid_MSC, DFD_GSM, DFD_UMTS, FakeNodeB, GSM_SGSN, UMTS_SGSN, Hybrid_SGSN, GSM_GGSN,
		UMTS_GGSN, Hybrid_GGSN, HUB, GB, MFSTraffic, GSM_LAC, GSM_RAC, Umts_LAC, Umts_RAC, ROUTERTraffic, SpliceModule,
		FOCable, OspPathway, OSPPATHWAYCONDUIT, OSPPATHWAYINNERDUCT, PatchPanel, FOBufferTube, FoStrand,
		OpticalConnector, FrequencyGrid, FOTransciever, OpticalAmplifier, WDM, ZONE, GEO_ZONE, EXCHANGE_ZONE,
		CABINET_ZONE, DP_ZONE, ZONETYPE, ZONETYPEPAIR, AREA, ThreeGCarrier, IDU, OIDU, VPN, RSVP, IPData, VLAN, CVLAN,
		SVLAN, LSP, Lambda, LambdaService, BOARD, SUBINTERFACE, TRANCEIVER, MISC_Traffic, Circuit_Traffic,
		Circuit_Traffic_Massive, DXX_Configuration, VCX, LINKCONFIGURATION, ANTENNATYPE, ODUTYPE, FREQUENCYTYPE,
		MODULATIONTYPE, CABINET, SHELF, Equipment_Model, Site_Manager, Site_Priority, Site_Category, Trlink_Category,
		DWDM, RAN_BS, Battery, Generator, MDU, MultiTechnologyAccess, ONT, Optical_Splitter, CopperCableType,
		CopperCable, CopperSubUnit, CopperPair, MDF, MDFCabinet, MDFMagazine, MDFPort, MISC_Traffic_dest, MaskType,
		MASK, ODFPORT, Group, Operator, eNodeB, MME, SGW, SRanController, COREELEMENT, CELLANTENNA, LambdaFrequency,
		LTECell, internal_link, TAC, InventoryNeighbor, Circuit, LOGICALCIRCUIT, BoardTypePort, FDDBand, TDDBand,
		NECONNECTION, ENodeB, AlarmObject, SAC, URA, AntennaSupport, RadioAntenna, IPRange, VRF, LogicalInterface,
		AntennaArm, Repeater, Combiner, Splitter, TMA, TMB, Jumper, Feeder, CARTRIDGE, PassiveCategory, PassiveElement,
		PassiveCatalog, HLR, CGP, IPCLK, ARFCN, MPLS_ATTRIBUTES, JumperTypeBand, CombinerTypeBand, FeederTypeBand,
		SplitterTypeBand, Actual_Demand, TrLinkTxMedium, MeasCostModel, MeasEastCostModel, BtRbsCostMatrix,
		EAD1000CostModel, BtEad100CostMatrix, BtRbsBill, FinancialDatabase, PlannedNode, PlannedSiteTacticalNode,
		PlannedLinkTacticalNode, PlannedSiteStrategicNode, PlannedLinkStrategicNode, LOS, CAPACITY_PLANNING_INFO,
		SERVICE_INSTANCE_INTERFACE, NEIGHBOR_RECORD, SIDE_ARM, MW_ANTENNA, MW_ANTENNA_CFG, MW_ANTENNA_PARENT,
		AntennaSupport_Parent, SIDE_ARM_PARENT, ConfigurationAudit, ISISConfiguration, OSPFConfiguration,
		ASSET_TRACKING_HISTORY, Site_Component, RFCONNECTION, HSS, PGW, MultiAccessTechnology, Cell, Cloud, BtsPiece,
		SYSTEM_INTERFACE, CC_INFO, XDSL_SPLITTER, XDSL_BOX, ACTIVE_OSP_NODES, COAX_CABLE_TYPE, COAX_CABLE, COAX_PAIR,
		COAX_SUBUNIT, COAX_CABLE_TYPE_STANDARDS, FIBER_DISTRIBUTION_FRAME, COPPER_DISTRIBUTION_FRAME, NodeInterface,
		RadioAntennaBand, WDM_TYPE, BTS_TYPE, BSC_TYPE, ENODEB_TYPE, RNC_TYPE, IDU_TYPE, ADM_TYPE, ATMSWITCH_TYPE,
		SMARTEXTENSION_TYPE, ETHERNETSWITCH_TYPE, ROUTER_TYPE, MSC_TYPE, MGW_TYPE, MSS_TYPE, SGSN_TYPE, GGSN_TYPE,
		SRANBS_TYPE, MDU_TYPE, ONT_TYPE, OPTICAL_SPLITTER_TYPE, MULTITECHNOLOGYACCESS_TYPE, MME_TYPE, SGW_TYPE,
		SRAN_CONTROLLOR_TYPE, COREELEMENT_TYPE, IPCLK_TYPE, HLR_TYPE, MFS_TYPE, DXX_TYPE, HSS_TYPE, PGW_TYPE,
		XDSL_SPLITTER_TYPE, XDSL_BOX_TYPE, NODEB_TYPE, Autodeduced_RING, Configured_RING, NONLEASED_LINE_LINK_TYPE,
		HANDHOLE_TYPE, MAN_HOLE_TYPE, POLE_TYPE, STREET_CABINET_TYPE, Custom_Demarcation_TYPE, CABINET_TYPE, SHELF_TYPE,
		CARTRIDGE_TYPE, BOARD_TYPE, TRANCEIVER_TYPE, COPPER_DISTRIBUTION_FRAME_TYPE, FIBER_DISTRIBUTION_FRAME_TYPE,
		FOCable_TYPE, SPLICEMODULE_TYPE, MASK_TYPE, LEASEDLINE_TYPE, INTERNAL_LINK_TYPE, MPI, IPDataV6, CLOUD_LINKS,
		EXCHANGE, EXPLICIT_PATH,GNodeB;

		public String toString() {
			switch (this) {
			case AREA:
				return "Region";
			case ItMiscTraffic:
				return "IT/Misc Traffic";
			case ItMiscDestination:
				return "IT/Misc Destination";
			case DFDCabinet:
				return "DFDCabinet";
			case DFD:
				return "DDF";
			case SVLAN:
				return "S-VLAN";
			case CVLAN:
				return "C-VLAN";
			case VLAN:
				return "VLAN";
			case Equipment_Model:
				return "Equipment Model";
			case WDM:
				return "WDM";
			case RAN_BS:
				return "SRAN_BS";
			case MDF:
				return "MDF";
			case MASK:
				return "MASK";
			case CopperCableType:
				return "Copper Cable Type";
			case CopperCable:
				return "Copper Cable";
			case MDU:
				return "MDU";
			case ONT:
				return "ONT";
			case Optical_Splitter:
				return "Optical Splitter";
			case MultiTechnologyAccess:
				return "Multi Technology Access";
			case CopperSubUnit:
				return "Copper Sub-Unit";
			case CopperPair:
				return "Copper Pair";
			case OspPathway:
				return "OSP Pathway";
			case SpliceModule:
				return "Splice Module";
			case GSM_LAC:
				return "2G Lac";
			case GSM_RAC:
				return "2G Rac";
			case Umts_LAC:
				return "3G Lac";
			case Umts_RAC:
				return "3G Rac";
			case COREELEMENT:
				return "CoreElement";
			case LambdaFrequency:
				return "LambdaFrequency";
			case LTECell:
				return "4G Cell";
			case GSMCell:
				return "2G Cell";
			case UMTSCell:
				return "3G Cell";
			case Circuit:
				return "Circuit";
			case internal_link:
				return "Internal Link";
			case TAC:
				return "Tac";
			case InventoryNeighbor:
				return "Cell Neighbor";
			case DFD_GSM:
				return "DDF";
			case FDDBand:
				return "FDD Bands";
			case TDDBand:
				return "TDD Bands";
			case NECONNECTION:
				return "Network Element Connection";
			case AlarmObject:
				return "Alarm Object";
			case SAC:
				return "Sac";
			case URA:
				return "Ura";
			case PassiveCategory:
				return "Passive Category";
			case PassiveElement:
				return "Passive Element";
			case PassiveCatalog:
				return "Passive Catalog";
			case ARFCN:
				return "ARFCNs";
			case JumperTypeBand:
				return "Jumper Type Bands";
			case CombinerTypeBand:
				return "Combiner Type Bands";
			case FeederTypeBand:
				return "Feeder Type Bands";
			case SplitterTypeBand:
				return "Splitter Type Bands";
			case MPLS_ATTRIBUTES:
				return "MPLS Attributes";
			case CAPACITY_PLANNING_INFO:
				return "Capacity Planning info";
			case TrLinkTxMedium:
				return "Transmission Link medium type";
			case LOS:
				return "LOS";
			case SERVICE_INSTANCE_INTERFACE:
				return "Service Instance Interface";
			case NEIGHBOR_RECORD:
				return "Neighbor Record";
			case SIDE_ARM:
				return "Side Arm";
			case MW_ANTENNA:
			case MW_ANTENNA_CFG:
				return "MW Antenna";
			case MW_ANTENNA_PARENT:
				return "MW Antenna";
			case AntennaSupport_Parent:
				return "Antenna Support";
			case SIDE_ARM_PARENT:
				return "Side Arm";
			case ISISConfiguration:
				return "ISIS Configuration";
			case OSPFConfiguration:
				return "OSPF Configuration";
			case ASSET_TRACKING_HISTORY:
				return "Asset Tracking History";
			case PCU_CARD:
				return "PCU Card";
			case Site_Component:
				return "Site Component";
			case LOGICALCIRCUIT:
				return "Tunnel";
			case MultiAccessTechnology:
				return "Multi Access Technology";
			case SYSTEM_INTERFACE:
				return "System Interface";
			case XDSL_SPLITTER:
				return "xDSL Splitter";
			case XDSL_BOX:
				return "xDSL Box";
			case ACTIVE_OSP_NODES:
				return "Active NEs";
			case COAX_CABLE:
				return "Coax Cable";
			case COAX_CABLE_TYPE:
				return "Coax Cable Type";
			case COAX_PAIR:
				return "Coax Pair";
			case COAX_SUBUNIT:
				return "Coax SubUnit";
			case COAX_CABLE_TYPE_STANDARDS:
				return "Coax Cable Standards";
			case FIBER_DISTRIBUTION_FRAME:
				return "Fiber Distribution Frame";
//				case MDFMagazine:
//					return "Copper Distribution Frame";
			case RadioAntennaBand:
				return "Radio Antenna Band";
			case MPI:
				return "MPI";
			case EXCHANGE:
				return "Exchange";
			case EXPLICIT_PATH:
				return "Explicit Path";

			default:
				return super.toString();

			}
		}

		public static NODES valueOf(PossibleNodeType possibleNodeType) {

			switch (possibleNodeType) {
			case Router:
				return ROUTER;
			case MiscTraffic:
				return ItMiscTraffic;
			case MiscTrafficDest:
				return ItMiscDestination;
			case WDM:
				return WDM;
			case RanBs:
				return RAN_BS;
			case BATTERY:
				return Battery;
			case GENERATOR:
				return Generator;
			case Optical_Splitter:
				return Optical_Splitter;
			case MultiTechnologyAccess:
				return MultiTechnologyAccess;
			case MDU:
				return MDU;
			case ONT:
				return ONT;
			case MDF:
				return MDF;
			case MASK:
				return MASK;
			case OspPathway:
				return OspPathway;
			case SpliceModule:
				return SpliceModule;
			case FoCable:
				return FOCable;
			case CopperCable:
				return CopperCable;
			case DDF:
				return DFD;
			case DDF_GSM:
				return DFD_GSM;
			case Group:
				return Group;
			case Operator:
				return Operator;
			case COREELEMENT:
				return COREELEMENT;
			case CircuitTraffic:
				return Circuit_Traffic;
			case GSM_CELL:
				return GSMCell;
			case ThreeGCell:
				return UMTSCell;
			case LTE_CELL:
				return LTECell;
			case RadioAntenna:
				return RadioAntenna;
			case LOS:
				return LOS;
			case AntennaSupport:
				return AntennaSupport;
			case AntennaArm:
				return AntennaArm;
			case PASSIVENODE:
				return PassiveElement;
			case PassiveCatalog:
				return PassiveCatalog;
			case NECONNECTION:
				return NECONNECTION;
			case ThreeGCarrier:
				return ThreeGCarrier;
			case AntennaSideArm:
				return SIDE_ARM;
			case MWANTENNA:
				return MW_ANTENNA;
			case XDSL_SPLITTER:
				return XDSL_SPLITTER;
			case XDSL_BOX:
				return XDSL_BOX;
			case COAX_CABLE:
				return NODES.COAX_CABLE;
			case NodeInterface:
				return NodeInterface;
			case trlink:
				return NODES.TrLink;
			case CONFIGURED_RING:
				return NODES.Configured_RING;
			case Tunnel:
				return NODES.LOGICALCIRCUIT;
			default:
				try {
					return valueOf(possibleNodeType.toString());
				} catch (Exception e) {
					return valueOf(possibleNodeType.toString().toUpperCase());
				}

			}
		}

		public static String fromNeType(String netype) {

			if (netype == null)
				return null;
			if (netype.equals(ImporterNeType.NeTypes.ADM.toString())) {
				return IconNode.NODES.ADM.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.ATM.toString())) {
				return "ATM Switch";
			} else if (netype.equals(ImporterNeType.NeTypes.BSC.toString())) {
				return IconNode.NODES.BSC.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.BATTERY.toString())) {
				return "Battery";
			} else if (netype.equals(ImporterNeType.NeTypes.GENERATOR.toString())) {
				return "Generator";
			} else if (netype.equals(ImporterNeType.NeTypes.BTS.toString())) {
				return IconNode.NODES.BTS.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.DDF.toString())) {
				return IconNode.NODES.DFD.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.DXX.toString())) {
				return IconNode.NODES.DXX.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.GGSN.toString())) {
				return IconNode.NODES.GGSN.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.IDU.toString())) {
				return IconNode.NODES.IDU.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.MFS.toString())) {
				return IconNode.NODES.MFS.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.MSC.toString())) {
				return IconNode.NODES.MSC.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.NODEB.toString())) {
				return IconNode.NODES.NodeB.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.ENODEB.toString())) {
				return IconNode.NODES.eNodeB.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.ODF.toString())) {
				return IconNode.NODES.ODF.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.RNC.toString())) {
				return IconNode.NODES.RNC.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.SGSN.toString())) {
				return IconNode.NODES.SGSN.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.SITE.toString())) {
				return "Sites";
			} else if (netype.equals(ImporterNeType.NeTypes.TRAU.toString())) {
				return IconNode.NODES.TRAU.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.TRANSMISSION_LINK.toString())) {
				return IconNode.NODES.TrLink.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.ROUTER.toString())) {
				return "IP NEs";
			} else if (netype.equals(ImporterNeType.NeTypes.ETHERNETSWITCH.toString())) {
				return IconNode.NODES.EthernetSwitch.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.RAN_BS.toString())) {
				return "SRAN-BS";
			} else if (netype.equals(ImporterNeType.NeTypes.MDU.toString())) {
				return IconNode.NODES.MDU.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.ONT.toString())) {
				return IconNode.NODES.ONT.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.OPTICAL_SPLITTER.toString())) {
				return IconNode.NODES.Optical_Splitter.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.MULTI_TECHNOLOGY_ACCESS.toString())) {
				return IconNode.NODES.MultiTechnologyAccess.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.MME.toString())) {
				return IconNode.NODES.MME.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.SGW.toString())) {
				return IconNode.NODES.SGW.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.SRanController.toString())) {
				return IconNode.NODES.SRanController.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.COREELEMENT.toString())) {
				return "CoreElement";
			}

			else if (netype.equals(ImporterNeType.NeTypes.Internal_Link.toString())) {
				return "Internal Link";
			} else if (netype.equals(ImporterNeType.NeTypes.AntennaSupport.toString())) {
				return "Antenna Support";
			} else if (netype.equals(ImporterNeType.NeTypes.RadioAntenna.toString())) {
				return "Radio Antenna";
			} else if (netype.equals(ImporterNeType.NeTypes.Repeater.toString())) {
				return "Repeater";
			} else if (netype.equals(ImporterNeType.NeTypes.Combiner.toString())) {
				return "Combiner";
			} else if (netype.equals(ImporterNeType.NeTypes.Splitter.toString())) {
				return "Splitter";
			} else if (netype.equals(ImporterNeType.NeTypes.TMA.toString())) {
				return "TMA";
			} else if (netype.equals(ImporterNeType.NeTypes.TMB.toString())) {
				return "TMB";
			} else if (netype.equals(ImporterNeType.NeTypes.Jumper.toString())) {
				return "Jumper";
			} else if (netype.equals(ImporterNeType.NeTypes.Feeder.toString())) {
				return "Feeder";
			} else if (netype.equals(ImporterNeType.NeTypes.PASSIVECATALOGCATEGORY.toString())
					|| netype.equals(ImporterNeType.NeTypes.PASSIVENODECATEGORY.toString())) {
				return IconNode.NODES.PassiveCategory.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.PASSIVENODE.toString())
					|| netype.equals(ImporterNeType.NeTypes.PASSIVECATALOG.toString())) {
				return IconNode.NODES.PassiveElement.toString();
			} else if (netype.equals(ImporterNeType.NeTypes.HLR.toString())) {
				return "HLR";
			} else if (netype.equals(ImporterNeType.NeTypes.CGP.toString())) {
				return "CGP";
			} else if (netype.equals(ImporterNeType.NeTypes.IPCLK.toString())) {
				return "IPCLK";
			} else if (netype.equals(ImporterNeType.NeTypes.MGW.toString())) {
				return "MGW";
			} else if (netype.equals(ImporterNeType.NeTypes.MSS.toString())) {
				return "MSS";
			} else if (netype.equals(ImporterNeType.NeTypes.LOS.toString())) {
				return "LOS";
			} else if (netype.equals(ImporterNeType.NeTypes.HSS.toString())) {
				return "HSS";
			} else if (netype.equals(ImporterNeType.NeTypes.PGW.toString())) {
				return "PGW";
			} else if (netype.equals(ImporterNeType.NeTypes.MULTI_TECHNOLOGY_ACCESS)) {
				return "MultiTechnologyAccess";
			} else if (netype.equals(ImporterNeType.NeTypes.XDSL_SPLITTER)) {
				return "XDSL Splitter";
			} else if (netype.equals(ImporterNeType.NeTypes.XDSL_BOX)) {
				return "XDSL Box";
			}
			return "";
		}

		public ElementType toElementType() {
			switch (this) {
			case Site:
				return ElementType.Site;
			case TrLink:
				return ElementType.TrLink;
			case ADM:
				return ElementType.ADM;

			case BTS: {
				return ElementType.BTS;
			}
			case BSC: {
				return ElementType.BSC;
			}
			case Battery: {
				return ElementType.Battery;
			}
			case Generator: {
				return ElementType.Generator;
			}
			case NodeB: {
				return ElementType.NodeB;
			}
			case eNodeB: {
				return ElementType.eNodeB;
			}
			case MSC: {
				return ElementType.MSC;
			}
			// case MFS:
			// {
			// return ElementType.m;
			//
			// }
			case RNC: {
				return ElementType.RNC;
			}
			case SGSN: {
				return ElementType.SGSN;
			}
			case GGSN: {
				return ElementType.GGSN;
			}

			// case DXX:
			// {
			// return ElementType.;
			// }

			case IDU: {
				return ElementType.IDU;
			}
			case SmartExtension: {
				return ElementType.SmartExtension;
			}
			// case ODF:
			// {
			// return ElementType.o;
			// }
			case ROUTER: {
				return ElementType.Router;
			}
			case EthernetSwitch: {
				return ElementType.EthernetSwitch;
			}
			case ATMSwitch: {
				return ElementType.AtmSwitch;
			}
			case RAN_BS: {
				return ElementType.SRanBS;
			}
			case Circuit_Traffic:
				return ElementType.Circuit_Traffic;
			case MDU:
				return ElementType.MDU;
			case ONT:
				return ElementType.ONT;
			case Optical_Splitter:
				return ElementType.Optical_Splitter;

			case MultiTechnologyAccess:
				return ElementType.MultiTechnologyAccess;

			case MDF:
				return ElementType.MDF;
			case MASK:
				return ElementType.MASK;
			case COREELEMENT: {
				return ElementType.CoreElement;
			}
			case WDM:
				return ElementType.WDM;
			case MGW:
				return ElementType.MGW;
			case SGW:
				return ElementType.SGW;
			case MSS:
				return ElementType.MSS;
			case MME:
				return ElementType.MME;
			case Splitter:
				return ElementType.Splitter;
			case Combiner:
				return ElementType.Combiner;
			case TMA:
				return ElementType.TMA;
			case TMB:
				return ElementType.TMB;
			case Jumper:
				return ElementType.Jumper;
			case Feeder:
				return ElementType.Feeder;
			case SRanController:
				return ElementType.SRAN_Controllor;
			case Repeater:
				return ElementType.Repeater;
			case RadioAntenna:
				return ElementType.RadioAntenna;
			case AntennaSupport:
				return ElementType.AntennaSupport;
			case AntennaArm:
				return ElementType.AntennaArm;
			case TRX:
				return ElementType.TRX;
			case ThreeGCarrier:
				return ElementType.ThreeGCarrier;
			case GSMCell:
				return ElementType.GSMCell;
			case UMTSCell:
				return ElementType.UMTSCell;
			case LTECell:
				return ElementType.LTECell;
			case CGP:
				return ElementType.Cgp;
			case HLR:
				return ElementType.HLR;
			case IPCLK:
				return ElementType.Ipclk;
			case MFS:
				return ElementType.MFS;
			case PCU_CARD:
				return ElementType.PcuCard;
			case TRAUBOARD:
				return ElementType.TrauBoard;
			case SIDE_ARM:
				return ElementType.AntennaSideArm;
			case MW_ANTENNA:
				return ElementType.MWAntenna;
			case PassiveElement:
				return ElementType.PassiveElement;
			case CABINET:
				return ElementType.Cabinet;
			case SHELF:
				return ElementType.Shelf;
			case BOARD:
				return ElementType.Board;
			case TRANCEIVER:
				return ElementType.Transceiver;
			case CopperCable:
				return ElementType.CopperCable;
			case DFD:
				return ElementType.GsmDfd;
			case DFD_GSM:
				return ElementType.GsmDfd;
			case DXX:
				return ElementType.Dxx;
			case ENodeB:
				return ElementType.eNodeB;
			case FOCable:
				return ElementType.FoCable;
			case ODF:
				return ElementType.Odf;
			case SpliceModule:
				return ElementType.SpliceModule;
			case TRAU:
				return ElementType.Trau;

			case MISC_Traffic:
				return ElementType.MiscTraffic;

			case MISC_Traffic_dest:
				return ElementType.MiscTrafficDestination;
			case HSS:
				return ElementType.HSS;
			case PGW:
				return ElementType.PGW;
			case LOGICALCIRCUIT:
				return ElementType.Tunnel;
			case BtsPiece:
				return ElementType.BtsPiece;
			case XDSL_SPLITTER:
				return ElementType.XDSL_SPLITTER;
			case XDSL_BOX:
				return ElementType.XDSL_BOX;
			case ZONE:
				return ElementType.ZONE;
			case COAX_CABLE:
				return ElementType.COAX_CABLE;
			case NodeInterface:
				return ElementType.NodeInterface;
			case LogicalInterface:
				return ElementType.LogicalInterface;
			case MPI:
				return ElementType.MPI;
			default:
				break;
			}

			try {
				return ElementType.valueOf(toString());
			} catch (Exception e) {
				return null;
			}
		}

		public static ForecastElementType fromNodes(NODES node) {
			switch (node) {
			case BSC:
				return ForecastElementType.BSC;
			case BTS:
				return ForecastElementType.BTS;
			case RNC:
				return ForecastElementType.RNC;
			case NodeB:
				return ForecastElementType.NODEB;
			case eNodeB:
				return ForecastElementType.ENODEB;
			case GSMCell:
				return ForecastElementType.CELL_2G;
			case UMTSCell:
				return ForecastElementType.CELL_3G;
			case LTECell:
				return ForecastElementType.CELL_4G;
			default:
				break;
			}

			return null;
		}

		public ForecastElementType toForecastElementType() {
			return fromNodes(this);
		}
	};

	public NODES category;

	public String getNodeName() {
		return nodeName;
	}

	public void setNodeName(String _nodeName) {
		this.nodeName = _nodeName;
	}

	// leafs
	public IconNode(String _iD, String _name, NODES _category) {
		this(_iD, _name, true, null, _category);
	}

	public IconNode(String _iD, String _name, Icon icon, NODES _category) {
		this(_iD, _name, true, icon, _category);
	}

	@SuppressWarnings("rawtypes")
	public IconNode(Object src, NODES _category) {

		super(src, true);
		this.icon = null;
		nodeName = src.toString();

		if (src instanceof NepObject)
			nodeID = ((NepObject) src).getId();
		if (src instanceof NptObject)
			nodeID = ((NptObject) src).getID_NPT();

		category = _category;
		selected = false;

		source = src;
	}

	public IconNode(String _iD, String _name, boolean _allowsChildren, Icon _icon, NODES _category) {
		super(_name, _allowsChildren);
		this.icon = _icon;
		nodeName = _name;
		category = _category;
		nodeID = _iD;
		selected = false;
	}

	// folders
	public IconNode(String _iD, NODES _category) {
		this(_iD, true, null, _category);
	}

	public IconNode(String _iD, boolean _allowsChildren, Icon _icon, NODES _category) {
		super(_iD, _allowsChildren);
		this.icon = _icon;
		nodeName = _iD;
		category = _category;
		nodeID = _iD;
		selected = false;
	}

	public IconNode(NODES _category) {
		this.category = _category;
	}

	public String getNodeID() {
		return nodeID;
	}

	public void setNodeID(String nodeID) {
		this.nodeID = nodeID;
	}

	public Object getSource() {
		return source;
	}

	public void setSource(Object source) {
		this.source = source;
	}

	@SuppressWarnings("unchecked")
	public void sort() {

		if (children != null)
		{
			List childList = new ArrayList<TreeNode>(children);
			Collections.sort(childList);
		}
	}

	@SuppressWarnings("unchecked")
	public void sort(Comparator<IconNode> comparator) {

		if (children != null)
		{
			List childList = new ArrayList<TreeNode>(children);
			Collections.sort(childList,comparator);
		}
 	}

	@Override
	public int compareTo(IconNode o) {

		if (o == null)
			return -1;

		if (category != null && o != null && o.getCategory() != null) {
			if (category == NODES.Folder && o.getCategory() == NODES.Folder)
				return category.toString().compareTo(o.getCategory().toString());
			else if (category == NODES.Folder && o.getCategory() != NODES.Folder)
				return -1;
			else if (category != NODES.Folder && o.getCategory() == NODES.Folder)
				return 1;
		}
		if (userObject != null && o != null && o.getUserObject() != null && userObject instanceof Long
				&& o.getUserObject() instanceof Long)
			return ((Long) userObject).compareTo((Long) o.getUserObject());

		return (nodeName != null && o.nodeName != null ? nodeName.compareTo(o.nodeName)
				: this.toString().compareTo(o.toString()));
	}

	public Icon getIcon() {
		return icon;
	}

	public void setIcon(Icon icon) {
		this.icon = icon;
	}

	public NODES getCategory() {
		return category;
	}

	public void setCategory(NODES category) {
		this.category = category;
	}

	public boolean isSelected() {
		return selected;
	}

	public void setSelected(boolean selected) {
		this.selected = selected;
	}

	public IconNode getChild(String childId) {

		Enumeration<?> e = breadthFirstEnumeration();

		while (e.hasMoreElements()) {
			IconNode node = (IconNode) e.nextElement();
			if (node.getNodeID().equals(childId))
				return node;
		}

		return null;
	}

	public IconNode removeChild(String childId) {

		IconNode child = getChild(childId);
		if (child != null)
			remove(child);

		return child;
	}

	@Override
	public void remove(int childIndex) {
		children.removeElementAt(childIndex);
	}

	public boolean isEmpty() {
		return getChildCount() == 0;
	}
}
