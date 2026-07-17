package com.nettom.ace.ucmdb.domain.model.network;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 *
 * @author habdine
 */

@Entity
@Table(name = "ELEMENTADDITIONALINFO")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "DTYPE")
@DiscriminatorValue("ElementAdditionalInfoAttributeFree")
public  class ElementAdditionalInfo extends Followed {

	/** serialVersionUID */
	private static final long serialVersionUID = 1L;

	public enum ElementType {
		Site, WDM, BTS, BSC, NodeB, eNodeB, RNC, TrLink, IDU, ADM, AtmSwitch, SmartExtension, EthernetSwitch, Router, MSC, MGW, MSS, SGSN, GGSN, Circuit_Traffic, SRanBS, Battery, Generator,  MDU,MDF,ONT, Optical_Splitter,MultiTechnologyAccess,
		MASK,MME,SGW,SRAN_Controllor,CoreElement,Splitter,Combiner,TMA,TMB,Jumper,Feeder,CopperDistributionFrame,FiberDistributionFrame,
		Repeater,RadioAntenna,AntennaArm,AntennaSupport,TRX, ThreeGCarrier, UMTSCell, GSMCell, LTECell,Cgp,Ipclk,HLR,MFS,PcuCard,TrauBoard,CELL, AntennaSideArm, MWAntenna,
		Trau,Dxx,GsmDfd,Odf,FoCable,CopperCable,SpliceModule,AntennaOnSite,Cabinet,Shelf,Board,Transceiver,PassiveElement,PassiveCatalog,MiscTraffic, MiscTrafficDestination, HSS, PGW, UNKNOWN, Tunnel, Cloud, Circuit, BtsPiece,XDSL_SPLITTER,XDSL_BOX,ZONE,COAX_CABLE, OSP_PATHWAY, NodeInterface,OpticalSplitter,LogicalInterface,Subscriber,

		WDM_TYPE, BTS_TYPE,BSC_TYPE,ENODEB_TYPE, RNC_TYPE,IDU_TYPE,ADM_TYPE,ATMSWITCH_TYPE,SMARTEXTENSION_TYPE,ETHERNETSWITCH_TYPE,ROUTER_TYPE,MSC_TYPE,MGW_TYPE,MSS_TYPE,SGSN_TYPE,GGSN_TYPE,SRANBS_TYPE,MDU_TYPE,ONT_TYPE,OPTICAL_SPLITTER_TYPE,MULTITECHNOLOGYACCESS_TYPE,
		MME_TYPE,SGW_TYPE,SRAN_CONTROLLOR_TYPE,COREELEMENT_TYPE,IPCLK_TYPE,HLR_TYPE,MFS_TYPE,DXX_TYPE,HSS_TYPE,PGW_TYPE,XDSL_SPLITTER_TYPE,XDSL_BOX_TYPE,NODEB_TYPE, Autodeduced_RING, Configured_RING,NonLeased_Line_Link_TYPE,HandHole_TYPE,Man_Hole_TYPE,Pole_TYPE,Street_Cabinet_TYPE,Custom_Demarcation_TYPE,
		CABINET_TYPE,SHELF_TYPE,CARTRIDGE_TYPE,BOARD_TYPE,TRANCEIVER_TYPE,ODF_TYPE,MDF_TYPE,COPPER_DISTRIBUTION_FRAME_TYPE,FOCable_TYPE,DDFCabinet_TYPE,CopperCable_TYPE,Coax_Cable_TYPE,SpliceModule_TYPE,DFD_TYPE,MASK_TYPE,LeasedLine_TYPE,internal_link_TYPE,HqCeRelation,Dot1QVlan,Warehouse,WarehouseAsset,BarcodeSeries,BarcodeBatch,FIXED_LINK_SERVICE_PROFILE,MPLS_DETAILS,QINQ_P2P_VLAN,QINQ_MPLS_VLAN,NEP_KQI,NEP_KQI_TICKET,
		MPI,VENDOR_CONTACT_PERSON, Exchange, OspConnection, Device,gNodeB;

