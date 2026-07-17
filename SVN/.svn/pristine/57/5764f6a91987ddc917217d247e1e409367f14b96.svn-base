package com.nettom.ace.ucmdb.domain.model.mpls;


public class MplsTypes {
	
	public enum CosBitRateNomination {
		
		CBR(1), RTVBR(2), NRTVBR(3), UBR(4), UNKNOWN(-1);
		private int value;
		
		CosBitRateNomination(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static CosBitRateNomination fromInt(int value) {
			switch (value)
			{
				case 1:
					return CBR;
				case 2:
					return RTVBR;
				case 3:
					return NRTVBR;
				case 4:
					return UBR;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case CBR:
					return "CBR";
				case RTVBR:
					return "rtVBR";
				case NRTVBR:
					return "nrtVBR";
				case UBR:
					return "UBR";
				default:
					return "UNKNOWN";
			}
		}
	}
	
	public enum CosDiffServNomination {
		CS7(1), EF(2), AF11(3), AF12(4), BE(5), UNKNOWN(-1);
		private int value;
		
		CosDiffServNomination(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static CosDiffServNomination fromInt(int value) {
			switch (value)
			{
				case 1:
					return CS7;
				case 2:
					return EF;
				case 3:
					return AF11;
				case 4:
					return AF12;
				case 5:
					return BE;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case CS7:
					return "CS7";
				case EF:
					return "EF";
				case AF11:
					return "AF11";
				case AF12:
					return "AF12";
				case BE:
					return "BE";
				default:
					return "UNKNOWN";
			}
		}
	}
	
	public enum CosAALNomination {
		AAL1(1), AAL2(2), AAL3(3), AAL4(4), AAL5(5), UNKNOWN(-1);
		private int value;
		
		CosAALNomination(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static CosAALNomination fromInt(int value) {
			switch (value)
			{
				case 1:
					return AAL1;
				case 2:
					return AAL2;
				case 3:
					return AAL3;
				case 4:
					return AAL4;
				case 5:
					return AAL5;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case AAL1:
					return "AAL1";
				case AAL2:
					return "AAL2";
				case AAL3:
					return "AAL3";
				case AAL4:
					return "AAL4";
				case AAL5:
					return "AAL5";
				default:
					return "UNKNOWN";
			}
		}
	}
	
	public enum LogicalProtocolsAndMechanismsTypes {
		PW(1), LSP(2), Ethernet(3), VLAN(4), MLPPP(5), IMA(6), UNKNOWN(-1);
		
		private int value;
		
		LogicalProtocolsAndMechanismsTypes(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static LogicalProtocolsAndMechanismsTypes fromInt(int value) {
			switch (value)
			{
				case 1:
					return PW;
				case 2:
					return LSP;
				case 3:
					return Ethernet;
				case 4:
					return VLAN;
				case 5:
					return MLPPP;
				case 6:
					return IMA;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case PW:
					return "PW";
				case LSP:
					return "LSP";
				case Ethernet:
					return "Ethernet";
				case VLAN:
					return "VLAN";
				case MLPPP:
					return "MLPPP";
				case IMA:
					return "IMA";
				default:
					return "UNKNOWN";
			}
		}
	}
	
	public enum TransmissionArchitecture {
		ALL_OVER_MPLS(1), VOICE_OVER_LEGACY(2), ALL_OVER_LEGACY(3), NONVOICE_OVER_ETHERNET(4), UNKNOWN(-1);
		private int value;
		
