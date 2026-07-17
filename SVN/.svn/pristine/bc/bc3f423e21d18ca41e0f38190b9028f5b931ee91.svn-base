package com.nettom.ace.ucmdb.domain.model.dwdm;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;

public class OspJumperingEnums{
	
	public enum OspJumperingType {
		FiberDistributionFrame,CopperDistributionFrame,FoCable,CopperCable,MTAN,OpticalSplitter,ONT,xDslBox,xDslSplitter,SmartExtension,MDU,Bts,NodeB,eNodeB,RanBs,BSC,RNC,SranController,HLR,HSS,CGP,IPCLK,MME,MSC,SGW,MGW,SGSN,PGW,GGSN,MSS,COREELEMENT,IDU,ADM,WDM,Router,EthernetSwitch,Misc;    	
		
		
		public boolean isNeType()
		{
			switch(this)
			{
				case Bts:case NodeB:case eNodeB:case SmartExtension:case MTAN : case OpticalSplitter : case ONT: case xDslBox: case xDslSplitter : case MDU:
				case RanBs: case BSC : case RNC : case SranController : case HLR : case HSS : case CGP : case IPCLK: case MME : case MSC : case SGW: case MGW : case SGSN : case PGW : case GGSN : case MSS : case COREELEMENT : case IDU : case ADM : case WDM : case Router: case EthernetSwitch : case Misc:
					return true;
				default: 
					return false;
			}

		}
		
		public boolean isEndDevice()
		{
			if(this == ONT || this == xDslBox || this == MDU)
				return true;
			return false;
		}
		
		public boolean isDistributionFrameType()
		{
			switch(this)
			{
				case FiberDistributionFrame : case CopperDistributionFrame :
					return true;
				default: 
					return false;
			}
		}
		
		public boolean isCableType()
		{
			switch(this)
			{
				case FoCable : case CopperCable:
					return true;
				default:
					return false;
			}
		}
		
		public OspConnectionNodeType toOspConnectionNodeType()
		{
			switch(this)
			{
				case FoCable:
					return OspConnectionNodeType.FoStrand;
				case CopperCable:
					return OspConnectionNodeType.CopperPair;
				case FiberDistributionFrame:
					return OspConnectionNodeType.OdfPort;
				case CopperDistributionFrame:
					return OspConnectionNodeType.MdfPort;
				default:
					return OspConnectionNodeType.NodeInterface;
			}
		}
		
		public PossibleNodeType toPossibleNodeType() {
			
			switch (this)
			{
				case FiberDistributionFrame:
					return PossibleNodeType.FIBER_DISTRIBUTION_FRAME;
				case CopperDistributionFrame:
					return PossibleNodeType.COPPER_DISTRIBUTION_FRAME;
				case MTAN:
					return PossibleNodeType.MultiTechnologyAccess;
				case OpticalSplitter:
					return PossibleNodeType.Optical_Splitter;
				case ONT:
					return PossibleNodeType.ONT;
				case MDU:
					return PossibleNodeType.MDU;
				
				default:
					break;
			}
			
			return null;
		}
	}
	
	public enum OspJumperingSide {
		Front,BACK;
	}
	
}