		public PossibleNodeType toPossibleNodeType()
		{
			switch(this)
			{
			case Site:
				return PossibleNodeType.Site;
			case WDM:
				return PossibleNodeType.WDM;
			case BTS:
				return PossibleNodeType.BTS;
			case BSC:
				return PossibleNodeType.BSC;
			case NodeB:
				return PossibleNodeType.NodeB;
			case eNodeB:
				return PossibleNodeType.eNodeB;
			case RNC:
				return PossibleNodeType.RNC;
			case TrLink:
				return PossibleNodeType.trlink;
			case IDU:
				return PossibleNodeType.IDU;
			case ADM:
				return PossibleNodeType.ADM;
			case AtmSwitch:
				return PossibleNodeType.ATMSwitch;
			case SmartExtension:
				return PossibleNodeType.SmartExtension;
			case EthernetSwitch:
				return PossibleNodeType.EthernetSwitch;
			case Router:
				return PossibleNodeType.Router;
			case MSC:
				return PossibleNodeType.MSC;
			case MGW:
				return PossibleNodeType.MGW;
			case MSS:
				return PossibleNodeType.MSS;
			case SGSN:
				return PossibleNodeType.SGSN;
			case GGSN:
				return PossibleNodeType.GGSN;
			case Circuit_Traffic:
				return PossibleNodeType.CircuitTraffic;
			case SRanBS:
				return PossibleNodeType.SRanController;
			case Battery:
				return PossibleNodeType.BATTERY;
			case Generator:
				return PossibleNodeType.GENERATOR;
			case MDU:
				return PossibleNodeType.MDU;
			case MDF:
				return PossibleNodeType.MDF;
			case ONT:
				return PossibleNodeType.ONT;
			case Optical_Splitter:
				return PossibleNodeType.Optical_Splitter;
			case MultiTechnologyAccess:
				return PossibleNodeType.MultiTechnologyAccess;
			case MASK:
				return PossibleNodeType.MASK;
			case MME:
				return PossibleNodeType.MME;
			case SGW:
				return PossibleNodeType.SGW;
			case SRAN_Controllor:
				return PossibleNodeType.SRanController;
			case CoreElement:
				return PossibleNodeType.COREELEMENT;
			case Splitter:
				return PossibleNodeType.Splitter;
			case Combiner:
				return PossibleNodeType.Combiner;
			case TMA:
				return PossibleNodeType.TMA;
			case TMB:
				return PossibleNodeType.TMB;
			case Jumper:
				return PossibleNodeType.Jumper;
			case Feeder:
				return PossibleNodeType.Feeder;
			case Repeater:
				return PossibleNodeType.Repeater;
			case RadioAntenna:
				return PossibleNodeType.RadioAntenna;
			case AntennaSupport:
				return PossibleNodeType.AntennaSupport;
			case AntennaArm:
				return PossibleNodeType.AntennaArm;
			case TRX:
				return PossibleNodeType.TRX;
			case ThreeGCarrier:
				return PossibleNodeType.ThreeGCarrier;
			case UMTSCell:
				return PossibleNodeType.ThreeGCell;
			case GSMCell:
				return PossibleNodeType.GSM_CELL;
			case LTECell:
				return PossibleNodeType.LTE_CELL;
			case Cgp:
				return PossibleNodeType.CGP;
			case HLR:
				return PossibleNodeType.HLR;
			case Ipclk:
				return PossibleNodeType.IPCLK;
			case MFS:
				return PossibleNodeType.MFS;
			case PcuCard:
				return PossibleNodeType.PcuCard;
			case TrauBoard:
				return PossibleNodeType.Trau_Board;
			case AntennaSideArm:
				return PossibleNodeType.AntennaSideArm;
			case MWAntenna:
				return PossibleNodeType.MWANTENNA;
			case Board:
				return PossibleNodeType.Board;
			case Cabinet:
				return PossibleNodeType.Cabinet;
			case DDFCabinet_TYPE:
				return PossibleNodeType.DDF_Cabinet_Type;
			case CopperCable:
				return PossibleNodeType.CopperCable;
			case Dxx:
				return PossibleNodeType.DXX;
			case FoCable:
				return PossibleNodeType.FoCable;
			case GsmDfd:
				return PossibleNodeType.DDF;
			case Odf:
				return PossibleNodeType.ODF;
			case PassiveElement:
				return PossibleNodeType.PASSIVENODE;
			case PassiveCatalog:
				return PossibleNodeType.PassiveCatalog;
			case Shelf:
				return PossibleNodeType.Shelf;
			case SpliceModule:
				return PossibleNodeType.SpliceModule;
			case CopperDistributionFrame:
				return PossibleNodeType.COPPER_DISTRIBUTION_FRAME;
			case FiberDistributionFrame:
				return PossibleNodeType.FIBER_DISTRIBUTION_FRAME;
			case Transceiver:
				return PossibleNodeType.Transceiver;
			case Trau:
				return PossibleNodeType.TRAU;
			case MiscTraffic:
				return PossibleNodeType.MiscTraffic;
			case MiscTrafficDestination:
				return PossibleNodeType.MiscTrafficDest;
			case HSS:
				return PossibleNodeType.HSS;
			case PGW:
				return PossibleNodeType.PGW;
			case Tunnel:
				return PossibleNodeType.Tunnel;
			case BtsPiece:
				return PossibleNodeType.BTS;
			case Circuit:
				return PossibleNodeType.Circuit;
			case XDSL_SPLITTER:
				return PossibleNodeType.XDSL_SPLITTER;
			case XDSL_BOX:
				return PossibleNodeType.XDSL_BOX;
			case ZONE:
				return PossibleNodeType.Zone;
			case COAX_CABLE:
				return PossibleNodeType.COAX_CABLE;
			case OSP_PATHWAY:
				return PossibleNodeType.OspPathway;
			case NodeInterface:
				return PossibleNodeType.NodeInterface;
			case LogicalInterface:
				return PossibleNodeType.LogicalInterface;
			case OpticalSplitter:
				return PossibleNodeType.Optical_Splitter;
			case NODEB_TYPE:
				return PossibleNodeType.NODEB_TYPE;
			case Exchange:
				return PossibleNodeType.Exchange;
			default:
				try {
					return PossibleNodeType.valueOf(this.toString());
				}catch (Exception e) {
					// TODO: handle exception
				}
				break;
			}

			return null;
		}