		TransmissionArchitecture(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static TransmissionArchitecture fromInt(int value) {
			switch (value)
			{
				case 1:
					return ALL_OVER_MPLS;
				case 2:
					return VOICE_OVER_LEGACY;
				case 3:
					return ALL_OVER_LEGACY;
				case 4:
					return NONVOICE_OVER_ETHERNET;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case ALL_OVER_MPLS:
					return "all_over_MPLS";
				case VOICE_OVER_LEGACY:
					return "voice_over_legacy";
				case ALL_OVER_LEGACY:
					return "all_over_legacy";
				case NONVOICE_OVER_ETHERNET:
					return "nonvoice_over_ethernet";
			default:
				break;
			}
			return "UNKNOWN";
		}
		
		public String userFreindlyExpression() {
			switch (this)
			{
				case ALL_OVER_MPLS:
					return "All traffic over MPLS";
				case VOICE_OVER_LEGACY:
					return "Traffics over native mode TDM-ATM-Ethernet";
				case ALL_OVER_LEGACY:
					return "All traffic over Legacy";
				case NONVOICE_OVER_ETHERNET:
					return "In ATM-Ethernet NodeBs, Ethernet is not emulated through MPLS";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum MultiplexingMode {
		RULE_BASED(1), MULTIPLEXING_PER_COS(2), UNKNOWN(-1);
		private int value;
		
		MultiplexingMode(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static MultiplexingMode fromInt(int value) {
			switch (value)
			{
				case 1:
					return RULE_BASED;
				case 2:
					return MULTIPLEXING_PER_COS;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case RULE_BASED:
					return "rule_based";
				case MULTIPLEXING_PER_COS:
					return "multiplexing_per_cos";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum CloudTechnology {
		L3VPN(1), L2VPLS(2), L2VPWS(3), UNKNOWN(-1);
		private int value;
		
		CloudTechnology(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static CloudTechnology fromInt(int value) {
			switch (value)
			{
				case 1:
					return L3VPN;
				case 2:
					return L2VPLS;
				case 3:
					return L2VPWS;
				default:
					return UNKNOWN;
			}
		}
		
		public static CloudTechnology demandValueOf(String value) {
			if(value.compareTo(L3VPN.toString()) == 0)
				return L3VPN;
			else if(value.compareTo(L2VPLS.toString()) == 0)
				return L2VPLS;
			else if(value.compareTo(L2VPWS.toString()) == 0)
				return L2VPWS;
			else
				return UNKNOWN;
		}
		
		public static CloudTechnology fromString(String value) {
			
			if(L3VPN.toString().equals(value)){
				return L3VPN;
			}
			else if(L2VPLS.toString().equals(value)){
				return L2VPLS;
			}
			else if(L2VPWS.toString().equals(value)){
				return L2VPWS;
			}
			else{
				return UNKNOWN;
			}
			
		}
		
		public String toString() {
			switch (this)
			{
				case L3VPN:
					return "L3-VPN";
				case L2VPLS:
					return "L2-VPLS";
				case L2VPWS:
					return "L2-VPWS";
				case UNKNOWN:
					return "UNKNOWN";
			}
			return "UNKNOWN";
		}

		public static CloudTechnology[] defaultValues() {
	        return new CloudTechnology[] { L3VPN, L2VPLS, L2VPWS};
        }
		
		public static CloudTechnology[] l3Vpns() {
	        return new CloudTechnology[] { L3VPN };
        }
		
		public static CloudTechnology[] l2Vpns() {
	        return new CloudTechnology[] { L2VPLS, L2VPWS};
        }
	}
	
	public enum UserDemandsTrafficTypes {
		CONTROL(1), REALTIME(2), PRIORITY(3), INTERACTIVE(4), BESTEFFORT(5), BTS_TRAFFIC(6), UNKNOWN(-1);
		private int value;
		
		UserDemandsTrafficTypes(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static UserDemandsTrafficTypes fromInt(int value) {
			switch (value)
			{
				case 1:
					return CONTROL;
				case 2:
					return REALTIME;
				case 3:
					return PRIORITY;
				case 4:
					return INTERACTIVE;
				case 5:
					return BESTEFFORT;
				case 6:
					return BTS_TRAFFIC;
				default:
					return UNKNOWN;
			}
		}
		
		public static UserDemandsTrafficTypes demandValueOf(String value) {
			if(value.compareTo(CONTROL.toString()) == 0)
				return CONTROL;
			else if(value.compareTo(REALTIME.toString()) == 0)
				return REALTIME;
			else if(value.compareTo(PRIORITY.toString()) == 0)
				return PRIORITY;
			else if(value.compareTo(INTERACTIVE.toString()) == 0)
				return INTERACTIVE;
			else if(value.compareTo(BESTEFFORT.toString()) == 0)
				return BESTEFFORT;
			else if(value.compareTo(BTS_TRAFFIC.toString()) == 0)
				return BTS_TRAFFIC;
			else
				return UNKNOWN;
		}
		
		public boolean isNonDedicated(){
			if(this == PRIORITY || this == INTERACTIVE || this == BESTEFFORT)
				return true;
			return false;
		}
		public String shortName() {
			switch (this)
			{
				case CONTROL:
					return "CTRL";
				case REALTIME:
					return "RT";
				case PRIORITY:
					return "PR";
				case INTERACTIVE:
					return "Int";
				case BESTEFFORT:
					return "BE";
				case BTS_TRAFFIC:
					return "Bts TRAFFIC";
				default:
					return "UNKNOWN";
			}
		}
		
		public int lspExpBit() {
			switch (this)
			{
				case CONTROL:
					return 7;
				case REALTIME:
					return 6;
				case PRIORITY:
					return 5;
				case INTERACTIVE:
					return 4;
				case BESTEFFORT:
					return 0;
				default:
					return -1;
			}
		}
		
		public int vlanPBit() {
			switch (this)
			{
				case CONTROL:
					return 7;
				case REALTIME:
					return 6;
				case PRIORITY:
					return 5;
				case INTERACTIVE:
					return 4;
				case BESTEFFORT:
					return 0;
				default:
					return -1;
			}
		}
		
		public CosBitRateNomination bitRateCorrespondent() {
			switch (this)
			{
				case CONTROL:
					return CosBitRateNomination.CBR;
				case REALTIME:
					return CosBitRateNomination.CBR;
				case PRIORITY:
					return CosBitRateNomination.RTVBR;
				case INTERACTIVE:
					return CosBitRateNomination.NRTVBR;
				case BESTEFFORT:
					return CosBitRateNomination.UBR;
				default:
					return CosBitRateNomination.UNKNOWN;
			}
		}
		
		public CosDiffServNomination diffServCorrespondent() {
			switch (this)
			{
				case CONTROL:
					return CosDiffServNomination.CS7;
				case REALTIME:
					return CosDiffServNomination.EF;
				case PRIORITY:
					return CosDiffServNomination.AF11;
				case INTERACTIVE:
					return CosDiffServNomination.AF12;
				case BESTEFFORT:
					return CosDiffServNomination.BE;
				default:
					return CosDiffServNomination.UNKNOWN;
			}
		}
		
		public CosAALNomination aalCorrespondent() {
			switch (this)
			{
				case CONTROL:
					return CosAALNomination.AAL1;
				case REALTIME:
					return CosAALNomination.AAL1;
				case PRIORITY:
					return CosAALNomination.AAL2;
				case INTERACTIVE:
					return CosAALNomination.AAL3;
				case BESTEFFORT:
					return CosAALNomination.AAL5;
				default:
					return CosAALNomination.UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case CONTROL:
					return "Control";
				case REALTIME:
					return "RealTime";
				case PRIORITY:
					return "Priority";
				case INTERACTIVE:
					return "Interactive";
				case BESTEFFORT:
					return "BestEffort";
				case BTS_TRAFFIC:
					return "BTSTraffic";
				default:
					return "UNKNOWN";
			}
		}
		
		public String getDescriptionForBts() {
			
			switch (this)
			{
				case BTS_TRAFFIC:
					return "TDM";
					
				case REALTIME:
					return "Ethernet";
					
				default:
					return "";
			}
		}
	}
	
	public enum SupportedProtocols {
		
		LSP_AWARE(1), PW_AWARE(2), VLANTAGGING(3), VLANQINQTAGGING(4), RSVP(5), L3VPN(6), IPPROPOSAL(7), MANAGEMENTINTERFACE2(8), IPVRF(9), IPROUTINGTABLE(10), ACCESSLIST(11), IPPREFIXLIST(12), ROUTEMAP(13),NEID(14),
		STATICROUTINGPROTOCOL(15), OSPFROUTINGPROTOCOL(16), ISISROUTINGPROTOCOL(17), XPIC(18), TUNNEL(19), PortChannel(20), MPLS(21), UNKNOWN(-1);
		
		private int value;
		
		SupportedProtocols(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static SupportedProtocols fromInt(int value) {
			switch (value)
			{
				case 1:
					return LSP_AWARE;
				case 2:
					return PW_AWARE;
				case 3:
					return VLANTAGGING;
				case 4:
					return VLANQINQTAGGING;
				case 5:
					return RSVP;
				case 6:
					return L3VPN;
				case 7:
					return IPPROPOSAL;
				case 8:
					return MANAGEMENTINTERFACE2;
				case 9:
					return IPVRF;
				case 10:
					return IPROUTINGTABLE;
				case 11:
					return ACCESSLIST;
				case 12:
					return IPPREFIXLIST;
				case 13:
					return ROUTEMAP;
				case 14:
					return NEID;
				case 15:
					return STATICROUTINGPROTOCOL;
				case 16:
					return OSPFROUTINGPROTOCOL;
				case 17:
					return ISISROUTINGPROTOCOL;
				case 18:
					return XPIC;
				case 19:
					return TUNNEL;
				case 20:
					return PortChannel;
				case 21:
					return MPLS;
						
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case LSP_AWARE:
					return "LSP_AWARE";
				case PW_AWARE:
					return "PS_AWARE";
				case VLANTAGGING:
					return "VLANTAGGING";
				case VLANQINQTAGGING:
					return "VLANQINQTAGGING";
				case RSVP:
					return "RSVP";
				case L3VPN:
					return "L3VPN";
				case IPPROPOSAL:
					return "IP_Proposal";
				case MANAGEMENTINTERFACE2:
					return "Management_Interface2";
				case IPVRF:
					return "IPVRF";
				case IPROUTINGTABLE:
					return "IPROUTINGTABLE";
				case ACCESSLIST:
					return "ACCESS_LIST";
				case IPPREFIXLIST:
					return "IP_PREFIX";
				case ROUTEMAP:
					return "ROUTE_MAP";
				case STATICROUTINGPROTOCOL:
					return "STATIC_ROUTING_PROTOCOL";
				case OSPFROUTINGPROTOCOL:
					return "OSPF_ROUTING_PROTOCOL";
				case ISISROUTINGPROTOCOL:
					return "ISIS_ROUTING_PROTOCOL";
				case XPIC:
					return "XPIC";
				case TUNNEL:
					return "Tunnel";
				case PortChannel:
					return "Port_Channel";
				case MPLS:
					return "MPLS";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
public enum PortChannelMode {
		
		desirable(0), active(1), passive(2), on(3), UNKNOWN(-1);

		private int value;
		
		PortChannelMode(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}

		public static PortChannelMode fromInt(int value) {
			switch (value)
			{

				case 0:
					return desirable;
				case 1:
					return active;
				case 2:
					return passive;
				case 3:
					return on;
				default:
					return UNKNOWN;
			}

		}
		
		public String toString() {
			switch (this)
			{
				case desirable:
					return "desirable";
				case active:
					return "active";
				case passive:
					return "passive";
				case on:
					return "on";
				default:
					return "UNKNOWN";
			}
		}

	}
	public enum IpAction {
		PERMIT(1), DENY(2), UNKNOWN(-1);
		private int value;
		
		IpAction(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static IpAction fromInt(int value) {
			switch (value)
			{
				case 1:
					return PERMIT;
				case 2:
					return DENY;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case PERMIT:
					return "permit";
				case DENY:
					return "deny";
			default:
				break;
			}
			return "unknown";
		}
	}
	
	// comparison tools
	public enum ComparisonTool {
		EQUAL(1), GREATER(2), LESS(3), NOTEQUAL(4), BETWEEN(5), UNKNOWN(-1);
		private int value;
		
		ComparisonTool(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static ComparisonTool fromInt(int value) {
			switch (value)
			{
				case 1:
					return EQUAL;
				case 2:
					return GREATER;
				case 3:
					return LESS;
				case 4:
					return NOTEQUAL;
				case 5:
					return BETWEEN;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case EQUAL:
					return "EQUAL";
				case GREATER:
					return "GREATER";
				case LESS:
					return "LESS";
				case NOTEQUAL:
					return "NOTEQUAL";
				case BETWEEN:
					return "BETWEEN";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum LspTriggerPolicy {
		
		ALL, HOST, DEFAULT, PREFIX_LIST, BGP, NONE;
		
		public static LspTriggerPolicy get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (LspTriggerPolicy lsp : values())
				{
					if(lsp.toString().equalsIgnoreCase(strValue))
						return lsp;
				}
				return null;
			}
		}
	}
	
	public enum MplsLspTriggerPolicy {
		
		ALL, HOST, PREFIX_LIST, NONE;
		
		@Override
		public String toString() {
			
			switch (this)
			{
				case PREFIX_LIST:
					return "IP-PREFIX";
				default:
					break;
			}
			return super.toString();
		}
		
		public static MplsLspTriggerPolicy get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (MplsLspTriggerPolicy lsp : values())
				{
					if(lsp.toString().equalsIgnoreCase(strValue))
						return lsp;
				}
				return null;
			}
		}
	}
	
	public enum TunnelMode {
		Uniform, PIPE, SHORT_PIPE;
		
		public static TunnelMode get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (TunnelMode mode : values())
				{
					if(mode.toString().equalsIgnoreCase(strValue))
						return mode;
				}
				return null;
			}
		}
	}
	
	public enum LdpGracefulRestart {
		Enable, Disable;
		
		public static LdpGracefulRestart get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (LdpGracefulRestart ldp : values())
				{
					if(ldp.toString().equalsIgnoreCase(strValue))
						return ldp;
				}
				return null;
			}
		}
	}
	
	public enum BfdSessions {
		HOST, FEC_LIST;
		
		public static BfdSessions get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (BfdSessions ldp : values())
				{
					if(ldp.toString().equalsIgnoreCase(strValue))
						return ldp;
				}
				return null;
			}
		}
		
		@Override
		public String toString() {
			
		    switch (this)
            {
				case HOST:
					return "Host";
					
				case FEC_LIST:
					return "fec-list";
				default:
					return "Unknown";
			}
		}
	}
	
	public enum MplsTeMetricType {
		
		IGP, TE, NONE;
		
		public static MplsTeMetricType get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (MplsTeMetricType ldp : values())
				{
					if(ldp.toString().equalsIgnoreCase(strValue))
						return ldp;
				}
				return null;
			}
		}
	}
	
	public enum Md5PasswordType {
		
		Cipher, Plain;
		
		public static Md5PasswordType get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (Md5PasswordType ldp : values())
				{
					if(ldp.toString().equalsIgnoreCase(strValue))
						return ldp;
				}
				return null;
			}
		}
	}
	
	public enum ConnectionType {
		
		Strict, Loose;
		
		public static ConnectionType get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (ConnectionType ldp : values())
				{
					if(ldp.toString().equalsIgnoreCase(strValue))
						return ldp;
				}
				return null;
			}
		}
	}
	
	public enum AuthenticationType {
		
		Cipher, Plain, Keychain;
		
		public static AuthenticationType get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (AuthenticationType ldp : values())
				{
					if(ldp.toString().equalsIgnoreCase(strValue))
						return ldp;
				}
				return null;
			}
		}
	}
	