		@Override
		public String toString()
		{
			switch(this)
			{
			case CELL:
				return "Cell";
			case AntennaSideArm:
				return "Side Arm";
			case MPI:
				return "MPI";
			default:
				return super.toString();
			}
		}

		public boolean isCatalogItem() {

			switch (this)
			{
			case WDM_TYPE:
			case BTS_TYPE:
			case BSC_TYPE:
			case ENODEB_TYPE:
			case NODEB_TYPE:
			case RNC_TYPE:
			case IDU_TYPE:
			case ADM_TYPE:
			case ATMSWITCH_TYPE:
			case SMARTEXTENSION_TYPE:
			case ETHERNETSWITCH_TYPE:
			case ROUTER_TYPE:
			case MSC_TYPE:
			case MGW_TYPE:
			case MSS_TYPE:
			case SGSN_TYPE:
			case GGSN_TYPE:
			case SRANBS_TYPE:
			case MDU_TYPE:
			case ONT_TYPE:
			case OPTICAL_SPLITTER_TYPE:
			case MULTITECHNOLOGYACCESS_TYPE:
			case MME_TYPE:
			case SGW_TYPE:
			case SRAN_CONTROLLOR_TYPE:
			case COREELEMENT_TYPE:
			case IPCLK_TYPE:
			case HLR_TYPE:
			case MFS_TYPE:
			case DXX_TYPE:
			case HSS_TYPE:
			case PGW_TYPE:
			case XDSL_SPLITTER_TYPE:
			case XDSL_BOX_TYPE:
			case CABINET_TYPE:
			case SHELF_TYPE:
			case CARTRIDGE_TYPE:
			case BOARD_TYPE:
			case TRANCEIVER_TYPE:
			case ODF_TYPE:
			case COPPER_DISTRIBUTION_FRAME_TYPE:
			case FOCable_TYPE:
			case CopperCable_TYPE:
			case Coax_Cable_TYPE:
			case SpliceModule_TYPE:
			case DFD_TYPE:
			case COAX_CABLE:
			case MASK_TYPE:
			case NonLeased_Line_Link_TYPE:
			case LeasedLine_TYPE:
			case internal_link_TYPE:
			case HandHole_TYPE:
			case Man_Hole_TYPE:
			case Pole_TYPE:
			case Street_Cabinet_TYPE:
			case Custom_Demarcation_TYPE:
			case PassiveCatalog:
				return true;
			default:
				return false;
			}
		}

		public String displayName() {

			switch (this)
			{
			case MDF:
				return CopperDistributionFrame.toString();
			case Odf:
				return FiberDistributionFrame.toString();
			default:
				return toString();
			}
		}
	}