	public enum MplsTeIgpMetric {
		
		Absolute, Relative;
		
		public static MplsTeIgpMetric get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (MplsTeIgpMetric ldp : values())
				{
					if(ldp.toString().equalsIgnoreCase(strValue))
						return ldp;
				}
				return null;
			}
		}
	}
	
	public enum MplsPathMetricType {
		
		IGP, TE;
		
		public static MplsPathMetricType get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (MplsPathMetricType ldp : values())
				{
					if(ldp.toString().equalsIgnoreCase(strValue))
						return ldp;
				}
				return null;
			}
		}
	}
	
	public enum MplsSignalingProtocol {
		
		CR_STATIC, RSVP_TE, STATIC_SIGNALING_PROTOCOL;
		
		public static MplsSignalingProtocol get(String strValue) {
			
			try
			{
				return valueOf(strValue);
			}
			catch(Exception e)
			{
				for (MplsSignalingProtocol ldp : values())
				{
					if(ldp.toString().equalsIgnoreCase(strValue))
						return ldp;
				}
				return null;
			}
		}
		
		@Override
		public String toString() {
			
			switch (this)
            {
				case CR_STATIC:
					return "cr-static";
					
				case RSVP_TE:
					return "rsvp-te";
					
				case STATIC_SIGNALING_PROTOCOL:
					return "static";
				
				default:
					break;
			}
		    return super.toString();
		}
	}
}