	// Fields
	private String elementId;
	private ElementType elementType;
	private String versionId;

	private String attribute;
	protected String value;
	private String category;
	private String note;

	// Constructors
	/** default constructor */
	public ElementAdditionalInfo() {
	}

	/** minimal constructor */
	public ElementAdditionalInfo(String id) {
		this.id = id;
	}



	public ElementAdditionalInfo(String attribute, String value, String category, String note) {
		super();
		this.attribute = attribute;
		this.value = value;
		this.category = category;
		this.note = note;
	}

	// Property accessors
	@Override
	@Id
	@Column(name = "AdditionalInfoID", nullable = false)
	public String getId() {
		return this.id;
	}

	@Override
	public void setId(String id) {
		this.id = id;
	}

	@Column(name = "VersionID")
	public String getVersionId() {
		return this.versionId;
	}

	public void setVersionId(String versionId) {
		this.versionId = versionId;
	}

	@Column(name = "ElementId", length = 100)
	public String getElementId() {
		return elementId;
	}

	public void setElementId(String elementId) {
		this.elementId = elementId;
	}

	@Column(name = "ElementType", length = 100)
	@Enumerated(EnumType.STRING)
	public ElementType getElementType() {
		return elementType;
	}

	public void setElementType(ElementType elementType) {
		this.elementType = elementType;
	}

	@Column(name = "Attribute")
	public String getAttribute() {
		return attribute;
	}

	public void setAttribute(String attribute) {
		this.attribute = attribute;
	}

	@Column(name = "Value")
	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	@Column(name = "Category")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@Column(name = "Note")
	@Lob
	public String getNote() {
		return note;
	}

	public void setNote(String note) {
		this.note = note;
	}

	public boolean matchPattern(String typesAndAttributesPattern) {
		//typesAndAttributesPattern example:
		//Site(A1|A2|A3|);BTS(A1|A2|A5|);BSC;

		if(typesAndAttributesPattern.contains(elementType + ";"))
			return true;

		String thisPatternString = ".*" + elementType + "(.*" + attribute + "\\|.*);";

		Pattern pattern = Pattern.compile(thisPatternString);

		Matcher matcher = pattern.matcher(typesAndAttributesPattern);

		return matcher.matches();
	}

	public void copy(ElementAdditionalInfo additionalInfo) {
		this.elementId = additionalInfo.getElementId();
		this.elementType = additionalInfo.getElementType();
		this.versionId = additionalInfo.getVersionId();

		this.attribute = additionalInfo.getAttribute();
		this.value = additionalInfo.getValue();
		this.category = additionalInfo.getCategory();
		this.note = additionalInfo.getNote();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!(obj instanceof ElementAdditionalInfo))
			return false;
		ElementAdditionalInfo other = (ElementAdditionalInfo) obj;
		return Objects.equals(attribute, other.attribute);
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(attribute);
		return result;
	}

	@Override
	public String toString()
	{
		return attribute;
	}
	@Transient
	public Map<String,List<String>> splitNote() {
		Map<String,List<String>> res = new HashMap<String,List<String>>();

		if(note!=null)
		{
			String[] array = note.split(";");

			if(array.length > 0)
				for (int i = 0; i < array.length; i++)
				{
					String[] keyValue = array[i].split("=");
					if(keyValue.length == 2)
					{
						if(res.get(keyValue[0].trim()) == null)
							res.put(keyValue[0].trim(), new ArrayList<String>());
						res.get(keyValue[0].trim()).add(keyValue[1].trim());
					}
				}
		}
		return res;
	}
	
	public InvAdditionalInformation toInvElementAdditionalInfo() {

		InvAdditionalInformation invAdditionalInformation = new InvAdditionalInformation();
		invAdditionalInformation.setId(getId());
		invAdditionalInformation.setAttribute(getAttribute());
		invAdditionalInformation.setCategory(getCategory());
		invAdditionalInformation.setElementId(getElementId());
		invAdditionalInformation.setElementType(getElementType().toString());
		invAdditionalInformation.setExternalCode(getExternalCode());
		invAdditionalInformation.setNetStatus(getNetStatus());
		invAdditionalInformation.setNote(getNote());
		invAdditionalInformation.setValue(getValue());
		invAdditionalInformation.setVersionId(getVersionId());
		return invAdditionalInformation;
	}
}