package com.nettom.ace.ucmdb.domain.model;

import static java.util.EnumSet.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.MTATypeCategory;
import com.nettom.ace.ucmdb.domain.model.dwdm.CopperDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.FiberDistributionCategoryType;
import com.nettom.ace.ucmdb.domain.model.dwdm.OspConnectionElement.OspConnectionNodeType;
import com.nettom.ace.ucmdb.domain.model.network.ElementAdditionalInfo.ElementType;
import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.treenode.IconNode.NODES;
 /**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 * 
 * @author habdine
 */
public class UserTypes implements Serializable {
	
	/** serialVersionUID */
	private static final long serialVersionUID = 1L;
	
	public enum NodeBTransmissionTechnology {
		
		ATM(1), ATM_Ethernet(2), Ethernet(3);
		
		@SuppressWarnings("unused")
		private int value;
		
		// the identifierMethod
		NodeBTransmissionTechnology(int value) {
			this.value = value;
		}
		
		// the valueOfMethod
		public static NodeBTransmissionTechnology fromInt(int value) {
			switch (value)
			{
				case 1:
					return ATM;
				case 2:
					return ATM_Ethernet;
				default:
					return Ethernet;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case ATM:
					return "ATM";
				case ATM_Ethernet:
					return "ATM_Ethernet";
				case Ethernet:
					return "Ethernet";
			}
			return "ATM_Ethernet";
		}
		
	}
	
	public enum ENodeBTransmissionTechnology {
		
		Ethernet(1);
		
		@SuppressWarnings("unused")
		private int value;
		
		// the identifierMethod
		ENodeBTransmissionTechnology(int value) {
			this.value = value;
		}
		
		// the valueOfMethod
		public static ENodeBTransmissionTechnology fromInt(int value) {
			switch (value)
			{
				case 1:
					return Ethernet;
				default:
					return Ethernet;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case Ethernet:
					return "Ethernet";
			}
			return "Ethernet";
		}
		
	}
	
	public enum TransmissionTechnology {
		
		PDH(1), SDH(2), HYBRID(3), ETHERNET(4), DWDM(5), CWDM(6), FC(7), FICON(8), SAN(9), VIDEO(10), OTN(11), GPON(12), xDSL(13), UNKNOWN(-1);
		
		private int value;
		
		TransmissionTechnology(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static TransmissionTechnology fromInt(int value) {
			switch (value)
			{
				case 1:
					return PDH;
				case 2:
					return SDH;
				case 3:
					return HYBRID;
				case 4:
					return ETHERNET;
				case 5:
					return DWDM;
				case 6:
					return CWDM;
				case 7:
					return FC;
				case 8:
					return FICON;
				case 9:
					return SAN;
				case 10:
					return VIDEO;
				case 11:
					return OTN;
				case 12:
					return GPON;
				default:
					return UNKNOWN;
			}
		}
		
		public static TransmissionTechnology getTransmissionTechnology(String value) {
			
			if(TransmissionTechnology.PDH.toString().equalsIgnoreCase(value))
				return PDH;
			else if(TransmissionTechnology.SDH.toString().equalsIgnoreCase(value))
				return SDH;
			else if(TransmissionTechnology.HYBRID.toString().equalsIgnoreCase(value))
				return HYBRID;
			else if(TransmissionTechnology.ETHERNET.toString().equalsIgnoreCase(value))
				return ETHERNET;
			else if(TransmissionTechnology.DWDM.toString().equalsIgnoreCase(value))
				return DWDM;
			else if(TransmissionTechnology.CWDM.toString().equalsIgnoreCase(value))
				return CWDM;
			else if(TransmissionTechnology.FC.toString().equalsIgnoreCase(value))
				return FC;
			else if(TransmissionTechnology.FICON.toString().equalsIgnoreCase(value))
				return FICON;
			else if(TransmissionTechnology.SAN.toString().equalsIgnoreCase(value))
				return SAN;
			else if(TransmissionTechnology.VIDEO.toString().equalsIgnoreCase(value))
				return VIDEO;
			else if(TransmissionTechnology.OTN.toString().equalsIgnoreCase(value))
				return OTN;
			else if(TransmissionTechnology.GPON.toString().equalsIgnoreCase(value))
				return GPON;
			else if(TransmissionTechnology.xDSL.toString().equalsIgnoreCase(value))
				return xDSL;
			return UNKNOWN;
		}
		
		public String toString() {
			switch (this)
			{
				case PDH:
					return "PDH";
				case SDH:
					return "SDH";
				case HYBRID:
					return "HYBRID";
				case ETHERNET:
					return "ETHERNET";
				case DWDM:
					return "DWDM";
				case CWDM:
					return "CWDM";
				case FC:
					return "FC";
				case FICON:
					return "FICON";
				case SAN:
					return "SAN";
				case VIDEO:
					return "VIDEO";
				case OTN:
					return "OTN";
				case GPON:
					return "GPON";
				case xDSL:
					return "xDSL";
			default:
				break;
					
			}
			return "UNKNOWN";
		}
		
		public Boolean hasEthernetRole() {
			
			if(this == FICON || this == ETHERNET || this == FC || this == VIDEO || this == SAN || this == GPON || this == xDSL)
				return true;
			
			return false;
		}

		public static TransmissionTechnology getEnum(String value) {
			
			try
			{
				return TransmissionTechnology.valueOf(value);
			}
			catch(Exception e)
			{
				for (TransmissionTechnology technology : TransmissionTechnology.values())
					if(technology.toString().equalsIgnoreCase(value))
						return technology;
			}
			return null;
		}
	}
	
	public enum TransmissionMode {
		
		E1(1), E2(2), E3(3), E4(4), STM1(5), STM2(6), STM4(7), STM8(8), STM12(9), STM16(10), STM32(11), STM64(12), FETH(13), GETH(14), STM256(15), ETHERNET(16), ETHERNET_E1(17), TENGETH(18), IF(19), FC100(
		        20), FC200(21), FC400(22), FC800(23), FC1200(24), FICON(25), FICONEXPRESS(26), FICON4G(27), FICON8G(28), ESCON(29), HD_SDI(30), DVB_ASI(31), SDI(32), FDDI(33), _3G_SDI(34), ODU0(35), ODU1(
		        36), ODU2(37), ODU2e(38), ODU3(39), ODU3e2(40), ODU4(41), GPON(42), _10GPON(43), NGPON(44), XGPON(45), FortyGETH(46), HundredGETH(47), UNKNOWN(-1);
		
		private int value;
		
		TransmissionMode(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static TransmissionMode fromInt(int value) {
			switch (value)
			{
				case 1:
					return E1;
				case 2:
					return E2;
				case 3:
					return E3;
				case 4:
					return E4;
				case 5:
					return STM1;
				case 6:
					return STM2;
				case 7:
					return STM4;
				case 8:
					return STM8;
				case 9:
					return STM12;
				case 10:
					return STM16;
				case 11:
					return STM32;
				case 12:
					return STM64;
				case 13:
					return FETH;
				case 14:
					return GETH;
				case 15:
					return STM256;
				case 16:
					return ETHERNET;
				case 17:
					return ETHERNET_E1;
				case 18:
					return TENGETH;
				case 19:
					return IF;
				case 20:
					return FC100;
				case 21:
					return FC200;
				case 22:
					return FC400;
				case 23:
					return FC800;
				case 24:
					return FC1200;
				case 25:
					return FICON;
				case 26:
					return FICONEXPRESS;
				case 27:
					return FICON4G;
				case 28:
					return FICON8G;
				case 29:
					return ESCON;
				case 30:
					return HD_SDI;
				case 31:
					return DVB_ASI;
				case 32:
					return SDI;
				case 33:
					return FDDI;
				case 34:
					return _3G_SDI;
				case 35:
					return ODU0;
				case 36:
					return ODU1;
				case 37:
					return ODU2;
				case 38:
					return ODU2e;
				case 39:
					return ODU3;
				case 40:
					return ODU3e2;
				case 41:
					return ODU4;
				case 42:
					return GPON;
				case 43:
					return _10GPON;
				case 44:
					return NGPON;
				case 45:
					return XGPON;
				case 46:
					return FortyGETH;
				case 47:
					return HundredGETH;

				default:
					return UNKNOWN;
			}
		}
		
		/**
		 * @return list of values replacing UNKNOWN by null
		 */
		public static TransmissionMode[] getValues() {
			TransmissionMode[] values = new TransmissionMode[] { null, TransmissionMode.E1, TransmissionMode.E2, TransmissionMode.E3, TransmissionMode.E4, TransmissionMode.STM1,
			        TransmissionMode.STM2, TransmissionMode.STM4, TransmissionMode.STM8, TransmissionMode.STM12, TransmissionMode.STM16, TransmissionMode.STM32, TransmissionMode.STM64,
			        TransmissionMode.FETH, TransmissionMode.GETH, TransmissionMode.TENGETH, TransmissionMode.FortyGETH, TransmissionMode.HundredGETH, TransmissionMode.FC100, TransmissionMode.FC200, TransmissionMode.FC400, TransmissionMode.FC800, TransmissionMode.FC1200,
			        TransmissionMode.FICON, TransmissionMode.FICONEXPRESS, TransmissionMode.FICON4G, TransmissionMode.FICON8G, TransmissionMode.ESCON, TransmissionMode.HD_SDI,
			        TransmissionMode.DVB_ASI, TransmissionMode.SDI, TransmissionMode.DVB_ASI, TransmissionMode.SDI, TransmissionMode.FDDI, TransmissionMode._3G_SDI, TransmissionMode.ODU0,
			        TransmissionMode.ODU1, TransmissionMode.ODU2, TransmissionMode.ODU2e, TransmissionMode.ODU3, TransmissionMode.ODU3e2, TransmissionMode.ODU4, 
			        TransmissionMode.GPON, TransmissionMode._10GPON, TransmissionMode.NGPON, TransmissionMode.XGPON};
			return values;
		}
		
		public static TransmissionMode[] getATMTransmissionMode() {
			TransmissionMode[] atmTransmissionMode = new TransmissionMode[] { TransmissionMode.E1, TransmissionMode.E2, TransmissionMode.E3, TransmissionMode.E4, TransmissionMode.STM1,
			        TransmissionMode.STM2, TransmissionMode.STM4, TransmissionMode.STM8, TransmissionMode.STM12, TransmissionMode.STM16, TransmissionMode.STM32, TransmissionMode.STM64 };
			return atmTransmissionMode;
		}
		
		public static TransmissionMode[] getEthernetTransmissionMode() {
			TransmissionMode[] ethTransmissionMode = new TransmissionMode[] { TransmissionMode.FETH, TransmissionMode.GETH, TransmissionMode.TENGETH, TransmissionMode.FortyGETH, TransmissionMode.HundredGETH };
			return ethTransmissionMode;
		}
		
		public boolean isEthernetTransmissionMode()
		{		
			if(this == TransmissionMode.ETHERNET || this == TransmissionMode.FETH || this == TransmissionMode.TENGETH || this == TransmissionMode.FortyGETH || this == TransmissionMode.HundredGETH || isFC() || isGPON())
				return true;
			return false;
		}
		
		public static TransmissionMode[] getATM_EthTransmssionMode() {
			TransmissionMode[] ATM_EthList = new TransmissionMode[getATMTransmissionMode().length + getEthernetTransmissionMode().length];
			for (int i = 0; i < ATM_EthList.length; i++)
			{
				if(i < getATMTransmissionMode().length)
				{
					ATM_EthList[i] = getATMTransmissionMode()[i];
				}
				else
				{
					ATM_EthList[i] = getEthernetTransmissionMode()[i - getATMTransmissionMode().length];
				}
			}
			return ATM_EthList;
		}
		
		public String toString() {
			switch (this)
			{
				case E1:
					return "E1";
				case E2:
					return "E2";
				case E3:
					return "E3";
				case E4:
					return "E4";
				case STM1:
					return "STM1";
				case STM2:
					return "STM2";
				case STM4:
					return "STM4";
				case STM8:
					return "STM8";
				case STM12:
					return "STM12";
				case STM16:
					return "STM16";
				case STM32:
					return "STM32";
				case STM64:
					return "STM64";
				case STM256:
					return "STM256";
				case FETH:
					return "FETH";
				case GETH:
					return "GETH";
				case ETHERNET:
					return "ETHERNET";
				case ETHERNET_E1:
					return "ETHERNET + E1";
				case TENGETH:
					return "TENGETH";
				case IF:
					return "IF";
				case FC100:
					return "FC100";
				case FC200:
					return "FC200";
				case FC400:
					return "FC400";
				case FC800:
					return "FC800";
				case FC1200:
					return "FC1200";
				case FICON:
					return "FICON";
				case FICONEXPRESS:
					return "FICON EXPRESS";
				case FICON4G:
					return "FICON4G";
				case FICON8G:
					return "FICON8G";
				case ESCON:
					return "ESCON";
				case HD_SDI:
					return "HD-SDI";
				case DVB_ASI:
					return "DVB-ASI";
				case SDI:
					return "SDI";
				case FDDI:
					return "FDDI";
				case _3G_SDI:
					return "3G-SDI";
				case ODU0:
					return "ODU0";
				case ODU1:
					return "ODU1";
				case ODU2:
					return "ODU2";
				case ODU2e:
					return "ODU2e";
				case ODU3:
					return "ODU3";
				case ODU3e2:
					return "ODU3e2";
				case ODU4:
					return "ODU4";
				case GPON:
					return "GPON";
				case _10GPON:
					return "10GPON";
				case NGPON:
					return "NGPON";
				case XGPON:
					return "XGPON";
				case FortyGETH:
					return "FortyGETH";
				case HundredGETH:
					return "HundredGETH";
			default:
				break;
			}
			return "UNKNOWN";
		}
		
		public static CircuitTransMode getCircuitTransMode(TransmissionMode transMode) {
			if(transMode.equals(STM1))
				return CircuitTransMode.VC4;
			if(transMode.equals(E3))
				return CircuitTransMode.VC3;
			if(transMode.equals(E1))
				return CircuitTransMode.VC12;
			return null;
		}
		
		public static CircuitTransMode getCcCircuitTransMode(TransmissionMode transmissionMode1, TransmissionMode transmissionMode2) {
			if(transmissionMode1 == null || transmissionMode2 == null || "".equals(transmissionMode1) || "".equals(transmissionMode2))
				return null;
			if(!transmissionMode1.equals(transmissionMode2))
			{
				// return the lowest between tm1 and tm2 (E1<E3<STM1)
				if(transmissionMode1.equals(CircuitTransMode.VC4))
					return TransmissionMode.getCircuitTransMode(transmissionMode2);
				else if(transmissionMode2.equals(CircuitTransMode.VC4))
					return TransmissionMode.getCircuitTransMode(transmissionMode1);
				else if(transmissionMode1.equals(CircuitTransMode.VC3))
					return TransmissionMode.getCircuitTransMode(transmissionMode2);
				else if(transmissionMode2.equals(CircuitTransMode.VC3))
					return TransmissionMode.getCircuitTransMode(transmissionMode1);
				else if(transmissionMode1.equals(CircuitTransMode.VC12))
					return TransmissionMode.getCircuitTransMode(transmissionMode2);
				else if(transmissionMode2.equals(CircuitTransMode.VC12))
					return TransmissionMode.getCircuitTransMode(transmissionMode1);
			}
			return TransmissionMode.getCircuitTransMode(transmissionMode1);
		}
		
		public long getE1Number() {
			
			switch (this)
			{
				case E1:
					return 1;
				case E2:
					return 4;
				case E3:
					return 16;
				case E4:
					return 64;
				case STM1:
					return 63;
				case STM4:
					return 4 * 63;
				case STM16:
					return 16 * 63;
				case STM64:
					return 64 * 63;
				case STM256:
					return 256 * 63;
				default:
					return 0;
			}
		}
		
		public Boolean isFC() {
			if(this == FC100 || this == FC200 || this == FC400 || this == FC800 || this == FC1200)
				return true;
			else
				return false;
		}
		
		public boolean isGPON() {
			if(this == GPON || this == _10GPON || this == NGPON || this == XGPON)
				return true;
			else
				return false;
		}
		
		public Boolean isFicon() {
			
			if(this == FICON || this == FICON4G || this == FICON8G || this == FICONEXPRESS)
				return true;
			
			return false;
		}
		
		public Boolean hasEthernetRole() {
			
			if(this == ETHERNET || this == FETH || this == GETH || this == TENGETH || this == FortyGETH || this == HundredGETH || this == ETHERNET_E1 || isFC() || isFicon() || this == ESCON || this == HD_SDI || this == FDDI || this == _3G_SDI
			        || this == ODU0 || this == ODU1 || this == ODU2 || this == ODU2e || this == ODU3 || this == ODU3e2 || this == ODU4 || isGPON())
				return true;
			
			return false;
		}
		
		public Double getGponDownCapacity()
		{
			if(this == GPON)
				return 2.5;
			if(this == _10GPON)
				return 10d;
			if(this == NGPON)
				return 40d;
			else
				return null;
		}
		
		public Double getGponUpCapacity()
		{
			if(this == GPON)
				return 1.25;
			if(this == _10GPON)
				return 2.5;
			if(this == NGPON)
				return 10d;
			else
				return null;
		}

		public static TransmissionMode getEnum(String value) {
			
			try
			{
				return TransmissionMode.valueOf(value);
			}
			catch(Exception e)
			{
				for (TransmissionMode mode : TransmissionMode.values())
					if(mode.toString().equalsIgnoreCase(value))
						return mode;
			}
			return null;
		}
	}
	
	public enum LinkType {
		
		MW(1), Electrical(2), FiberOptic(3), UNKNOWN(-1);
		
		private int value;
		
		LinkType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static LinkType fromInt(int value) {
			switch (value)
			{
				case 1:
					return MW;
				case 2:
					return Electrical;
				case 3:
					return FiberOptic;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case MW:
					return "MW";
				case Electrical:
					return "Electrical";
				case FiberOptic:
					return "FiberOptic";
			default:
				break;
			}
			return "UNKNOWN";
		}

		public static LinkType getEnum(String value) {
			
			try
			{
				return LinkType.valueOf(value);
			}
			catch(Exception e)
			{
				for (LinkType medium : LinkType.values())
					if(medium.toString().equalsIgnoreCase(value))
						return medium;
			}
			return null;
		}
	}
	
	public enum TransportMode {
		
		ATM(1), ETH(2), MLPPP(3), SDH_ETH(4), UNKNOWN(-1);
		
		private int value;
		
		TransportMode(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static TransportMode fromInt(int value) {
			switch (value)
			{
				case 1:
					return ATM;
				case 2:
					return ETH;
				case 3:
					return MLPPP;
				case 4:
					return SDH_ETH;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case ATM:
					return "ATM";
				case ETH:
					return "ETH";
				case MLPPP:
					return "MLPPP";
				case SDH_ETH:
					return "SDH ETH";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum TrafficType {
		
		E1(1), PW(2), PW_IMA(3), PW_ETH(4), ETH(5), ETH_PORT(6), MLPPP(7), VC12(8), SDH_ETH(9), INTERNAL_ETH_PORT(10), INTERNAL_SDH_ETH(11), INTERNAL_VLAN(12), UNKNOWN(-1);
		
		private int value;
		
		TrafficType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static TrafficType fromInt(int value) {
			switch (value)
			{
				case 1:
					return E1;
				case 2:
					return PW;
				case 3:
					return PW_IMA;
				case 4:
					return PW_ETH;
				case 5:
					return ETH;
				case 6:
					return ETH_PORT;
				case 7:
					return MLPPP;
				case 8:
					return VC12;
				case 9:
					return SDH_ETH;
				case 10:
					return INTERNAL_ETH_PORT;
				case 11:
					return INTERNAL_SDH_ETH;
				case 12:
					return INTERNAL_VLAN;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case E1:
					return "E1";
				case PW:
					return "PW";
				case ETH:
					return "ETH";
				case PW_IMA:
					return "PW IMA";
				case PW_ETH:
					return "PW ETH";
				case MLPPP:
					return "MLPPP";
				case VC12:
					return "VC12";
				case ETH_PORT:
					return "ETH PORT";
				case SDH_ETH:
					return "SDH PORT";
				case INTERNAL_ETH_PORT:
					return "INTER ETH PORT";
				case INTERNAL_SDH_ETH:
					return "INTER SDH ETH";
				case INTERNAL_VLAN:
					return "INTER VLAN";
			default:
				break;
			}
			return "UNKNOWN";
		}
		
		public boolean isEthernet() {
			return(this.equals(PW_ETH) || this.equals(ETH) || this.equals(ETH_PORT) || this.equals(SDH_ETH) || this.equals(INTERNAL_SDH_ETH) || this.equals(INTERNAL_ETH_PORT));
		}
	}
	
	public enum TrafficNode {
		
		BTS(1), NodeB(2), DXX(3), ATM_SWITCH(4), ROUTER(5), BSC(6), MFS(7), RNC(8), SYNC_TRAFFIC(9), MISC_TRAFFIC(10), ETHERNETSWITCH(11), Circuit_Traffic(12), ENODEB(13), MME(14), SGW(15), Circuit(16),GNODEB(17), UNKNOWN(
		        -1);
		
		private int value;
		
		TrafficNode(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static TrafficNode fromInt(int value) {
			switch (value)
			{
				case 1:
					return BTS;
				case 2:
					return NodeB;
				case 3:
					return DXX;
				case 4:
					return ATM_SWITCH;
				case 5:
					return ROUTER;
				case 6:
					return BSC;
				case 7:
					return MFS;
				case 8:
					return RNC;
				case 9:
					return SYNC_TRAFFIC;
				case 10:
					return MISC_TRAFFIC;
				case 11:
					return ETHERNETSWITCH;
				case 12:
					return Circuit_Traffic;
				case 13:
					return ENODEB;
				case 14:
					return MME;
				case 15:
					return SGW;
				case 16:
					return Circuit;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case BTS:
					return "BTS";
				case NodeB:
					return "NodeB";
				case DXX:
					return "DXX";
				case ATM_SWITCH:
					return "ATM_SWITCH";
				case ROUTER:
					return "ROUTER";
				case BSC:
					return "BSC";
				case MFS:
					return "MFS";
				case RNC:
					return "RNC";
				case MISC_TRAFFIC:
					return "MISC_TRAFFIC";
				case SYNC_TRAFFIC:
					return "SYNC_TRAFFIC";
				case ETHERNETSWITCH:
					return "ETHERNET_SWITCH";
				case Circuit_Traffic:
					return "Circuit_Traffic";
				case ENODEB:
					return "ENODEB";
				case MME:
					return "MME";
				case SGW:
					return "SGW";
				case Circuit:
					return "Circuit";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum TrLinkUpgradeRequirement {
		
		HW(1), SW(2), UNKNOWN(-1);
		
		private int value;
		
		TrLinkUpgradeRequirement(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static TrLinkUpgradeRequirement fromInt(int value) {
			switch (value)
			{
				case 1:
					return HW;
				case 2:
					return SW;
					
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case HW:
					return "Hardware Upgrade";
				case SW:
					return "Software Upgrade";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum BscTrafficType {
		
		AtermuxCS(1), AtermuxPS(2), UNKNOWN(-1);
		
		private int value;
		
		BscTrafficType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static BscTrafficType fromInt(int value) {
			switch (value)
			{
				case 1:
					return AtermuxCS;
				case 2:
					return AtermuxPS;
					
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case AtermuxCS:
					return "AtermuxCS";
				case AtermuxPS:
					return "AtermuxPS";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum RncTrafficType {
		
		IuCS(1), IuPS(2), UNKNOWN(-1);
		
		private int value;
		
		RncTrafficType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static RncTrafficType fromInt(int value) {
			switch (value)
			{
				case 1:
					return IuCS;
				case 2:
					return IuPS;
					
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case IuCS:
					return "IuCS";
				case IuPS:
					return "IuPS";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum NodeFoCapability {
		
		HasFoCapability(1), UNKNOWN(-1);
		
		private int value;
		
		NodeFoCapability(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static NodeFoCapability fromInt(int value) {
			switch (value)
			{
				case 1:
					return HasFoCapability;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case HasFoCapability:
					return "HasFoCapability";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum OpticalChannelUsed {
		
		nm_04(1), nm_08(2), nm_16(3), UNKNOWN(-1);
		
		private int value;
		
		OpticalChannelUsed(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static OpticalChannelUsed fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return nm_04;
				case 2:
					return nm_08;
				case 3:
					return nm_16;
				default:
					return UNKNOWN;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case nm_04:
					return "nm_04";
				case nm_08:
					return "nm_08";
				case nm_16:
					return "nm_16";
			default:
				break;
			}
			
			return "UNKNOWN";
		}
	}
	
	public enum OpticalBandUsed {
		
		BandC(1), BandL(2), UNKNOWN(-1);
		
		private int value;
		
		OpticalBandUsed(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static OpticalBandUsed fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return BandC;
				case 2:
					return BandL;
				default:
					return UNKNOWN;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case BandC:
					return "BandC";
				case BandL:
					return "BandL";
			default:
				break;
			}
			
			return "UNKNOWN";
		}
	}
	
	public enum VCMapping {
		
		VC12(1), VC3(2), VC4(3), UNKNOWN(-1);
		
		private int value;
		
		VCMapping(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static VCMapping fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return VC12;
				case 2:
					return VC3;
				case 3:
					return VC4;
				default:
					return UNKNOWN;
					
			}
		}
		
		public static VCMapping valueOfVcMapping(String vcM) {
			
			if(null == vcM)
				return UNKNOWN;
			
			for (VCMapping vcMapping : VCMapping.values())
			{
				if(vcMapping.toString().equalsIgnoreCase(vcM))
				{
					return vcMapping;
				}
			}
			
			return UNKNOWN;
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case VC12:
					return "VC12";
				case VC3:
					return "VC3";
				case VC4:
					return "VC4";
			default:
				break;
			}
			
			return "UNKNOWN";
		}
	}
	
	public enum FOConduitType {
		
		NONE(1), Conduit(2), Duct(3), Conduit_And_Inner_Ducts(4), UNKNOWN(-1);
		
		private int value;
		
		FOConduitType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static FOConduitType fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return NONE;
				case 2:
					return Conduit;
				case 3:
					return Duct;
				case 4:
					return Conduit_And_Inner_Ducts;
				default:
					return UNKNOWN;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case NONE:
					return "NONE";
				case Conduit:
					return "Conduit";
				case Duct:
					return "Duct";
				case Conduit_And_Inner_Ducts:
					return "Conduit_And_Inner_Ducts";
			default:
				break;
			}
			
			return "UNKNOWN";
		}
	}
	
	public enum FOInstallationType {
		
		UnderGround_Buried_Duct(1), Aerial(2), Direct_Buried(3), SubMarine(4), UNKNOWN(-1);
		
		private int value;
		
		FOInstallationType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static FOInstallationType fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return UnderGround_Buried_Duct;
				case 2:
					return Aerial;
				case 3:
					return Direct_Buried;
				case 4:
					return SubMarine;
				default:
					return UNKNOWN;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case UnderGround_Buried_Duct:
					return "UnderGround_Buried_Duct";
				case Aerial:
					return "Aerial";
				case Direct_Buried:
					return "Direct_Buried";
				case SubMarine:
					return "SubMarine";
			default:
				break;
			}
			
			return "UNKNOWN";
		}
	}
	
	public enum OpticalConnectorStandard {
		E_2000(1), EC(2), F_3000(3), FC(4), LC(5), SC(6);
		
		private int value;
		
		OpticalConnectorStandard(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static OpticalConnectorStandard fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return E_2000;
				case 2:
					return EC;
				case 3:
					return F_3000;
				case 4:
					return FC;
				case 5:
					return LC;
				case 6:
					return SC;
				default:
					return E_2000;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case E_2000:
					return "E-2000 (Standard IEC 61754-15)";
				case EC:
					return "EC (Standard IEC 61754-8)";
				case F_3000:
					return "F-3000 (Standard IEC 61754-20)";
				case FC:
					return "FC (Standard IEC 61754-13)";
				case LC:
					return "LC (Standard IEC 61754-20)";
				case SC:
					return "SC (Standard IEC 61754-4)";
			}
			
			return "E-2000 (Standard IEC 61754-15)";
		}
	}
	
	public enum SubrackType {
		
		MainSubrack(0), ExtensionSubrack(1), UNDEFINED(-1);
		
		private int value;
		
		SubrackType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static SubrackType fromInt(int value) {
			switch (value)
			{
				case 0:
					return MainSubrack;
				case 1:
					return ExtensionSubrack;
				default:
					return UNDEFINED;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case MainSubrack:
					return "Main Subrack";
				case ExtensionSubrack:
					return "Extension Subrack";
				case UNDEFINED:
					return "UNDEFINED";
			}
			return "UNDEFINED";
		}
	}
	
	public enum NodeB2RncOptStrategy {
		
		MinimizeSoftHandover(0), MaximizeAvailability(1), UNDEFINED(-1);
		
		private int value;
		
		NodeB2RncOptStrategy(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static NodeB2RncOptStrategy fromInt(int value) {
			switch (value)
			{
				case 0:
					return MinimizeSoftHandover;
				case 1:
					return MaximizeAvailability;
				default:
					return UNDEFINED;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case MinimizeSoftHandover:
					return "Minimize Soft Handover";
				case MaximizeAvailability:
					return "Maximize Availability";
				case UNDEFINED:
					return "UNDEFINED";
			}
			return "UNDEFINED";
		}
	}
	
	public enum SimulationScheduleStatus {
		
		NEW(0), DONE(1), RUNNING(2), INTERRUPTED(3);
		
		private int value;
		
		SimulationScheduleStatus(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static SimulationScheduleStatus fromInt(int value) {
			switch (value)
			{
				case 0:
					return NEW;
				case 1:
					return DONE;
				case 2:
					return RUNNING;
				case 3:
					return INTERRUPTED;
			}
			return null;
		}
		
		public String toString() {
			switch (this)
			{
				case NEW:
					return "New";
				case DONE:
					return "Done";
				case RUNNING:
					return "Running";
				case INTERRUPTED:
					return "Interrupted";
			}
			return null;
		}
	}
	
	public enum RingType {
		ADM_RING, WDM_RING, SMART_RING, ROUTER_RING, IDU_RING
	};
	
	public enum PossibleIsisLevel {
		
		NONE(0), L1(1), L2(2), L1L2(3),EMPTY(4);
		
		private int value;
		
		PossibleIsisLevel(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static PossibleIsisLevel fromInt(int value) {
			switch (value)
			{
				case 0:
					return NONE;
				case 1:
					return L1;
				case 2:
					return L2;
				case 3:
					return L1L2;
				default:
					return EMPTY;
			}
		}
		
		public static PossibleIsisLevel fromString(String value) {
			
			if(value.equals("NONE"))
				return NONE;
			else if(value.equals("L1"))
				return L1;
			else if(value.equals("L2"))
				return L2;
			else if(value.equals("L1L2"))
				return L1L2;
			else 
				return EMPTY;
			
		}
		
		public String toString() {
			switch (this)
			{
				case NONE:
					return "NONE";
				case L1:
					return "Level-1";
				case L2:
					return "Level-2";
				case L1L2:
					return "Level-1-2";
			default:
				break;
			}
			return "";
		}
		
		public static Vector<PossibleIsisLevel> getPossibleIsisLevels()
		{
			Vector<PossibleIsisLevel> levels = new Vector<UserTypes.PossibleIsisLevel>();
			levels.add(L1);
			levels.add(L2);
			levels.add(L1L2);
			return levels;
		}
	}
	
	public enum IsisLevelIntoLevel {
		
		L1IntoL2(1), L2IntoL1(2), Empty(3);
		
		private int value;
		
		IsisLevelIntoLevel(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static IsisLevelIntoLevel fromInt(int value) {
			switch (value)
			{
				case 0:
					return L1IntoL2;
				case 1:
					return L2IntoL1;
				default:
					return Empty;
			}
		}
		
		public static IsisLevelIntoLevel fromString(String value) {
			
			if(value.equals("Level-1_into_Level-2"))
				return L2IntoL1;
			else if(value.equals("Level-2_into_Level-1"))
				return L2IntoL1;
			else return Empty;
			
		}
		
		public String toString() {
			switch (this)
			{
				case L1IntoL2:
					return "Level-1_into_Level-2";
				case L2IntoL1:
					return "Level-2_into_Level-1";
			default:
				break;
			}
			return "";
		}
		
		public static Vector<IsisLevelIntoLevel> getIsisLevelIntoLevels()
		{
			Vector<IsisLevelIntoLevel> levels = new Vector<IsisLevelIntoLevel>();
			levels.add(Empty);
			levels.add(L1IntoL2);
			levels.add(L2IntoL1);
			return levels;
		}
	}
	
	public enum InterfaceState {
		
		UP(1), DOWN(2), DOWNDISABLED(3), DOWNNOTCONNECTED(4), DOWNMONITORING(5), DOWNERRDISABLED(6), DOWNFAULTY(7);
		
		private int value;
		
		InterfaceState(int value) {
			this.value = value;
		}

        public static java.util.Set<InterfaceState> downStates() {
            return of(
                InterfaceState.DOWN,
                InterfaceState.DOWNDISABLED,
                InterfaceState.DOWNERRDISABLED,
                InterfaceState.DOWNFAULTY,
                InterfaceState.DOWNMONITORING,
                InterfaceState.DOWNNOTCONNECTED
            );
        }

        // the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static InterfaceState fromInt(int value) {
			switch (value)
			{
				case 1:
					return UP;
				case 2:
					return DOWN;
				case 3:
					return DOWNDISABLED;
				case 4:
					return DOWNNOTCONNECTED;
				case 5:
					return DOWNMONITORING;
				case 6:
					return DOWNERRDISABLED;
				case 7:
					return DOWNFAULTY;
				default:
					return UP;
			}
		}
		
		public static InterfaceState fromString(String value) {
			if("UP".equalsIgnoreCase(value))
				return UP;
			else if("DOWN".equalsIgnoreCase(value))
				return DOWN;
			else if("DOWN (DISABLED)".equalsIgnoreCase(value))
				return DOWNDISABLED;
			else if("DOWN (NOTCONNECT)".equalsIgnoreCase(value))
				return DOWNNOTCONNECTED;
			else if("DOWN (MONITORING)".equalsIgnoreCase(value))
				return DOWNMONITORING;
			else if("DOWN (ERR-DISABLED)".equalsIgnoreCase(value))
				return DOWNERRDISABLED;
			else if("DOWN (FAULTY)".equalsIgnoreCase(value))
				return DOWNFAULTY;
			else
				return UP;
		}
		
		public String toString() {
			switch (this)
			{
				case UP:
					return "UP";
				case DOWN:
					return "DOWN";
				case DOWNDISABLED:
					return "DOWN (DISABLED)";
				case DOWNNOTCONNECTED:
					return "DOWN (NOTCONNECT)";
				case DOWNMONITORING:
					return "DOWN (MONITORING)";
				case DOWNERRDISABLED:
					return "DOWN (ERR-DISABLED)";
				case DOWNFAULTY:
					return "DOWN (FAULTY)";
			}
			return "";
		}
		
		public InterfaceState negate() {
			
			switch (this)
			{
				case UP:
					return DOWN;
				case DOWN:
					return UP;
			default:
				break;
			}
			return null;
		}
	}
	
	public enum TransmissionDirection {
		
		In(1), OUT(2), INOUT(3), UNKNOWN(-1);
		
		private int value;
		
		TransmissionDirection(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static TransmissionDirection fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return In;
				case 2:
					return OUT;
				case 3:
					return INOUT;
				default:
					return UNKNOWN;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case In:
					return "In";
				case OUT:
					return "OUT";
				case INOUT:
					return "INOUT";
			default:
				break;
			}
			
			return "UNKNOWN";
		}
	}
	
	public enum ServiceModelType {
		
		DC_2STM1_4FE_8E1(1), AC_2STM1_4FE_8E1(2), DC_2STM1_8E1(3), AC_2STM1_8E1(4), DC_1STM1_8E1_4FE(5), AC_1STM1_8E1_4FE(6), DC_1STM1_8E1(7), AC_1STM1_8E1(8);
		
		private int value;
		
		ServiceModelType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static ServiceModelType fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return DC_2STM1_4FE_8E1;
				case 2:
					return AC_2STM1_4FE_8E1;
				case 3:
					return DC_2STM1_8E1;
				case 4:
					return AC_2STM1_8E1;
				case 5:
					return DC_1STM1_8E1_4FE;
				case 6:
					return AC_1STM1_8E1_4FE;
				case 7:
					return DC_1STM1_8E1;
				case 8:
					return AC_1STM1_8E1;
				default:
					return null;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case DC_2STM1_4FE_8E1:
					return "2xSTM-1 + 4xFE + 8xE1(DC power supply)";
				case AC_2STM1_4FE_8E1:
					return "2xSTM-1 + 4xFE + 8xE1(AC power supply)";
				case DC_2STM1_8E1:
					return "2xSTM-1 + 8xE1(DC power supply)";
				case AC_2STM1_8E1:
					return "2xSTM-1 + 8xE1(AC power supply)";
				case DC_1STM1_8E1_4FE:
					return "1xSTM-1 + 8xE1 + 4xFE(DC power supply)";
				case AC_1STM1_8E1_4FE:
					return "1xSTM-1 + 8xE1 + 4xFE(AC power supply)";
				case DC_1STM1_8E1:
					return "1xSTM-1 + 8xE1(DC power supply)";
				case AC_1STM1_8E1:
					return "1xSTM-1 + 8xE1(AC power supply)";
			}
			
			return null;
		}
	}
	
	public enum AdmHardwareConfiguration {
		
		OTM(1), WDM(2), OLA(3), OTMAndWDM(4), OTMAndOLA(5), WDMAndOLA(6), OTMAndWDMAndOLA(7), UNKNOWN(-1);
		
		private int value;
		
		AdmHardwareConfiguration(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static AdmHardwareConfiguration fromInt(int value) {
			switch (value)
			{
				case 1:
					return OTM;
				case 2:
					return WDM;
				case 3:
					return OLA;
				case 4:
					return OTMAndWDM;
				case 5:
					return OTMAndOLA;
				case 6:
					return WDMAndOLA;
				case 7:
					return OTMAndWDMAndOLA;
					
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case OTM:
					return "OTM";
				case WDM:
					return "WDM";
				case OLA:
					return "OLA";
				case OTMAndWDM:
					return "OTM And WDM";
				case OTMAndOLA:
					return "OTM And OLA";
				case WDMAndOLA:
					return "WDM And OLA";
				case OTMAndWDMAndOLA:
					return "Multi-Service(OTM And WDM And OLA)";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum ServiceType {
		
		typeI(1), typeII(2);
		
		private int value;
		
		ServiceType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static ServiceType fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return typeI;
				case 2:
					return typeII;
				default:
					return null;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case typeI:
					return "Type I";
				case typeII:
					return "Type II";
			}
			
			return null;
		}
	}
	
	public enum RoutingNodes {
		ROUTER(1);
		private int value;
		
		RoutingNodes(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static RoutingNodes fromInt(int value) {
			
			switch (value)
			{
				case 1:
					return ROUTER;
				default:
					return null;
			}
		}
		
		public String toString() {
			
			switch (this)
			{
				case ROUTER:
					return "Router";
			}
			
			return null;
		}
	}
	
	public enum PossibleNodeType {
		BTS(1), BSC(2), MSC(3), DDF(4), DXX(5), NodeB(6), eNodeB(7), SGW(8), RNC(9), SGSN(10), GGSN(11), ATMSwitch(12), MFS(13), TRAU(14), Router(15), EthernetSwitch(16), ADM(17), SmartExtension(18), SyncTraffic(
		        19), SyncTrafficDest(20), MiscTraffic(21), MiscTrafficDest(22), ODF(23), DDF_GSM(24), GSM_GGSN(25), GSM_MSC(26), Hybrid_MSC(27), Hybrid_SGSN(28), Hybrid_GGSN(29), DDF_UMTS(30), UMTS_GGSN(
		        31), UMTS_MSC(32), UMTS_SGSN(33), GSM_SGSN(34), IDU(35), RsvpTraffic(36), RsvpTrafficDestination(37), Site(38), CircuitTraffic(39), CircuitTrafficDestination(40), trlink(41), trlink_mw(
		        42), trlink_dwdm(43), WDM(44), physical_conf(45), MSS(46), MGW(47), Circuit(48), RanBs(49), BATTERY(50), GENERATOR(51), Optical_Splitter(52), MDU(53), ONT(54), MultiTechnologyAccess(
		        55), MDF(56), OspPathway(57), FoCable(58), CopperCable(59), SpliceModule(60), SpliceTray(61), MASK(62), Group(63), Operator(64), MME(65), SRanController(66), COREELEMENT(67), GSM_CELL(68), LTE_CELL(69), internal_link(70), INVENTORYNEIGHBOR(71), TAC(72),Trau_Board(73),NECONNECTION(74),AntennaSupport(75),Role2G(76),Role3G(77),Role4G(78),Role2GController(79),Role3GController(80), RadioAntenna(81), ThreeGCell(82),
		        PcuCard(83),Repeater(84),Combiner(85),Splitter(86),TMA(87),TMB(88), Feeder(89), Jumper(90), TRX(91), ThreeGCarrier(92), CELL(93),RanLogicalInterface(94), Region(95), GSM_LAC(96), GSM_RAC(97), SAC(98), UMTS_LAC(99), UMTS_RAC(100),Zone(101), AntennaArm(102), HLR(103), CGP(104), IPCLK(105), Tunnel(106), PASSIVENODE(107),
				PlannedNode(108),PlannedSiteTacticalNode(109),PlannedLinkTacticalNode(110),PlannedSiteStrategicNode(111),PlannedLinkStrategicNode(112),LOS(113),AntennaSideArm(114),MWANTENNA(115), Cabinet(116), Shelf(117), Board(118), Transceiver(119), PassiveCategory(120), HSS(121), PGW(122),VPN(123),PHYSICAL_PORT(123), Location(124), Cloud(125), XDSL_SPLITTER(127),XDSL_BOX(128),COAX_CABLE(129),FIBER_DISTRIBUTION_FRAME(130),COPPER_DISTRIBUTION_FRAME(131),NodeInterface(132),LogicalInterface(133), Unknown(126),
				
				WDM_TYPE(134), BTS_TYPE(135),BSC_TYPE(136),ENODEB_TYPE(137), RNC_TYPE(138),IDU_TYPE(139),ADM_TYPE(140),ATMSWITCH_TYPE(141),SMARTEXTENSION_TYPE(142),ETHERNETSWITCH_TYPE(143),ROUTER_TYPE(144),MSC_TYPE(145),MGW_TYPE(146),MSS_TYPE(147),SGSN_TYPE(148),GGSN_TYPE(149),SRANBS_TYPE(150),MDU_TYPE(151),ONT_TYPE(152),OPTICAL_SPLITTER_TYPE(153),MULTITECHNOLOGYACCESS_TYPE(154),
				MME_TYPE(155),SGW_TYPE(156),SRAN_CONTROLLOR_TYPE(157),COREELEMENT_TYPE(158),IPCLK_TYPE(159),HLR_TYPE(160),MFS_TYPE(161),DXX_TYPE(162),HSS_TYPE(163),PGW_TYPE(164),XDSL_SPLITTER_TYPE(165),XDSL_BOX_TYPE(166), NODEB_TYPE(167)
				,Cabinet_Type(168),Shelf_Type(169),Cartridge_Type(170),Board_Type(171),Transceiver_Type(172),Fiber_Distribution_Frame_Type(173),Copper_Distribution_Frame_Type(174),FO_Cable_Type(175),Copper_Cable_Type(176),Splice_Module_Type(177),DDF_Cabinet_Type(178),Coax_Cable_Type(179),Mask_Type(180),NonLeased_Line_Link_Type(181),Leased_Line_Catalogue(182)
				,Internal_Link_Type(183),HandHole_Type(184),Man_Hole_Type(185),Pole_Type(186),Street_Cabinet_Type(187),Custom_Demarcation_Type(188),MARKER(189),CONFIGURED_RING(190)
				,DRA(191),STP(192),MRS(193),PCRF(194),ATS(195),SOFTSWITCH(196),UPORTAL(197),SE(198),SBS(199),MPI(200),PassiveCatalog(201), Exchange(202),gNodeB(203), NR_CELL(204), Role5G(205),gNodeBType(206);
				 
		private int value;
		
		PossibleNodeType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		public static PossibleNodeType toCatalog(PossibleNodeType type){
			if(type==null)
				return null;
			
			switch (type) {
			case ADM:
				return ADM_TYPE;
			case ATMSwitch:
				return ATMSWITCH_TYPE;
			case Board:
				return Board_Type;
			case BSC:
				return BSC_TYPE;
			case BTS:
				return BTS_TYPE;
			case Cabinet:
				return Cabinet_Type;
			case COAX_CABLE:
				return Coax_Cable_Type;
			case COREELEMENT:
				return COREELEMENT_TYPE;
			case CopperCable:
				return Copper_Cable_Type;
			case COPPER_DISTRIBUTION_FRAME:
				return Copper_Distribution_Frame_Type;
			case DDF:
				return DDF_Cabinet_Type;
			case DXX:
				return DXX_TYPE;
			case eNodeB:
				return ENODEB_TYPE;
			case EthernetSwitch:
				return ETHERNETSWITCH_TYPE;
			case FoCable:
				return FO_Cable_Type;
		
			case FIBER_DISTRIBUTION_FRAME:
				return Fiber_Distribution_Frame_Type;
			case GGSN:
				return GGSN_TYPE;
			case HSS:
				return HSS_TYPE;
			case HLR:
				return HLR_TYPE;
			case IDU:
				return IDU_TYPE;
			case IPCLK:
				return IPCLK_TYPE;
			case internal_link:
				return Internal_Link_Type;
			case MASK:
				return Mask_Type;	
			case MDU:
				return MDU_TYPE;
			case MFS:
				return MFS_TYPE;
			case MGW:
				return MGW_TYPE;
			case MSC:
				return MSC_TYPE;
			case MME:
				return MME_TYPE;
			case MSS:
				return MSS_TYPE;
			case MultiTechnologyAccess:
				return MULTITECHNOLOGYACCESS_TYPE;
			case NodeB:
				return NODEB_TYPE;
			case ONT:
				return ONT_TYPE;
			case Optical_Splitter:
				return OPTICAL_SPLITTER_TYPE;
			case RNC:
				return RNC_TYPE;
			case Router:
				return ROUTER_TYPE;
			case RanBs:
				return SRANBS_TYPE;
			case Shelf:
				return Shelf_Type;
			case SGSN:
				return SGSN_TYPE;
			case SmartExtension:
				return SMARTEXTENSION_TYPE;
			case SGW:
				return SGW_TYPE;
			case PGW:
				return PGW_TYPE;
			case SRanController:
				return SRAN_CONTROLLOR_TYPE;	
			case WDM:
				return WDM_TYPE;
			case XDSL_BOX:
				return XDSL_BOX_TYPE;
			case XDSL_SPLITTER:
				return XDSL_SPLITTER_TYPE;
			case PassiveCategory:
				return PassiveCatalog;
			case PASSIVENODE:
				return PASSIVENODE;
			case Exchange:
				return Exchange;
			case gNodeB:
				return gNodeBType;
			default:
				break;
			}			
			return null;			
		}
		public static String getNptConstantValueOfType(PossibleNodeType type){
			if(type==null)
				return null;
			
			switch (type) {
			case ADM:
				return NptConstants.ADM;
			case ADM_TYPE:
				return NptConstants.ADM_TYPE;
			case AntennaArm:
				return NptConstants.ANTENNA_ARM;
			case AntennaSideArm:
				return NptConstants.ANTENNA_SIDE_ARM;
			case AntennaSupport:
				return NptConstants.ANTENNA_SUPPORT;
			case ATMSwitch:
				return NptConstants.ATM;
			case ATMSWITCH_TYPE:
				return NptConstants.ATM_SWITCH_TYPE;
			case BATTERY:
				return NptConstants.BATTERY;
			case Board:
				return NptConstants.BOARD;
			case Board_Type:
				return NptConstants.BOARD_TYPE;
			case BSC:
				return NptConstants.BSC;
			case BSC_TYPE:
				return NptConstants.BSC_TYPE;
			case BTS:
				return NptConstants.BTS;
			case BTS_TYPE:
				return NptConstants.BTS_TYPE;
			case Cabinet:
				return NptConstants.CABINET;
			case Cabinet_Type:
				return NptConstants.CABINET_TYPE;
			case CELL:
				return NptConstants.CELL;
			case COAX_CABLE:
				return NptConstants.COAX_CABLE;
			case Coax_Cable_Type:
				return NptConstants.COAX_CABLE_TYPE;
			case COREELEMENT:
				return NptConstants.CORE_ELEMENT;
			case COREELEMENT_TYPE:
				return NptConstants.CORE_ELEMENT_TYPE;
			case CopperCable:
				return NptConstants.COPPERCABLE;
			case Copper_Cable_Type:
				return NptConstants.COPPER_CABLE_TYPE;
			case Circuit:
				return NptConstants.Circuit;
			case CircuitTraffic:
				return NptConstants.Circuit_Traffic;
			case CircuitTrafficDestination:
				return NptConstants.Circuit_TrafficDestination;
			case CGP:
				return NptConstants.CGP;
			case CONFIGURED_RING:
				return NptConstants.CONFIGURED_RING;
			case Combiner:
				return NptConstants.COMBINER;
			case Cartridge_Type:
				return NptConstants.CARTRIDGE_TYPE;
			case COPPER_DISTRIBUTION_FRAME:
				return NptConstants.COPPER_DISTRIBUTION_FRAME;
			case Copper_Distribution_Frame_Type:
				return NptConstants.COPPER_DISTRIBUTION_FRAME_TYPE;
			case DDF:
				return NptConstants.DDF;
			case DDF_Cabinet_Type:
				return NptConstants.DFD_CABINET_TYPE;
			case DXX:
				return NptConstants.DXX;
			case DXX_TYPE:
				return NptConstants.DXX_TYPE;
			case eNodeB:
				return NptConstants.ENODEB;
			case ENODEB_TYPE:
				return NptConstants.ENodeB_TYPE;
			case EthernetSwitch:
				return NptConstants.ETHERNETSWITCH;
			case ETHERNETSWITCH_TYPE:
				return NptConstants.ETHERNETSWITCH_TYPE;
			case FoCable:
				return NptConstants.FOCABLE;
			case FO_Cable_Type:
				return NptConstants.FO_CABLE_TYPE;
			case Feeder:
				return NptConstants.FEEDER;
			case FIBER_DISTRIBUTION_FRAME:
				return NptConstants.FIBER_DISTRIBUTION_FRAME;
			case Fiber_Distribution_Frame_Type:
				return NptConstants.FIBER_DISTRIBUTION_FRAME_TYPE;
			case GGSN:
				return NptConstants.GGSN;
			case GGSN_TYPE:
				return NptConstants.GGSN_TYPE;
			case GENERATOR:
				return NptConstants.GENERATOR;
			case GSM_CELL:
				return NptConstants.GSM_CELL;
			case GSM_LAC:
				return NptConstants.GSM_LAC;
			case GSM_RAC:
				return NptConstants.GSM_RAC;
			case HSS:
				return NptConstants.HSS;
			case HSS_TYPE:
				return NptConstants.HSS_Type;
			case HLR:
				return NptConstants.HLR;
			case HLR_TYPE:
				return NptConstants.HLR_Type;
			case HandHole_Type:
				return NptConstants.HAND_HOLE_TYPE;
			case IDU:
				return NptConstants.IDU;
			case IDU_TYPE:
				return NptConstants.IDU_TYPE;
			case IPCLK:
				return NptConstants.IPCLK;
			case IPCLK_TYPE:
				return NptConstants.IPCLK_Type;
			case internal_link:
				return NptConstants.Internal_Link;
			case Internal_Link_Type:
				return NptConstants.INTERNAL_LINK_TYPE;
			case Jumper:
				return NptConstants.JUMPER;
			case LTE_CELL:
				return NptConstants.LTE_CELL;
			case LOS:
				return NptConstants.LOS_LINK;
			case Leased_Line_Catalogue:
				return NptConstants.LEASED_LINE_CATALOG;
			case Man_Hole_Type:
				return NptConstants.MAN_HOLE_TYPE;
			case MASK:
				return NptConstants.MASK;
			case Mask_Type:
				return NptConstants.MASK_TYPE;	
			case MDF:
				return NptConstants.MDF;
			case MDU:
				return NptConstants.MDU;
			case MDU_TYPE:
				return NptConstants.MDU_Type;
			case MFS:
				return NptConstants.MFS;
			case MFS_TYPE:
				return NptConstants.MFS_TYPE;
			case MGW:
				return NptConstants.MGW;
			case MGW_TYPE:
				return NptConstants.MGW_Type;
			case MiscTraffic:
				return 	NptConstants.Misc_Traffic;
			case MiscTrafficDest:
				return NptConstants.Misc_TrafficDestination;
			case MSC:
				return NptConstants.MSC;
			case MSC_TYPE:
				return NptConstants.MSC_TYPE;
			case MME:
				return NptConstants.MME;
			case MME_TYPE:
				return NptConstants.MME_Type;
			case MSS:
				return NptConstants.MSS;
			case MSS_TYPE:
				return NptConstants.MSS_Type;
			case MultiTechnologyAccess:
				return NptConstants.MULTI_TECHNOLOGY_ACCESS;
			case MULTITECHNOLOGYACCESS_TYPE:
				return NptConstants.MultiTechnologyAccess_Type;
			case NECONNECTION:
				return NptConstants.NE_CONNECTION;
			case NodeB:
				return NptConstants.NODEB;
			case NODEB_TYPE:
				return NptConstants.NodeB_TYPE;
			case NonLeased_Line_Link_Type:
				return NptConstants.NON_LEASED_LINE_LINK_TYPE;
			case ODF:
				return NptConstants.ODF;
			case ONT:
				return NptConstants.ONT;
			case Optical_Splitter:
				return NptConstants.OPTICAL_SPLITTER;
			case OPTICAL_SPLITTER_TYPE:
				return NptConstants.OPTICAL_SPLITTER_Type;
			case RNC:
				return NptConstants.RNC;
			case RNC_TYPE:
				return NptConstants.RNC_TYPE;
			case Router:
				return NptConstants.ROUTER;
			case ROUTER_TYPE:
				return NptConstants.ROUTER_TYPE;
			case RanBs:
				return NptConstants.RAN_BS;
			case SAC:
				return NptConstants.SAC;
			case Shelf:
				return NptConstants.SHELF;
			case Shelf_Type:
				return NptConstants.SHELF_TYPE;
			case SRANBS_TYPE:
				return NptConstants.RAN_BS_TYPE;
			case SGSN:
				return NptConstants.SGSN;
			case SGSN_TYPE:
				return NptConstants.SGSN_TYPE;
			case SmartExtension:
				return NptConstants.Smart_Extension;
			case SMARTEXTENSION_TYPE:
				return NptConstants.SMART_EXTENSION_TYPE;
			case SGW:
				return NptConstants.SGW;
			case SGW_TYPE:
				return NptConstants.SGW_Type;
			case PGW:
				return NptConstants.PGW;
			case PGW_TYPE:
				return NptConstants.PGW_Type;
			case SRanController:
				return NptConstants.SRANCONTROLLER;	
			case SRAN_CONTROLLOR_TYPE:
				return NptConstants.SRAN_Controllor_Type;
			case SyncTraffic:
				return NptConstants.Sync_Traffic;
			case SyncTrafficDest:
				return NptConstants.Sync_TrafficDestination;
			case Site:
				return NptConstants.SITE;
			case Tunnel:
				return NptConstants.Tunnel;
			case TAC:
				return NptConstants.TAC;
			case TRAU:
				return NptConstants.TRAU;
			case Trau_Board:
				return NptConstants.TRAUBOARD;
			case trlink:
				return NptConstants.TRANSMISSION_LINK;
			case WDM:
				return NptConstants.WDM;
			case WDM_TYPE:
				return NptConstants.WDM_TYPE;
			case Unknown:
				return NptConstants.UNKNOWN_NETYPE;
			case XDSL_BOX:
				return NptConstants.XDSL_BOX;
			case XDSL_BOX_TYPE:
				return NptConstants.XDSL_BOX_TYPE;
			case XDSL_SPLITTER:
				return NptConstants.XDSL_SPLITTER;
			case XDSL_SPLITTER_TYPE:
				return NptConstants.XDSL_SPLITTER_TYPE;
			case Zone:
				return NptConstants.ZONE;
			case ThreeGCell:
				return NptConstants.Threeg_CELL;
			case TRX:
				return NptConstants.TRX;
			case ThreeGCarrier:
				return NptConstants.THREEG_CARRIER;
			case Exchange:
				return NptConstants.EXCHANGE;
			default:
				break;
			}			
			return null;			
		}
		
		// the valueOfMethod
		public static PossibleNodeType fromInt(int value) {
			for(PossibleNodeType t :PossibleNodeType.values()){
				if(t.toInt() == value)
					return t;
			}
			return null;
		}
		
		public static PossibleNodeType valueOf(NODES node) {
			
			switch (node)
			{
				case BTS:
					return BTS;
				case NodeB:
					return NodeB;
				case eNodeB:
					return eNodeB;
				case RNC:
					return RNC;
				case BSC:
					return BSC;
				case EthernetSwitch:
					return EthernetSwitch;
				case ADM:
					return ADM;
				case ATMSwitch:
					return ATMSwitch;
				case IDU:
					return IDU;
				case ODF:
					return ODF;
				case TrLink:
					return trlink;
				case CopperCable:
					return CopperCable;
				case ROUTER:
					return Router;
				case ItMiscTraffic:
					return MiscTraffic;
				case ItMiscDestination:
					return MiscTrafficDest;
				case RAN_BS:
					return RanBs;
				case Battery:
					return BATTERY;
				case Generator:
					return GENERATOR;
					
				case OspPathway:
					return OspPathway;
					
				case FOCable:
					return FoCable;
					
				case DFD:
					return DDF;
				case DFD_GSM:
					return DDF_GSM;
					
				case MultiTechnologyAccess:
					return MultiTechnologyAccess;
				case Optical_Splitter:
					return Optical_Splitter;
				case WDM:
					return WDM;
				case MDU:
					return MDU;
				case ONT:
					return ONT;
				case MDF:
					return MDF;
				case MASK:
					return MASK;
					
				case SpliceModule:
					return SpliceModule;
					
				case Group:
					return Group;
				case Operator:
					return Operator;
				case COREELEMENT:
					return COREELEMENT;
				case TRAUBOARD:
					return Trau_Board;
				case AntennaSupport:
					return AntennaSupport;
				case RadioAntenna:
					return RadioAntenna;
				case Repeater:
					return Repeater;
				case Combiner:
					return Combiner;
				case Splitter:
					return Splitter;
				case TMA:
					return TMA;
				case TMB:
					return TMB;
				case Jumper:
					return Jumper;
				case Feeder:
					return Feeder;
				case UMTSCell:
					return ThreeGCell;
				case PCU_CARD:
					return PcuCard;
				case GSMCell:
					return GSM_CELL;
				case LTECell:
					return LTE_CELL;
				case ThreeGCarrier:
					return ThreeGCarrier;
				case TRX:
					return TRX;
				case Circuit_Traffic:
					return CircuitTraffic;
				case AntennaArm:
					return AntennaArm;
				case PlannedNode:
					return PlannedNode;
				case PlannedSiteTacticalNode:
					return PlannedSiteTacticalNode;
				case PlannedLinkTacticalNode:
					return PlannedLinkTacticalNode;
				case PlannedSiteStrategicNode:
					return PlannedSiteStrategicNode;
				case PlannedLinkStrategicNode:
					return PlannedLinkStrategicNode;
				case LOS :
					return LOS;
				case SIDE_ARM :
					return AntennaSideArm;
				case MW_ANTENNA :
					return MWANTENNA;
				case PassiveElement:
					return PASSIVENODE;
				case PassiveCatalog:
					return PassiveCatalog;
				case CABINET:
					return Cabinet;
				case SHELF:
					return Shelf;
				case BOARD:
					return Board;
				case TRANCEIVER:
					return Transceiver;
				case SPLICEMODULE_TYPE:
					return SpliceModule;
				case MISC_Traffic:
					return MiscTraffic;
				case MISC_Traffic_dest:
					return MiscTrafficDest; 
				case PassiveCategory:
					return PassiveCategory; 
				case NECONNECTION:
					return NECONNECTION; 
				case LOGICALCIRCUIT:
					return Tunnel;
				case Umts_LAC:
					return UMTS_LAC;
				case GSM_LAC:
					return GSM_LAC;
				case Umts_RAC:
					return UMTS_RAC;
				case GSM_RAC:
					return GSM_RAC;
				case GGSN:
					return GGSN;
				case XDSL_SPLITTER:
					return XDSL_SPLITTER;
				case XDSL_BOX:
					return XDSL_BOX;
				case COAX_CABLE:
					return COAX_CABLE;
				case FIBER_DISTRIBUTION_FRAME:
					return FIBER_DISTRIBUTION_FRAME;
				case COPPER_DISTRIBUTION_FRAME_TYPE:
					return Copper_Distribution_Frame_Type;
				case FIBER_DISTRIBUTION_FRAME_TYPE:
					return Fiber_Distribution_Frame_Type;
				case COPPER_DISTRIBUTION_FRAME:
					return COPPER_DISTRIBUTION_FRAME;
				case NodeInterface:
					return NodeInterface;
				case LogicalInterface:
					return LogicalInterface;
				case BOARD_TYPE:
					return Board_Type;
				case CABINET_TYPE:
					return Cabinet_Type;
				case SHELF_TYPE:
					return Shelf_Type;
				case CARTRIDGE_TYPE:
					return Cartridge_Type;
				case TRANCEIVER_TYPE:
					return Transceiver;
				case CopperCableType:
					return Copper_Cable_Type;
				case Configured_RING:
					return CONFIGURED_RING;
				case MASK_TYPE:
				case MaskType:	
					return Mask_Type;
				case MPI:	
					return MPI;
				case DXX:
					return DXX;
				case ENodeB:
					return eNodeB;
				case HLR:
					return HLR;
				case HSS:
					return HSS;
				case IPCLK:
					return IPCLK;
				case MFS:
					return MFS;
				case MGW:
					return MGW;
				case MME:
					return MME;
				case MSC:
					return MSC;
				case MSS:
					return MSS;
				case PGW:
					return PGW;
				case SGSN:
					return SGSN;
				case SGW:
					return SGW;
				case SRanController:
					return SRanController;
				case Site:
					return Site;
				case SmartExtension:
					return SmartExtension;
				case TRAU:
					return TRAU;
				case GNodeB:
					return gNodeB;
				default:
					try {
						return valueOf(node.toString());
					}catch(Exception e) {return Unknown; }
			}
		}
		
		public String toString() {
			
			switch (this)
			{
				case BTS:
					return "BTS";
				case BSC:
					return "BSC";
				case MSC:
					return "MSC";
				case DDF:
					return "DDF";
				case DXX:
					return "DXX";
				case NodeB:
					return "NodeB";
				case eNodeB:
					return "eNodeB";
				case SGW:
					return "SGW";
				case RNC:
					return "RNC";
				case SGSN:
					return "SGSN";
				case GGSN:
					return "GGSN";
				case ATMSwitch:
					return "ATMSwitch";
				case MFS:
					return "MFS";
				case TRAU:
					return "TRAU";
				case Router:
					return "Router";
				case EthernetSwitch:
					return "EthernetSwitch";
				case ADM:
					return "ADM";
				case SmartExtension:
					return "SmartExtension";
				case SyncTraffic:
					return "SyncTraffic";
				case SyncTrafficDest:
					return "SyncTrafficDest";
				case MiscTraffic:
					return "MiscTraffic";
				case MiscTrafficDest:
					return "MiscTrafficDest";
				case ODF:
					return "ODF";
				case DDF_GSM:
					return "DDF_GSM";
				case GSM_GGSN:
					return "GSM_GGSN";
				case GSM_MSC:
					return "GSM_MSC";
				case Hybrid_MSC:
					return "Hybrid_MSC";
				case Hybrid_SGSN:
					return "Hybrid_SGSN";
				case Hybrid_GGSN:
					return "Hybrid_GGSN";
				case DDF_UMTS:
					return "DDF_UMTS";
				case UMTS_GGSN:
					return "UMTS_GGSN";
				case UMTS_MSC:
					return "UMTS_MSC";
				case UMTS_SGSN:
					return "UMTS_SGSN";
				case GSM_SGSN:
					return "GSM_SGSN";
				case IDU:
					return "IDU";
				case RsvpTraffic:
					return "RsvpTraffic";
				case RsvpTrafficDestination:
					return "RsvpTrafficDestination";
				case Site:
					return "Site";
				case CircuitTraffic:
					return "CircuitTraffic";
				case Circuit:
					return "Circuit";
				case CircuitTrafficDestination:
					return "CircuitTrafficDestination";
				case trlink:
					return "Transmission link";
				case internal_link:
					return "Internal Link";
				case trlink_mw:
					return "Transmission link( MW )";
				case trlink_dwdm:
					return "Transmission link( DWDM )";
				case WDM:
					return "WDM";
				case physical_conf:
					return "Physical configuration";
				case MSS:
					return "MSS";
				case MGW:
					return "MGW";
				case RanBs:
					return "SRanBs";
				case BATTERY:
					return "Battery";
				case GENERATOR:
					return "Generator";
				case MDU:
					return "MDU";
					
				case MultiTechnologyAccess:
					return "Multi Technology Access";
					
				case ONT:
					return "ONT";
					
				case Optical_Splitter:
					return "Optical splitter";
					
				case MDF:
					return "MDF";
				case MASK:
					return "MASK";
				case OspPathway:
					return "OSP Pathway";
					
				case FoCable:
					return "Fo Cable";
					
				case CopperCable:
					return "Copper Cable";
					
				case SpliceModule:
					return "Splice Module";
				case SpliceTray:
					return "Splice Tray";
				case COREELEMENT:
					return "CoreElement";
				case Group:
					return "Group";
				case Operator:
					return "Operator";
				case MME:
					return "MME";
				case SRanController:
					return "SRanController";
				case GSM_CELL:
					return "2G Cell";
				case LTE_CELL:
					return "4G Cell";
				case INVENTORYNEIGHBOR:
					return "Cell Neighbor";
				case TAC:
					return "TAC";
				case NECONNECTION:
					return "Network Element Connection";
				case AntennaSupport:
					return "Antenna Support";
				case RadioAntenna:
					return "Radio Antenna";
				case Repeater:
					return "Repeater";
				case Combiner:
					return "Combiner";
				case Splitter:
					return "Splitter";
				case TMA:
					return "TMA";
				case TMB:
					return "TMB";
				case Jumper:
					return "Jumper";
				case Feeder:
					return "Feeder";
				case ThreeGCell:
					return "3G Cell";
				case PcuCard:
					return "PCU Card";
				case ThreeGCarrier:
					return "3G Carrier";
				case TRX:
					return "TRX";
				case CELL:
					return "Cell";
				case RanLogicalInterface:
					return "Ran Interface";
				case AntennaArm:
					return "Antenna Arm";
				case PASSIVENODE:
					return "Passive Node";
				case PlannedNode:
					return "Planned Node";
				case PlannedSiteTacticalNode:
					return "Planned Site Tactical Node";
				case PlannedLinkTacticalNode:
					return "Planned Link Tactical Node";
				case PlannedSiteStrategicNode:
					return "Planned Site Strategic Node";
				case PlannedLinkStrategicNode:
					return "Planned Link Strategic Node";
				case LOS:
					return "LOS";
				case AntennaSideArm:
					return "Side Arm";
				case MWANTENNA:
					return "MW Antenna";
				case HSS:
					return "HSS";
				case VPN:
					return "VPN";
				case Location:
					return "Location";
				case XDSL_SPLITTER:
					return "xDSl Splitter";
				case XDSL_BOX:
					return "xDSl Box";
				case COAX_CABLE:
					return "Coax Cable";
				case FIBER_DISTRIBUTION_FRAME:
					return "Fiber Distribution Frame";
				case COPPER_DISTRIBUTION_FRAME:
					return "Copper Distribution Frame";
				case CONFIGURED_RING:
					return "Configured Ring";
				case MPI:
					return "MPI";
				case Exchange:
					return "Exchange";
				case gNodeB:
					return "GNodeB" ;
				default:
					return super.toString();
					
			}
		}
		
		private static String trimSpace(String string) {
			if(string == null)
				return "";
			else
			{
				return string.replace(" ", "");
			}
		}
		
		public static PossibleNodeType valueOfType(String nodeType) {
			if(nodeType != null)
			{
				for(PossibleNodeType type : PossibleNodeType.values())
				{

					if(trimSpace(nodeType).equalsIgnoreCase(trimSpace(type.toString())))
						return type;
				}

				if(nodeType.equalsIgnoreCase(PossibleNodeType.MultiTechnologyAccess.toString()))
					return PossibleNodeType.MultiTechnologyAccess;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.ADM.toString()))
					return PossibleNodeType.ADM;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.ATMSwitch.toString()))
					return PossibleNodeType.ATMSwitch;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.BSC.toString()))
					return PossibleNodeType.BSC;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.BTS.toString()))
					return PossibleNodeType.BTS;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.DDF.toString()))
					return PossibleNodeType.DDF;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.DDF_GSM.toString()))
					return PossibleNodeType.DDF_GSM;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.DDF_GSM.toString()))
					return PossibleNodeType.DDF_GSM;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.DDF_UMTS.toString()))
					return PossibleNodeType.DDF_UMTS;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.DXX.toString()))
					return PossibleNodeType.DXX;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.eNodeB.toString()))
					return PossibleNodeType.eNodeB;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.EthernetSwitch.toString()))
					return PossibleNodeType.EthernetSwitch;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.GGSN.toString()))
					return PossibleNodeType.GGSN;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.GSM_GGSN.toString()))
					return PossibleNodeType.GSM_GGSN;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.GSM_MSC.toString()))
					return PossibleNodeType.GSM_MSC;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.GSM_SGSN.toString()))
					return PossibleNodeType.GSM_SGSN;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Hybrid_GGSN.toString()))
					return PossibleNodeType.Hybrid_GGSN;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Hybrid_MSC.toString()))
					return PossibleNodeType.Hybrid_MSC;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Hybrid_SGSN.toString()))
					return PossibleNodeType.Hybrid_SGSN;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.IDU.toString()))
					return PossibleNodeType.IDU;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MFS.toString()))
					return PossibleNodeType.MFS;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MiscTraffic.toString()))
					return PossibleNodeType.MiscTraffic;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MiscTrafficDest.toString()))
					return PossibleNodeType.MiscTrafficDest;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MSC.toString()))
					return PossibleNodeType.MSC;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MSS.toString()))
					return PossibleNodeType.MSS;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MGW.toString()))
					return PossibleNodeType.MGW;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.ODF.toString()))
					return PossibleNodeType.ODF;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.RNC.toString()))
					return PossibleNodeType.RNC;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Router.toString()))
					return PossibleNodeType.Router;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.RsvpTraffic.toString()))
					return PossibleNodeType.RsvpTraffic;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.RsvpTrafficDestination.toString()))
					return PossibleNodeType.RsvpTrafficDestination;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.SGSN.toString()))
					return PossibleNodeType.SGSN;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.SGW.toString()))
					return PossibleNodeType.SGW;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Site.toString()))
					return PossibleNodeType.Site;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.SmartExtension.toString()))
					return PossibleNodeType.SmartExtension;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.SyncTraffic.toString()))
					return PossibleNodeType.SyncTraffic;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.SyncTrafficDest.toString()))
					return PossibleNodeType.SyncTrafficDest;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.TRAU.toString()))
					return PossibleNodeType.TRAU;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.UMTS_GGSN.toString()))
					return PossibleNodeType.UMTS_GGSN;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.UMTS_MSC.toString()))
					return PossibleNodeType.UMTS_MSC;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.UMTS_SGSN.toString()))
					return PossibleNodeType.UMTS_SGSN;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.NodeB.toString()))
					return PossibleNodeType.NodeB;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.CircuitTraffic.toString()))
					return PossibleNodeType.CircuitTraffic;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Circuit.toString()))
					return PossibleNodeType.Circuit;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.CircuitTrafficDestination.toString()))
					return PossibleNodeType.CircuitTrafficDestination;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.trlink.toString()))
					return PossibleNodeType.trlink;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.internal_link.toString()))
					return PossibleNodeType.internal_link;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.trlink_mw.toString()))
					return PossibleNodeType.trlink_mw;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.trlink_dwdm.toString()))
					return PossibleNodeType.trlink_dwdm;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.physical_conf.toString()))
					return PossibleNodeType.physical_conf;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.WDM.toString()))
					return PossibleNodeType.WDM;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.RanBs.toString()))
					return PossibleNodeType.RanBs;
				if(nodeType.equalsIgnoreCase("RanBs"))
					return PossibleNodeType.RanBs;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.BATTERY.toString()))
					return PossibleNodeType.BATTERY;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.GENERATOR.toString()))
					return PossibleNodeType.GENERATOR;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MDU.toString()))
					return PossibleNodeType.MDU;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Optical_Splitter.toString()))
					return PossibleNodeType.Optical_Splitter;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MultiTechnologyAccess.toString()))
					return PossibleNodeType.MultiTechnologyAccess;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.ONT.toString()))
					return PossibleNodeType.ONT;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MDF.toString()))
					return PossibleNodeType.MDF;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MASK.toString()))
					return PossibleNodeType.MASK;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.OspPathway.toString()))
					return PossibleNodeType.OspPathway;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.FoCable.toString()))
					return PossibleNodeType.FoCable;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.CopperCable.toString()))
					return PossibleNodeType.CopperCable;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.SpliceModule.toString()))
					return PossibleNodeType.SpliceModule;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.SpliceTray.toString()))
					return PossibleNodeType.SpliceTray;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.COREELEMENT.toString()))
					return PossibleNodeType.COREELEMENT;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MME.toString()))
					return PossibleNodeType.MME;
				
				if(nodeType.equalsIgnoreCase(PossibleNodeType.SRanController.toString()))
					return PossibleNodeType.SRanController;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.GSM_CELL.toString()))
					return PossibleNodeType.GSM_CELL;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.LTE_CELL.toString()))
					return PossibleNodeType.LTE_CELL;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.INVENTORYNEIGHBOR.toString()))
					return PossibleNodeType.INVENTORYNEIGHBOR;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.TAC.toString()))
					return PossibleNodeType.TAC;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.NECONNECTION.toString()))
					return PossibleNodeType.NECONNECTION;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.AntennaSupport.toString()))
					return PossibleNodeType.AntennaSupport;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.RadioAntenna.toString()))
					return PossibleNodeType.RadioAntenna;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Repeater.toString()))
					return PossibleNodeType.Repeater;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Combiner.toString()))
					return PossibleNodeType.Combiner;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Splitter.toString()))
					return PossibleNodeType.Splitter;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.TMA.toString()))
					return PossibleNodeType.TMA;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.TMB.toString()))
					return PossibleNodeType.TMB;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Feeder.toString()))
					return PossibleNodeType.Feeder;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Jumper.toString()))
					return PossibleNodeType.Jumper;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.ThreeGCell.toString()))
					return PossibleNodeType.ThreeGCell;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.PcuCard.toString()))
					return PossibleNodeType.PcuCard;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.TRX.toString()))
					return PossibleNodeType.TRX;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.ThreeGCarrier.toString()))
					return PossibleNodeType.ThreeGCarrier;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.CELL.toString()))
					return PossibleNodeType.CELL;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.HLR.toString()))
					return PossibleNodeType.HLR;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.CGP.toString()))
					return PossibleNodeType.CGP;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.IPCLK.toString()))
					return PossibleNodeType.IPCLK;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.PASSIVENODE.toString()))
					return PossibleNodeType.PASSIVENODE;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.PlannedNode.toString()))
					return PossibleNodeType.PlannedNode;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.PlannedSiteTacticalNode.toString()))
					return PossibleNodeType.PlannedSiteTacticalNode;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.PlannedLinkTacticalNode.toString()))
					return PossibleNodeType.PlannedLinkTacticalNode;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.PlannedSiteStrategicNode.toString()))
					return PossibleNodeType.PlannedSiteStrategicNode;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.PlannedLinkStrategicNode.toString()))
					return PossibleNodeType.PlannedLinkStrategicNode;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.LOS.toString()))
					return PossibleNodeType.LOS;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.AntennaSideArm.toString()))
					return PossibleNodeType.AntennaSideArm;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.MWANTENNA.toString()))
					return PossibleNodeType.MWANTENNA;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.AntennaArm.toString()))
					return PossibleNodeType.AntennaArm;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Role2G.toString()))
					return PossibleNodeType.Role2G;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Role3G.toString()))
					return PossibleNodeType.Role3G;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Role2GController.toString()))
					return PossibleNodeType.Role2GController;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Role3GController.toString()))
					return PossibleNodeType.Role3GController;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Role4G.toString()))
					return PossibleNodeType.Role4G;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Trau_Board.toString()))
					return PossibleNodeType.Trau_Board;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.HSS.toString()))
					return PossibleNodeType.HSS;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.PGW.toString()))
					return PossibleNodeType.PGW;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.VPN.toString()))
					return PossibleNodeType.VPN;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.PHYSICAL_PORT.toString()))
					return PossibleNodeType.PHYSICAL_PORT;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.Location.toString()))
					return PossibleNodeType.Location;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.XDSL_SPLITTER.toString()))
					return PossibleNodeType.XDSL_SPLITTER;
				if(nodeType.equalsIgnoreCase(PossibleNodeType.XDSL_BOX.toString()))
					return PossibleNodeType.XDSL_BOX;	
				if(nodeType.equalsIgnoreCase(PossibleNodeType.COAX_CABLE.toString()))
					return PossibleNodeType.COAX_CABLE;
			    if(nodeType.equalsIgnoreCase(PossibleNodeType.FIBER_DISTRIBUTION_FRAME.toString()))
			    	return PossibleNodeType.FIBER_DISTRIBUTION_FRAME;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.COPPER_DISTRIBUTION_FRAME.toString()))
			    	 return PossibleNodeType.COPPER_DISTRIBUTION_FRAME;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.NodeInterface.toString()))
			    	 return PossibleNodeType.NodeInterface;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.LogicalInterface.toString()))
			    	 return PossibleNodeType.LogicalInterface;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.DRA.toString()))
			    	 return PossibleNodeType.DRA;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.MRS.toString()))
			    	 return PossibleNodeType.MRS;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.STP.toString()))
			    	 return PossibleNodeType.STP;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.PCRF.toString()))
			    	 return PossibleNodeType.PCRF;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.ATS.toString()))
			    	 return PossibleNodeType.ATS;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.SOFTSWITCH.toString()))
			    	 return PossibleNodeType.SOFTSWITCH;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.UPORTAL.toString()))
			    	 return PossibleNodeType.UPORTAL;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.SE.toString()))
			    	 return PossibleNodeType.SE;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.SBS.toString()))
			    	 return PossibleNodeType.SBS;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.CONFIGURED_RING.toString()))
			    	 return PossibleNodeType.CONFIGURED_RING;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.MPI.toString()))
			    	 return PossibleNodeType.MPI;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.Exchange.toString()))
						return PossibleNodeType.Exchange;
			     if(nodeType.equalsIgnoreCase(PossibleNodeType.gNodeB.toString()))
						return PossibleNodeType.gNodeB;
			}
			return null;
		}
		
		/**
		 * 
		 * @return
		 */
		public PossibleNodeType getSpecificType()
		{
			switch (this)
            {
				case Role2G:
				case Role3G:
				case Role4G:
					return RanBs;
					
				case Role2GController:
				case Role3GController:
					return SRanController;
				default:
					break;
			}
			return this;
		}
		
		public static PossibleNodeType valueOfNeType(String neType) {
			if(neType != null)
			{
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.ADM.toString()))
					return PossibleNodeType.ADM;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.ATMSwitch.toString()))
					return PossibleNodeType.ATMSwitch;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.BSC.toString()))
					return PossibleNodeType.BSC;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.BTS.toString()))
					return PossibleNodeType.BTS;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.DDF.toString()))
					return PossibleNodeType.DDF;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.DXX.toString()))
					return PossibleNodeType.DXX;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.ETHERNETSWITCH.toString()))
					return PossibleNodeType.EthernetSwitch;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.GGSN.toString()))
					return PossibleNodeType.GGSN;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.IDU.toString()))
					return PossibleNodeType.IDU;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.MFS.toString()))
					return PossibleNodeType.MFS;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Misc_Traffic.toString()))
					return PossibleNodeType.MiscTraffic;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Misc_TrafficDestination.toString()))
					return PossibleNodeType.MiscTrafficDest;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.MSC.toString()))
					return PossibleNodeType.MSC;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.ODF.toString()))
					return PossibleNodeType.ODF;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.RNC.toString()))
					return PossibleNodeType.RNC;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.ROUTER.toString()))
					return PossibleNodeType.Router;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.RSVP.toString()))
					return PossibleNodeType.RsvpTraffic;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.RSVP_Destination.toString()))
					return PossibleNodeType.RsvpTrafficDestination;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.SGSN.toString()))
					return PossibleNodeType.SGSN;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.SITE.toString()))
					return PossibleNodeType.Site;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Smart_Extension.toString()))
					return PossibleNodeType.SmartExtension;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Sync_Traffic.toString()))
					return PossibleNodeType.SyncTraffic;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Sync_Traffic_Destination.toString()))
					return PossibleNodeType.SyncTrafficDest;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.TRAU.toString()))
					return PossibleNodeType.TRAU;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.NODEB.toString()))
					return PossibleNodeType.NodeB;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.ENODEB.toString()))
					return PossibleNodeType.eNodeB;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.CIRCUIT_TRAFFIC.toString()))
					return PossibleNodeType.CircuitTraffic;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.WDM.toString()))
					return PossibleNodeType.WDM;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.RAN_BS.toString()))
					return PossibleNodeType.RanBs;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.BATTERY.toString()))
					return PossibleNodeType.BATTERY;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.GENERATOR.toString()))
					return PossibleNodeType.GENERATOR;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.COREELEMENT.toString()))
					return PossibleNodeType.COREELEMENT;
				
				if(neType.equalsIgnoreCase(PossibleNodeType.MME.toString()))
					return PossibleNodeType.MME;
				if(neType.equalsIgnoreCase(PossibleNodeType.SRanController.toString()))
					return PossibleNodeType.SRanController;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.GSM_CELL.toString()))
					return PossibleNodeType.GSM_CELL;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.LTE_CELL.toString()))
					return PossibleNodeType.LTE_CELL;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.INVENTORYNEIGHBOR.toString()))
					return PossibleNodeType.INVENTORYNEIGHBOR;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.TAC.toString()))
					return PossibleNodeType.TAC;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.NECONNECTION.toString()))
					return PossibleNodeType.NECONNECTION;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.PW_CIRCUIT.toString()))
					return PossibleNodeType.CircuitTraffic;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.AntennaSupport.toString()))
					return PossibleNodeType.AntennaSupport;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.RadioAntenna.toString()))
					return PossibleNodeType.RadioAntenna;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Repeater.toString()))
					return PossibleNodeType.Repeater;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Combiner.toString()))
					return PossibleNodeType.Combiner;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Splitter.toString()))
					return PossibleNodeType.Splitter;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.TMA.toString()))
					return PossibleNodeType.TMA;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.TMB.toString()))
					return PossibleNodeType.TMB;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Feeder.toString()))
					return PossibleNodeType.Feeder;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Jumper.toString()))
					return PossibleNodeType.Jumper;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.ThreeG_CELL.toString()))
					return PossibleNodeType.ThreeGCell;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.TRX.toString()))
					return PossibleNodeType.TRX;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.ThreeGCarrier.toString()))
					return PossibleNodeType.ThreeGCarrier;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.HLR.toString()))
					return PossibleNodeType.HLR;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.CGP.toString()))
					return PossibleNodeType.CGP;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.IPCLK.toString()))
					return PossibleNodeType.IPCLK;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.PlannedNode.toString()))
					return PossibleNodeType.PlannedNode;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.LOS.toString()))
					return PossibleNodeType.LOS;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.HSS.toString()))
					return PossibleNodeType.HSS;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.Cloud.toString()))
					return PossibleNodeType.Cloud;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.XDSL_SPLITTER.toString()))
					return PossibleNodeType.XDSL_SPLITTER;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.XDSL_BOX.toString()))
					return PossibleNodeType.XDSL_BOX;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.ONT.toString()))
					return PossibleNodeType.ONT;
				if(neType.equalsIgnoreCase(ImporterNeType.NeTypes.gNodeB.toString()))
					return PossibleNodeType.gNodeB;
			}
			return null;
		}
		
		public static List<PossibleNodeType> getNodeTrafficTypes()
		{
			List<PossibleNodeType> nodeTypes = new ArrayList<PossibleNodeType>();
			nodeTypes = new Vector<PossibleNodeType>();
		    nodeTypes.add(PossibleNodeType.NodeB);
		    nodeTypes.add(PossibleNodeType.eNodeB);
		    nodeTypes.add(PossibleNodeType.BSC);
		    nodeTypes.add(PossibleNodeType.COREELEMENT);
		    nodeTypes.add(PossibleNodeType.GGSN);
		    nodeTypes.add(PossibleNodeType.MGW);
		    nodeTypes.add(PossibleNodeType.MME);
		    nodeTypes.add(PossibleNodeType.MSC);
		    nodeTypes.add(PossibleNodeType.MSS);
		    nodeTypes.add(PossibleNodeType.RanBs);
		    nodeTypes.add(PossibleNodeType.RNC);
		    nodeTypes.add(PossibleNodeType.SGSN);
		    nodeTypes.add(PossibleNodeType.SGW);
		    nodeTypes.add(PossibleNodeType.IPCLK);
		    nodeTypes.add(PossibleNodeType.HSS);
		    nodeTypes.add(PossibleNodeType.HLR);
		    nodeTypes.add(PossibleNodeType.PGW);
		    nodeTypes.add(PossibleNodeType.MiscTraffic);
		    nodeTypes.add(PossibleNodeType.XDSL_BOX);
		    nodeTypes.add(PossibleNodeType.ONT);
		    nodeTypes.add(PossibleNodeType.MDU);
		    nodeTypes.add(PossibleNodeType.MultiTechnologyAccess);
		    return nodeTypes;
		}
		
		public static List<PossibleNodeType> getNodeRouteTypes()
		{
			List<PossibleNodeType> nodeTypes = getNodeTrafficTypes();
			nodeTypes.add(0, PossibleNodeType.BTS);
	    	nodeTypes.add(PossibleNodeType.CircuitTraffic);
		    return nodeTypes;
		}
		
		public static List<PossibleNodeType> getCircuitTrafficRouteTypes()
		{
			List<PossibleNodeType> nodeTypes = getNodeTrafficTypes();
	    	nodeTypes.add(PossibleNodeType.ADM);
	    	nodeTypes.add(PossibleNodeType.Router);
	    	nodeTypes.add(PossibleNodeType.IDU);
	    	nodeTypes.add(PossibleNodeType.EthernetSwitch);
	    	nodeTypes.add(PossibleNodeType.WDM);
	    	nodeTypes.add(PossibleNodeType.ATMSwitch);
	    	nodeTypes.add(PossibleNodeType.ONT);
	    	nodeTypes.add(PossibleNodeType.MultiTechnologyAccess);
	    	nodeTypes.add(PossibleNodeType.XDSL_BOX);
	    	nodeTypes.add(PossibleNodeType.XDSL_SPLITTER);
		    return nodeTypes;
		}
		
		public static List<PossibleNodeType> getTransmissionNodeTypes() {
			List<PossibleNodeType> nodeTypes = new ArrayList<PossibleNodeType>();
			nodeTypes.add(PossibleNodeType.IDU);
			nodeTypes.add(PossibleNodeType.ADM);
			nodeTypes.add(PossibleNodeType.Router);
			nodeTypes.add(PossibleNodeType.EthernetSwitch);
			nodeTypes.add(PossibleNodeType.WDM);
			nodeTypes.add(PossibleNodeType.ATMSwitch);
			nodeTypes.add(PossibleNodeType.DXX);
			nodeTypes.add(PossibleNodeType.MultiTechnologyAccess);
			nodeTypes.add(PossibleNodeType.ONT);
			nodeTypes.add(PossibleNodeType.XDSL_SPLITTER);
			nodeTypes.add(PossibleNodeType.XDSL_BOX);
			
			return nodeTypes;
		}
		//return is map that key is : 2^n and value is PossibleNodeType
		public static TreeMap<Long, PossibleNodeType> getOspActiveNETypes() {
			TreeMap<Long, PossibleNodeType> nodeTypes = new TreeMap<Long, PossibleNodeType>();
			nodeTypes.put(1l, PossibleNodeType.BTS);//0
			nodeTypes.put(2l, PossibleNodeType.RanBs);//1
			nodeTypes.put(4l, PossibleNodeType.NodeB);//2
			nodeTypes.put(8l, PossibleNodeType.BSC);//3
			nodeTypes.put(16l, PossibleNodeType.MSC);//4
			nodeTypes.put(32l, PossibleNodeType.MGW);//5
			nodeTypes.put(64l, PossibleNodeType.RNC);//6
			nodeTypes.put(128l, PossibleNodeType.SGSN);//7
			nodeTypes.put(256l, PossibleNodeType.IDU);//8
			nodeTypes.put(512l, PossibleNodeType.ADM);//9
			nodeTypes.put(1024l, PossibleNodeType.Router);//10
			nodeTypes.put(2048l, PossibleNodeType.EthernetSwitch);//11
			nodeTypes.put(4096l, PossibleNodeType.WDM);//12
			nodeTypes.put(8192l, PossibleNodeType.ATMSwitch);//13
			nodeTypes.put(16384l, PossibleNodeType.eNodeB);//14
			nodeTypes.put(32768l, PossibleNodeType.GGSN);//15
			nodeTypes.put(65536l, PossibleNodeType.MME);//16
			nodeTypes.put(131072l, PossibleNodeType.MSS);//17
			nodeTypes.put(262144l, PossibleNodeType.SGW);//18
			nodeTypes.put(524288l, PossibleNodeType.PGW);//19
			nodeTypes.put(1048576l, PossibleNodeType.SRanController);//20
			nodeTypes.put(2097152L, PossibleNodeType.HLR);//21
			nodeTypes.put(4194304L, PossibleNodeType.HSS);//22
			nodeTypes.put(8388608L, PossibleNodeType.IPCLK);//23
			nodeTypes.put(16777216L, PossibleNodeType.COREELEMENT);//24
			return nodeTypes;
		}
		 
		public static String getNodeTypeDisplay(PossibleNodeType nodeType){
			switch (nodeType) {
			case ODF:
				return PossibleNodeType.FIBER_DISTRIBUTION_FRAME.toString();
			case MDF:
				return PossibleNodeType.COPPER_DISTRIBUTION_FRAME.toString();
			case DDF_GSM:
				return PossibleNodeType.DDF.toString();
			default:
				return nodeType.toString();
			}
		}
		 
		public static String getNodeTypeDisplay(NODES nodeType){
		    	switch (nodeType) {
				case ODF:
		          return PossibleNodeType.FIBER_DISTRIBUTION_FRAME.toString();
				case MDF:
					return PossibleNodeType.COPPER_DISTRIBUTION_FRAME.toString();
				default:
					return nodeType.toString();
				}
		    }
		public OspConnectionNodeType toOspConnectionNodeType()
		{
			switch(this)
			{
				case ODF:
				case FIBER_DISTRIBUTION_FRAME:
					return OspConnectionNodeType.MdfPort;
				case MDF:
				case COPPER_DISTRIBUTION_FRAME:
					return OspConnectionNodeType.OdfPort;
				case CopperCable:
					return OspConnectionNodeType.CopperPair;
				case FoCable:
					return OspConnectionNodeType.FoStrand;
				case COAX_CABLE:
					return OspConnectionNodeType.CoaxPair;
				default:
					return OspConnectionNodeType.NodeInterface;
			}
		}
		
		public boolean isCoreFunctionalRole() {
			return this == DRA || this == STP || this == MRS || this == PCRF || this == ATS || this == SOFTSWITCH || this == UPORTAL || this == SE || this == SBS;
		}
		
		public static PossibleNodeType[] getAcceptableNodeTypes() {
			return Arrays.asList(PossibleNodeType.values()).stream().filter(type -> ! type.isCoreFunctionalRole()).collect(Collectors.toList()).toArray(new PossibleNodeType[0]);
		}
		
		public ElementType toElementType()
		{
			switch(this)
			{
			case Site:
				return ElementType.Site;
			case WDM:
				return ElementType.WDM;
			case BTS:
				return ElementType.BTS;
			case BSC:
				return ElementType.BSC;
			case NodeB:
				return ElementType.NodeB;
			case eNodeB:
				return ElementType.eNodeB;
			case RNC:
				return ElementType.RNC;
			case trlink:
				return ElementType.TrLink;
			case IDU:
				return ElementType.IDU;
			case ADM:
				return ElementType.ADM;
			case ATMSwitch:
				return ElementType.AtmSwitch;
			case SmartExtension:
				return ElementType.SmartExtension;
			case EthernetSwitch:
				return ElementType.EthernetSwitch;
			case Router:
				return ElementType.Router;
			case MSC:
				return ElementType.MSC;
			case MGW:
				return ElementType.MGW;
			case MSS:
				return ElementType.MSS;
			case SGSN:
				return ElementType.SGSN;
			case GGSN:
				return ElementType.GGSN;
			case CircuitTraffic:
				return ElementType.Circuit_Traffic;
			case RanBs:
				return ElementType.SRanBS;
			case BATTERY :
				return ElementType.Battery;
			case GENERATOR:
				return ElementType.Generator;
			case MDU:
				return ElementType.MDU;
			case MDF:
				return ElementType.MDF;
			case ONT:
				return ElementType.ONT;
			case Optical_Splitter:
				return ElementType.Optical_Splitter;
			case MultiTechnologyAccess:
				return ElementType.MultiTechnologyAccess;
			case MASK:
				return ElementType.MASK;
			case MME:
				return ElementType.MME;
			case SGW:
				return ElementType.SGW;
			case SRanController:
				return ElementType.SRAN_Controllor;
			case COREELEMENT:
				return ElementType.CoreElement;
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
			case ThreeGCell:
				return ElementType.UMTSCell;
			case GSM_CELL:
				return ElementType.GSMCell;
			case LTE_CELL:
				return ElementType.LTECell;
			case CGP:
				return ElementType.Cgp;
			case HLR:
				return ElementType.HLR;
			case IPCLK:
				return ElementType.Ipclk;
			case MFS:
				return ElementType.MFS;
			case PcuCard:
				return ElementType.PcuCard;
			case Trau_Board:
				return ElementType.TrauBoard;
			case AntennaSideArm:
				return ElementType.AntennaSideArm;
			case MWANTENNA:
				return ElementType.MWAntenna;
			case Board:
				return ElementType.Board;
			case Cabinet:
				return ElementType.Cabinet;
			case DDF_Cabinet_Type:
				return ElementType.DDFCabinet_TYPE;
			case CopperCable:
				return ElementType.CopperCable;
			case DXX:
				return ElementType.Dxx;
			case FoCable:
				return ElementType.FoCable;
			case DDF:
				return ElementType.GsmDfd;
			case ODF:
				return ElementType.Odf;
			case PASSIVENODE:
				return ElementType.PassiveElement;
			case Shelf:
				return ElementType.Shelf;
			case SpliceModule:
				return ElementType.SpliceModule;
			case COPPER_DISTRIBUTION_FRAME:
				return ElementType.CopperDistributionFrame;
			case FIBER_DISTRIBUTION_FRAME:
				return ElementType.FiberDistributionFrame;
			case Transceiver:
				return ElementType.Transceiver;
			case TRAU:
				return ElementType.Trau;
			case MiscTraffic:
				return ElementType.MiscTraffic;
			case MiscTrafficDest:
				return ElementType.MiscTrafficDestination;
			case HSS:
				return ElementType.HSS;
			case PGW:
				return ElementType.PGW;
			case Tunnel:
				return ElementType.Tunnel;
			case Circuit:
				return ElementType.Circuit;
			case XDSL_SPLITTER:
				return ElementType.XDSL_SPLITTER;
			case XDSL_BOX:
				return ElementType.XDSL_BOX; 
			case Zone:
				return ElementType.ZONE;
			case COAX_CABLE:
				return ElementType.COAX_CABLE;
			case OspPathway:
				return ElementType.OSP_PATHWAY;
			case NodeInterface:
				return ElementType.NodeInterface;
			case LogicalInterface:
				return ElementType.LogicalInterface;
			case NODEB_TYPE:
				return ElementType.NODEB_TYPE;
			case Cabinet_Type:
				return ElementType.CABINET_TYPE;
			case Shelf_Type:
				return ElementType.SHELF_TYPE;
			case Board_Type:
				return ElementType.BOARD_TYPE;
			case gNodeB:
				return ElementType.gNodeB;
			default:
				try {
					return ElementType.valueOf(this.toString());
				}catch (Exception e) {
				}
				break;
			}
			return null;
		}
	
		public static List<PossibleNodeType> getSyncNETypes()
		{
			List<PossibleNodeType> types = new ArrayList<>();
			types.add(Router);
			types.add(IDU);
			types.add(WDM);
			types.add(EthernetSwitch);
			types.add(ADM);
			types.add(RanBs);
			types.add(BTS);
			types.add(NodeB);
			types.add(eNodeB);
			types.add(BSC);
			types.add(RNC);
			types.add(MME);
			types.add(MSC);
			types.add(SGSN);
			types.add(GGSN);
			types.add(HLR);
			types.add(SGW);
			types.add(HSS);
			types.add(MDU);
			types.add(MultiTechnologyAccess);
			types.add(ONT);

			return types;
		}

		public List<PossibleNodeType> getEquivalents() {
			
			switch (this)
			{
				case MDF:
					return Arrays.asList(COPPER_DISTRIBUTION_FRAME);
				case COPPER_DISTRIBUTION_FRAME:
					return Arrays.asList(MDF);
				case ODF:
					return Arrays.asList(FIBER_DISTRIBUTION_FRAME);
				case FIBER_DISTRIBUTION_FRAME:
					return Arrays.asList(ODF);
				default:
					break;
			}
			
			return Collections.emptyList();
		}
 
		public static Collection<PossibleNodeType> getIPTypes() {
 			return Arrays.asList(Router,EthernetSwitch);
		}
		public static Collection<PossibleNodeType> getRANTypes() {
 			return Arrays.asList(BTS,BSC,NodeB,eNodeB,RanBs);
		}
		public static Collection<PossibleNodeType> getMWTypes() {
 			return Arrays.asList(IDU);
		}
		public static Collection<PossibleNodeType> getSDHTypes() {
 			return Arrays.asList(ADM);
		}
		public static Collection<PossibleNodeType> getWDMTypes() {
 			return Arrays.asList(WDM);
		}
		public static Collection<PossibleNodeType> getCoreTypes() {
 			return Arrays.asList(MSC,SGSN,GGSN,HLR,MGW,PGW,PGW,HSS,MME,COREELEMENT);
		}
		public static Collection<PossibleNodeType> getFixedTypes() {
 			return Arrays.asList(MultiTechnologyAccess,MDU);
		}

		public static PossibleNodeType fromNeCategoryType(String categoryType) {

			if (CopperDistributionCategoryType.valueOf(categoryType) != null)
				return MDF;
			else if (FiberDistributionCategoryType.valueOf(categoryType) != null) {
				return ODF;
			} else if (MTATypeCategory.valueOf(categoryType) != null) {
				return MultiTechnologyAccess;
			} else
				return PossibleNodeType.valueOf(categoryType);

		}
		
		public enum Roles {
			
			FunctionalRole(1);
			
			private int value;
			
			Roles(int value) {
				this.value = value;
			}
			
			// the identifierMethod
			public int toInt() {
				return value;
			}
			
			// the valueOfMethod
			public static Roles fromInt(int value) {
				switch (value)
				{
					case 1:
						return FunctionalRole;
					default:
						return null;
				}
			}
			
			public String toString() {
				switch (this)
				{
					case FunctionalRole:
						return "Functional Role";
				}
				return null;
			}
		}
	};
	
	public enum RoutingProtocolType {
		
		STATICPROTOCOL(1) {
			public String toString() {
				return "S";
			}
		},
		
		ISISPROTOCOL(2) {
			public String toString() {
				return "I";
			}
		},
		OSPFPROTOCOL(3) {
			public String toString() {
				return "O";
			}
		},
		DIRECTLYCONNECTED(4) {
			public String toString() {
				return "C";
			}
		},
		OSPFEXTERNALTYPE1(5) {
			public String toString() {
				return "O E1";
			}
		},
		OSPFEXTERNALTYPE2(6) {
			public String toString() {
				return "O E2";
			}
		},
		DIRECTLYCONNECTEDLOCAL(7) {
			public String toString() {
				return "L";
			}
		},
		RIP(8) {
			public String toString() {
				return "R";
			}
		},
		MOBILE(9) {
			public String toString() {
				return "M";
			}
		},
		BGP(10) {
			public String toString() {
				return "B";
			}
		},
		EIGRP(11) {
			public String toString() {
				return "D";
			}
		},
		EIGRPEXTERNAL(12) {
			public String toString() {
				return "D EX";
			}
		},
		OSPFIA(13) {
			public String toString() {
				return "O IA";
			}
		},
		OSPFNSSAE1(14) {
			public String toString() {
				return "N1";
			}
		},
		OSPFNSSAE2(15) {
			public String toString() {
				return "N2";
			}
		},
		ISISSUMMARY(16) {
			public String toString() {
				return "SU";
			}
		},
		ISISLEVEL1(17) {
			public String toString() {
				return "i L1";
			}
		},
		ISISLEVEL2(18) {
			public String toString() {
				return "i L2";
			}
		},
		ISISIA(19) {
			public String toString() {
				return "i ia";
			}
		},
		CANDIDATEDEFAULT(20) {
			public String toString() {
				return "*";
			}
		},
		PERUSERSTATICROUTE(21) {
			public String toString() {
				return "U";
			}
		},
		ODR(22) {
			public String toString() {
				return "o";
			}
		},
		PERIODICSTATICROUTE(23) {
			public String toString() {
				return "P";
			}
		},
		REPLICATEDROUTE(24) {
			public String toString() {
				return "+";
			}
		},
		EIGRPINTERNAL(25) {
			public String toString() {
				return "D IN";
			}
		},
		HSRP(26) {
			public String toString() {
				return "HSRP";
			}
		},
		IA(27) {
			public String toString() {
				return "IA";
			}
		},
		L2DefaultGateway(28) {
			public String toString() {
				return "IP Default Gateway";
			}
		},
		IBGP(29) {
			public String toString() {
				return "IBGP";
			}
		},
		BGPCANDIDATEDEFAULT (30) {
			public String toString() {
				return "B*";
			}
		},
		OSPFCANDIDATEDEFAULT  (31) {
			public String toString() {
				return "O*";
			}
		},
		IGMP(32) {
			public String toString() {
				return "IGMP";
			}
		},
		Unknown(33) {
			public String toString() {
				return "Unknown";
			}
		}
		;
		
		
		private int value;
		
		RoutingProtocolType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static RoutingProtocolType fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return STATICPROTOCOL;
				case 2:
					return ISISPROTOCOL;
				case 3:
					return OSPFPROTOCOL;
				case 4:
					return DIRECTLYCONNECTED;
				case 5:
					return OSPFEXTERNALTYPE1;
				case 6:
					return OSPFEXTERNALTYPE2;
				case 7:
					return DIRECTLYCONNECTEDLOCAL;
				case 8:
					return RIP;
				case 9:
					return MOBILE;
				case 10:
					return BGP;
				case 11:
					return EIGRP;
				case 12:
					return EIGRPEXTERNAL;
				case 13:
					return OSPFIA;
				case 14:
					return OSPFNSSAE1;
				case 15:
					return OSPFNSSAE2;
				case 16:
					return ISISSUMMARY;
				case 17:
					return ISISLEVEL1;
				case 18:
					return ISISLEVEL2;
				case 19:
					return ISISIA;
				case 20:
					return CANDIDATEDEFAULT;
				case 21:
					return PERUSERSTATICROUTE;
				case 22:
					return ODR;
				case 23:
					return PERIODICSTATICROUTE;
				case 24:
					return REPLICATEDROUTE;
				case 25:
					return EIGRPINTERNAL;
				case 26:
					return HSRP;
				case 27:
					return IA;
				case 28:
					return L2DefaultGateway;
				case 29:
					return IBGP;
				case 30:
					return BGPCANDIDATEDEFAULT;
				case 31:
					return OSPFCANDIDATEDEFAULT;
				case 32:
					return IGMP;
				case 33:
					return Unknown;
				default:
					return null;
					
			}
		}
		
		public static RoutingProtocolType valueOfRoutingProtocolType(String atype) {
			for (RoutingProtocolType type : RoutingProtocolType.values())
			{
				if(type.toString().compareTo(atype) == 0)
				{
					return type;
				}
			}
			return null;
		}
		
		public static RoutingProtocolType valueOfRoutingProtocolIgnoreCase(String atype) {			
			if(atype==null ||atype.isEmpty())
				return null;
			
			for (RoutingProtocolType type : RoutingProtocolType.values())
			{
				if(type.toString().equalsIgnoreCase(atype))			
					return type;			
			}
			return null;
		}
		
		public boolean isDefault() {
			return this == CANDIDATEDEFAULT || this == BGPCANDIDATEDEFAULT || this == OSPFCANDIDATEDEFAULT;
		}
	}
	
	public enum PortDirection {
		
		IN(1), OUT(2), UNKNOWN(-1);
		
		private int value;
		
		PortDirection(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static PortDirection fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return IN;
				case 2:
					return OUT;
				default:
					return UNKNOWN;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
				case IN:
					return "IN";
				case OUT:
					return "OUT";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum CatalogType {
		
		MwCatalog(1), NpsCatalog(2);
		
		private int value;
		
		CatalogType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static CatalogType fromInt(int value) {
			switch (value)
			{
				case 1:
					return MwCatalog;
				default:
					return NpsCatalog;
			}
		}
		
		public static CatalogType fromString(String value) {
			if(value.equals("MwCatalog"))
				return MwCatalog;
			else if(value.equals("NpsCatalog"))
				return NpsCatalog;
			return NpsCatalog;
		}
		
		public String toString() {
			switch (this)
			{
				case MwCatalog:
					return "MwCatalog";
				case NpsCatalog:
					return "NpsCatalog";
			}
			return "";
		}
	}
	
	public enum OduType {
		
		MPT(1), ODU300(2), AWY(3), UNKNOWN(-1);
		
		private int value;
		
		OduType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static OduType fromInt(int value) {
			switch (value)
			{
				case 1:
					return MPT;
				case 2:
					return ODU300;
				case 3:
					return AWY;
				default:
					return UNKNOWN;
			}
		}
		
		/**
		 * @return list of values replacing UNKNOWN by null
		 */
		public static OduType[] getValues() {
			OduType[] values = new OduType[] { OduType.MPT, OduType.ODU300, OduType.AWY };
			return values;
		}
		
		/**
		 * @return list of values for Mss-1c replacing UNKNOWN by null
		 */
		public static OduType[] getValuesForMss1c() {
			OduType[] values = new OduType[] { null, OduType.MPT };
			return values;
		}
		
		public String toString() {
			switch (this)
			{
				case MPT:
					return "MPT";
				case ODU300:
					return "ODU 300";
				case AWY:
					return "AWY v1/v2";
			default:
				break;
					
			}
			return "UNKNOWN";
		}
	}
	
	public enum OduConnectionType {
		
		OPTICAL(1), ELECTRICAL(2), UNKNOWN(-1);
		
		private int value;
		
		OduConnectionType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static OduConnectionType fromInt(int value) {
			switch (value)
			{
				case 1:
					return OPTICAL;
				case 2:
					return ELECTRICAL;
				default:
					return UNKNOWN;
			}
		}
		
		/**
		 * @return list of values replacing UNKNOWN by null
		 */
		public static OduConnectionType[] getValues() {
			OduConnectionType[] values = new OduConnectionType[] { null, OduConnectionType.OPTICAL, OduConnectionType.ELECTRICAL };
			return values;
		}
		
		public String toString() {
			switch (this)
			{
				case OPTICAL:
					return "OPTICAL";
				case ELECTRICAL:
					return "ELECTRICAL";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum MediumType {
		
		Optical(1), Electrical(2);
		
		private int value;
		
		MediumType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static MediumType fromInt(int value) {
			switch (value)
			{
				case 1:
					return Optical;
				default:
					return Electrical;
			}
		}
		
		public static MediumType fromString(String value) {
			if(value.equals("Optical"))
				return Optical;
			else if(value.equals("Electrical"))
				return Electrical;
			return Electrical;
		}
		
		public String toString() {
			switch (this)
			{
				case Optical:
					return "Optical";
				case Electrical:
					return "Electrical";
			}
			return "";
		}
	}
	
	public enum OspfType {
		
		NONE(1), POINT_TO_POINT(2), MULTI_POINT(3), BroadCast(4), NBMA(5);
		
		private int value;
		
		OspfType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		public static OspfType[] getOspfTypes()
		{
			return new OspfType[]{POINT_TO_POINT, MULTI_POINT, BroadCast, NBMA};
		}
		
		// the valueOfMethod
		public static OspfType fromInt(int value) {
			switch (value)
			{
				case 2:
					return POINT_TO_POINT;
				case 3:
					return MULTI_POINT;
				case 4:
					return BroadCast;
				case 5:
					return NBMA;
				default:
					return NONE;
			}
		}
		
		public static OspfType fromString(String value) {
			if(value.equals(POINT_TO_POINT.toString()))
				return POINT_TO_POINT;
			else if(value.equals(MULTI_POINT.toString()))
				return MULTI_POINT;
			else if(value.equals(BroadCast.toString()))
				return BroadCast;
			else if(value.equals(NBMA.toString()))
				return NBMA;
			else
				return NONE;
		}
		
		public String toString() {
			switch (this)
			{
				case POINT_TO_POINT:
					return "P2P";
				case MULTI_POINT:
					return "P2MP";
				case BroadCast:
					return "BroadCast";
				case NBMA:
					return "NBMA";
			default:
				break;
			}
			return "NONE";
		}
	}
	
	public enum LinkConfiguration {
		
		N_PLUS_M(1), N_PLUS_M_XPIC(2), SD(3), HSBY(4), N_PLUS_M_RLAG(5), N_PLUS_M_XPIC_RLAG(6),	UNKNOWN(-1);
		
		private int value;
		
		LinkConfiguration(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		public static LinkConfiguration[] getValues()
		{
			LinkConfiguration[] values = new LinkConfiguration[]{UNKNOWN, N_PLUS_M, N_PLUS_M_XPIC, N_PLUS_M_RLAG, N_PLUS_M_XPIC_RLAG, SD, HSBY};
			return values;
		}
		
  		// the valueOfMethod
		public static LinkConfiguration fromInt(int value) {
			switch (value)
			{
				case 1:
					return N_PLUS_M;
				case 2:
					return N_PLUS_M_XPIC;
				case 3:
					return SD;
				case 4:
					return HSBY;
				case 5:
					return N_PLUS_M_RLAG;
				case 6:
					return N_PLUS_M_XPIC_RLAG;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case N_PLUS_M:
					return "n+m";
				case N_PLUS_M_XPIC:
					return "n+m XPIC";
				case SD:
					return "SD";
				case HSBY:
					return "HSBY";
				case N_PLUS_M_RLAG:
					return "n+m RLAG";
				case N_PLUS_M_XPIC_RLAG:
					return "n+m XPIC RLAG";
				default:
					break;
			}
			return "<NONE>";
		}
		
		public static LinkConfiguration fromString(String value) {
			if(value != null)
			{
				if(value.equals(SD.toString()))
					return SD;
				if(value.equals(HSBY.toString()))
					return HSBY;
				if(value.equals(N_PLUS_M.toString()))
					return N_PLUS_M;
				if(value.equals(N_PLUS_M_XPIC.toString()))
					return N_PLUS_M_XPIC;
				if(value.equals(N_PLUS_M_RLAG.toString()))
					return N_PLUS_M_RLAG;
				if(value.equals(N_PLUS_M_XPIC_RLAG.toString()))
					return N_PLUS_M_XPIC_RLAG;
			}
			return LinkConfiguration.UNKNOWN;
		}
		
		public static boolean isXpicConfiguration(String value) {
			return value.contains("XPIC");
		}
		public static boolean isProtectionConfiguration(String value) {
			return !value.contains("+0");
		}
		
		public static String getLinkConfigurationValue(int mainPlusChannelNumber, int protectionNumber, boolean isXpic, boolean isRlag)
		{
			String xpic = isXpic ? " XPIC" : "";
			String rlag = isRlag ? " RLAG" : "";
			return mainPlusChannelNumber + "+" + protectionNumber + xpic + rlag;
		}
	}
	
	public enum ManufacturerValue {
		
		Alcatel_Lucent(1), Cisco(2), Emilo(3), Ericsson(4), Generic(5), Huawei(6), Nec(7), Nsn(8), Sagem(9), Siemens(10), Tellabs(11), ALU(12), ZTE(13), HUGHES(14), Nera(15), Alcatel(16), REDLINE(17), SIAE(
		        18),Ceragon(19),Oracle(20), Extreme(21), Juniper(22), UNKNOWN(-1);
		
		private int value;
		
		ManufacturerValue(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static ManufacturerValue fromInt(int value) {
			switch (value)
			{
				case 1:
					return Alcatel_Lucent;
				case 2:
					return Cisco;
				case 3:
					return Emilo;
				case 4:
					return Ericsson;
				case 5:
					return Generic;
				case 6:
					return Huawei;
				case 7:
					return Nec;
				case 8:
					return Nsn;
				case 9:
					return Sagem;
				case 10:
					return Siemens;
				case 11:
					return Tellabs;
				case 12:
					return ALU;
				case 13:
					return ZTE;
				case 14:
					return HUGHES;
				case 15:
					return Nera;
				case 16:
					return Alcatel;
				case 17:
					return REDLINE;
				case 18:
					return SIAE;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case Alcatel_Lucent:
					return "Alcatel-Lucent";
				case Emilo:
					return "Emilo";
				case Ericsson:
					return "Ericsson";
				case Generic:
					return "Generic";
				case Huawei:
					return "Huawei";
				case Nec:
					return "Nec";
				case Nsn:
					return "Nsn";
				case Sagem:
					return "Sagem";
				case Siemens:
					return "Siemens";
				case Tellabs:
					return "Tellabs";
				case Cisco:
					return "Cisco";
				case ALU:
					return "ALU";
				case ZTE:
					return "ZTE";
				case HUGHES:
					return "Hughes";
				case Nera:
					return "Nera";
				case Alcatel:
					return "Alcatel";
				case REDLINE:
					return "Redline";
				case SIAE:
					return "SIAE";
			default:
				break;
			}
			return "UNKNOWN";
		}
		
		public static ManufacturerValue valueOfManufacturer(String manufacturer) {
			for (ManufacturerValue manufacturerValue : ManufacturerValue.values())
			{
				if(manufacturerValue.toString().equalsIgnoreCase(manufacturer))
				{
					return manufacturerValue;
				}
			}
			return null;
		}
		
	 	
		public boolean isScriptGenerationSupported() {
			return this == Huawei;
		}
		
//		public static <V extends INodeType> ManufacturerValue valueFromNodeType(V type) {
//			if(type != null &&  type.getManufacturer() != null && type.getManufacturer().getName() != null)
//				return ManufacturerValue.valueOfManufacturer(type.getManufacturer().getName());
//			return null;
//		}
	}
	
	public enum CircuitTransMode {
		
		VC4(1), VC3(2), VC12(3), MBPS(4), E1(5),UNKNOWN(-1);
		private int value;
		
		CircuitTransMode(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static CircuitTransMode fromInt(int value) {
			switch (value)
			{
				case 1:
					return VC4;
				case 2:
					return VC3;
				case 3:
					return VC12;
				case 4:
					return MBPS;
				case 5:
					return E1;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case VC4:
					return "VC4";
				case VC3:
					return "VC3";
				case VC12:
					return "VC12";
				case MBPS:
					return "Mbps";
				case E1:
					return "E1";
			default:
				break;
			}
			return "NONE";
		}
		
		public static CircuitTransMode fromString(String mode) {
			switch (mode)
			{
				case "VC4":
					return VC4;
				case "VC3":
					return VC3;
				case "VC12":
					return VC12;
				case "Mbps":
					return MBPS;
				case "E1":
					return E1;
			default:
				break;
			}
			return null;
		}
		public static CircuitTransMode valueOfCircuitTransMode(String circuitTransMode) {
			for (CircuitTransMode circuitTransModeValue : CircuitTransMode.values())
			{
				if(circuitTransMode.compareToIgnoreCase(circuitTransModeValue.toString()) == 0)
				{
					return circuitTransModeValue;
				}
			}
			return null;
		}
		
		public static TransmissionMode getTransmissionMode(CircuitTransMode circuitTransMode) {
			if(circuitTransMode.equals(VC4))
				return TransmissionMode.STM1;
			if(circuitTransMode.equals(VC3))
				return TransmissionMode.E3;
			if(circuitTransMode.equals(VC12))
				return TransmissionMode.E1;
			if(circuitTransMode.equals(MBPS))
				return TransmissionMode.ETHERNET;
			if(circuitTransMode.equals(E1))
				return TransmissionMode.E1;
			return null;
		}
		
		public static TransmissionMode getCcTransmissionMode(CircuitTransMode circuitTransMode1, CircuitTransMode circuitTransMode2) {
			if(circuitTransMode1 == null || circuitTransMode2 == null || "".equals(circuitTransMode1) || "".equals(circuitTransMode2))
				return null;
			if(!circuitTransMode1.equals(circuitTransMode2))
			{
				// return the lowest between tm1 and tm2 (E1<E3<STM1)
				if(circuitTransMode1.equals(CircuitTransMode.VC4))
					return CircuitTransMode.getTransmissionMode(circuitTransMode2);
				else if(circuitTransMode2.equals(CircuitTransMode.VC4))
					return CircuitTransMode.getTransmissionMode(circuitTransMode1);
				else if(circuitTransMode1.equals(CircuitTransMode.VC3))
					return CircuitTransMode.getTransmissionMode(circuitTransMode2);
				else if(circuitTransMode2.equals(CircuitTransMode.VC3))
					return CircuitTransMode.getTransmissionMode(circuitTransMode1);
				else if(circuitTransMode1.equals(CircuitTransMode.VC12))
					return CircuitTransMode.getTransmissionMode(circuitTransMode2);
				else if(circuitTransMode2.equals(CircuitTransMode.VC12))
					return CircuitTransMode.getTransmissionMode(circuitTransMode1);
			}
			return CircuitTransMode.getTransmissionMode(circuitTransMode1);
		}
	}
	
	public enum BoardLogicalRole {
		
		UNSPECIFIED(1), AMPLIFIER(2), TRANSPONDER(3), MUXDEMUX(4), WSS(5), DCM(6), VOA(7), FOADM(8), CrossConnect(9), FAN(10), Clock(11), InterfaceArea(12), Interleaver(13), Line(14), OpticalDemultiplexer(
		        15), OpticalMultiplexer(16), OpticalProtection(17), OpticalSupervisoryChannel(18), PowerSupply(19), SpectrumAnalyzer(20), SystemControlAndCommunication(21), SystemControlSupervisionAndCommunication(
		        22), Tributary(23), WSS_DEMUX(24), WSS_MUX(25), RanInterface(26), BaseBandUnit(27);
		
		private int value;
		
		BoardLogicalRole(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static BoardLogicalRole fromInt(int value) {
			switch (value)
			{
				case 2:
					return AMPLIFIER;
				case 3:
					return TRANSPONDER;
				case 4:
					return MUXDEMUX;
				case 5:
					return WSS;
				case 6:
					return DCM;
				case 7:
					return VOA;
				case 8:
					return FOADM;				
				case 9:
					return CrossConnect;
				case 10:
					return FAN;
				case 11:
					return Clock;
				case 12:
					return InterfaceArea;
				case 13:
					return Interleaver;
				case 14:
					return Line;
				case 15:
					return OpticalDemultiplexer;
				case 16:
					return OpticalMultiplexer;
				case 17:
					return OpticalProtection;
				case 18:
					return OpticalSupervisoryChannel;
				case 19:
					return PowerSupply;
				case 20:
					return SpectrumAnalyzer;
				case 21:
					return SystemControlAndCommunication;
				case 22:
					return SystemControlSupervisionAndCommunication;
				case 23:
					return Tributary;
				case 24:
					return WSS_DEMUX;
				case 25:
					return WSS_MUX;
				case 26:
					return RanInterface;
				case 27:
					return BaseBandUnit;
				default:
					return UNSPECIFIED;
			}
		}
		
		public static BoardLogicalRole fromString(String value) {
			if(value.equalsIgnoreCase("UNSPECIFIED"))
				return UNSPECIFIED;
			else if(value.equalsIgnoreCase("Optical amplifier"))
				return AMPLIFIER;
			else if(value.equalsIgnoreCase("Transponder"))
				return TRANSPONDER;
			else if(value.equalsIgnoreCase("Optical multiplexer and demultiplexer"))
				return MUXDEMUX;
			else if(value.equalsIgnoreCase("WSS"))
				return WSS;
			else if(value.equalsIgnoreCase("DCM"))
				return DCM;
			else if(value.equalsIgnoreCase("Variable Optical Attenuator"))
				return VOA;
			else if(value.equalsIgnoreCase("Clock"))
				return Clock;
			else if(value.equalsIgnoreCase("Cross Connect"))
				return CrossConnect;
			else if(value.equalsIgnoreCase("FAN"))
				return FAN;
			else if(value.equalsIgnoreCase("FOADM"))
				return FOADM;
			else if(value.equalsIgnoreCase("Interface Area"))
				return InterfaceArea;
			else if(value.equalsIgnoreCase("Interleaver"))
				return Interleaver;
			else if(value.equalsIgnoreCase("Line"))
				return Line;
			else if(value.equalsIgnoreCase("Optical demultiplexer"))
				return OpticalDemultiplexer;
			else if(value.equalsIgnoreCase("Optical multiplexer"))
				return OpticalMultiplexer;
			else if(value.equalsIgnoreCase("Optical Protection"))
				return OpticalProtection;
			else if(value.equalsIgnoreCase("Optical supervisory channel"))
				return OpticalSupervisoryChannel;
			else if(value.equalsIgnoreCase("Power Supply"))
				return PowerSupply;
			else if(value.equalsIgnoreCase("Spectrum Analyzer"))
				return SpectrumAnalyzer;
			else if(value.equalsIgnoreCase("System control and communicatio"))
				return SystemControlAndCommunication;
			else if(value.equalsIgnoreCase("System control, Supervision And Communication"))
				return SystemControlSupervisionAndCommunication;
			else if(value.equalsIgnoreCase("Tributary"))
				return Tributary;
			else if(value.equalsIgnoreCase("WSS_DEMUX"))
				return WSS_DEMUX;
			else if(value.equalsIgnoreCase("WSS_MUX"))
				return WSS_MUX;
			else if(value.equalsIgnoreCase("Ran Interface"))
				return RanInterface;
			else if(value.equalsIgnoreCase("BaseBand Unit"))
				return BaseBandUnit;
			return UNSPECIFIED;
		}
		
		public static BoardLogicalRole[] getValues() {
			BoardLogicalRole[] roles = new BoardLogicalRole[] { UNSPECIFIED, AMPLIFIER, TRANSPONDER, MUXDEMUX, WSS, DCM, VOA, Clock, CrossConnect, FAN, FOADM, InterfaceArea, Interleaver, Line,
			        OpticalDemultiplexer, OpticalMultiplexer, OpticalProtection, OpticalSupervisoryChannel, PowerSupply, SpectrumAnalyzer, SystemControlAndCommunication,
			        SystemControlSupervisionAndCommunication, Tributary, WSS_DEMUX, WSS_MUX, RanInterface, BaseBandUnit};
			return roles;
		}
		
		public static List<BoardLogicalRole> getBoardLogicalRoleWithFreqConfiguration(){
			List<BoardLogicalRole>  boardLogicalRoles=new ArrayList<UserTypes.BoardLogicalRole>();
			boardLogicalRoles.add(OpticalMultiplexer);
			boardLogicalRoles.add(OpticalDemultiplexer);
			boardLogicalRoles.add(MUXDEMUX);
			boardLogicalRoles.add(WSS);
			boardLogicalRoles.add(FOADM);
			boardLogicalRoles.add(WSS_MUX);
			boardLogicalRoles.add(WSS_DEMUX);
			return boardLogicalRoles;

		}
		
		public static List<BoardLogicalRole> getFiltredValues() {
			List<BoardLogicalRole>  boardLogicalRoles=new ArrayList<UserTypes.BoardLogicalRole>();
			for(BoardLogicalRole boardLogicalRole:getValues()){
				if(!boardLogicalRole.equals(UNSPECIFIED)){
					boardLogicalRoles.add(boardLogicalRole);
				}
			}
			return boardLogicalRoles;
		}
		
		
		public String toString() {
			switch (this)
			{
				case UNSPECIFIED:
					return "UNSPECIFIED";
				case AMPLIFIER:
					return "Optical amplifier";
				case TRANSPONDER:
					return "Transponder";
				case MUXDEMUX:
					return "Optical multiplexer and demultiplexer";
				case WSS:
					return "WSS";
				case DCM:
					return "DCM";
				case VOA:
					return "Variable Optical Attenuator";
				case Clock:
					return "Clock";
				case CrossConnect:
					return "Cross Connect";
				case FAN:
					return "FAN";
				case FOADM:
					return "FOADM";
				case InterfaceArea:
					return "Interface Area";
				case Interleaver:
					return "Interleaver";
				case Line:
					return "Line";
				case OpticalDemultiplexer:
					return "Optical demultiplexer";
				case OpticalMultiplexer:
					return "Optical multiplexer";
				case OpticalProtection:
					return "Optical Protection";
				case OpticalSupervisoryChannel:
					return "Optical supervisory channel";
				case PowerSupply:
					return "Power Supply";
				case SpectrumAnalyzer:
					return "Spectrum Analyzer";
				case SystemControlAndCommunication:
					return "System control and communication";
				case SystemControlSupervisionAndCommunication:
					return "System control, Supervision And Communication";
				case Tributary:
					return "Tributary";
				case WSS_DEMUX:
					return "WSS_DEMUX";
				case WSS_MUX:
					return "WSS_MUX";
				case RanInterface:
					return "Ran Interface";
				case BaseBandUnit:
					return "BaseBand Unit";
			}
			return "";
		}
	}
	
	public enum ConnectorType {
		
		LC(1);
		
		private int value;
		
		ConnectorType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static ConnectorType fromInt(int value) {
			switch (value)
			{
			
				default:
					return LC;
			}
		}
		
		public static ConnectorType fromString(String value) {
			if(value.equalsIgnoreCase("LC"))
				return LC;
			
			return LC;
		}
		
		public static ConnectorType[] getValues() {
			ConnectorType[] roles = new ConnectorType[] { LC };
			return roles;
		}
		
		public String toString() {
			switch (this)
			{
				case LC:
					return "LC";
					
			}
			return "";
		}
	}
	
	public enum FactoryOptions {
		BTS, Role2G, NodeB, Role3G, ENodeB, Role4G, BSC, RNC, Role2GController, Role3GController
	};
	
	public enum IPStatus {
		Free(1), Reserved(2), UsedByNetwork(3), UsedByCustomer(4);
		private int value;
		
		IPStatus(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static IPStatus fromInt(int value) {
			switch (value)
			{
				case 1:
					return Free;
				case 2:
					return Reserved;
				case 3:
					return UsedByNetwork;
				case 4:
					return UsedByCustomer;
				default:
					return null;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case Free:
					return "Free";
				case Reserved:
					return "Reserved";
				case UsedByNetwork:
					return "Used By Network";
				case UsedByCustomer:
					return "Used By Customer";
					
			}
			return "UsedByNetwork";
		}
		
		public static IPStatus fromString(String value) {
			if(value.equals(Free.toString()))
				return Free;
			else if(value.equals(Reserved.toString()))
				return Reserved;
			else if(value.equals(UsedByCustomer.toString()))
				return UsedByCustomer;
			else if(value.equals(UsedByNetwork.toString()))
				return UsedByNetwork;
			return null;
		}
	}
	
	public enum TranceiverMode {
		
		UNKNOWN(0), MONOMODE(1), MULTIMODE(2);
		
		private int value;
		
		TranceiverMode(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static TranceiverMode fromInt(int value) {
			switch (value)
			{
				case 1:
					return MONOMODE;
				case 2:
					return MULTIMODE;
				default:
					return UNKNOWN;
			}
		}
		
		public static TranceiverMode fromString(String value) {
			if(value.equalsIgnoreCase("NONE"))
				return UNKNOWN;
			else if(value.equalsIgnoreCase("Mono-Mode"))
				return MONOMODE;
			else if(value.equalsIgnoreCase("Multi-Mode"))
				return MULTIMODE;
			return UNKNOWN;
		}
		
		public static TranceiverMode[] getValues() {
			TranceiverMode[] roles = new TranceiverMode[] { UNKNOWN, MONOMODE, MULTIMODE };
			return roles;
		}
		
		public String toString() {
			switch (this)
			{
				case UNKNOWN:
					return "NONE";
				case MONOMODE:
					return "Mono-Mode";
				case MULTIMODE:
					return "Multi-Mode";
			}
			return "";
		}
	}
//	
//	public enum CircuitType {
//		
//		G2(1), G3(2), G4(3), NONE(-1);
//		
//		private int value;
//		
//		private CircuitType(int value) {
//			this.value = value;
//		}
//		
//		// the identifierMethod
//		public int toInt() {
//			return value;
//		}
//		
//		// the valueOfMethod
//		public static CircuitType fromInt(int value) {
//			switch (value)
//			{
//				case 1:
//					return G2;
//				case 2:
//					return G3;
//				case 3:
//					return G4;
//					
//				default:
//					return NONE;
//			}
//		}
//		
//		public String toString() {
//			switch (this)
//			{
//				case G2:
//					return "2G";
//				case G3:
//					return "3G";
//				case G4:
//					return "4G";
//				default:
//					return "NONE";
//					
//			}
//		}
//		
//		public static CircuitType valueOfCircuitType(String circuitType) {
//			if(circuitType != null)
//			{
//				if(G2.toString().equalsIgnoreCase(circuitType.trim()))
//					return G2;
//				if(G3.toString().equalsIgnoreCase(circuitType.trim()))
//					return G3;
//				if(G4.toString().equalsIgnoreCase(circuitType.trim()))
//					return G4;
//			}
//			return null;
//		}
//	}
	
	public enum ShelfCategory {
		
		Power(1), Telecom(2), Antenna(3), FAN(4), Monitoring(5), Battery(6), Temperature_Controller(7), Heat_Dissipation(8), Signal_Protection(9), Transmission(10), NONE(0);
		
		@SuppressWarnings("unused")
		private int value;
		
		// the identifierMethod
		ShelfCategory(int value) {
			this.value = value;
		}
		
		// the valueOfMethod
		public static ShelfCategory fromInt(int value) {
			switch (value)
			{
				case 1:
					return Power;
				case 2:
					return Telecom;
				case 3:
					return Antenna;
				case 4:
					return FAN;
				case 5:
					return Monitoring;
				case 6:
					return Battery;
				case 7:
					return Temperature_Controller;
				case 8:
					return Heat_Dissipation;
				case 9:
					return Signal_Protection;
				case 10:
					return Transmission;
			}
			return NONE;
		}
		
		public String toString() {
			switch (this)
			{
				case Power:
					return "Power";
				case Telecom:
					return "Telecom";
				case Antenna:
					return "Antenna";
				case FAN:
					return "FAN";
				case Monitoring:
					return "Monitoring";
				case Battery:
					return "Battery";
				case Temperature_Controller:
					return "Temperature Controller";
				case Heat_Dissipation:
					return "Heat Dissipation";
				case Signal_Protection:
					return "Signal Protection";
				case Transmission:
					return "Transmission";
			default:
				break;
			}
			return "NONE";
		}
		
		public static ShelfCategory fromString(String category) {
			if(category.equals("Power"))
				return Power;
			else if(category.equals("Telecom"))
				return Telecom;
			else if(category.equals("Antenna"))
				return Antenna;
			else if(category.equals("FAN"))
				return FAN;
			else if(category.equals("Monitoring"))
				return Monitoring;
			else if(category.equals("Battery"))
				return Battery;
			else if(category.equals("Temperature Controller"))
				return Temperature_Controller;
			else if(category.equals("Heat Dissipation"))
				return Heat_Dissipation;
			else if(category.equals("Signal Protection"))
				return Signal_Protection;
			
			else
				return NONE;
		}
	}
	
	public enum FiberType {
		
		SSMF(1), TWRS(2), ELEAF(3), UNKNOWN(-1);
		
		private int value;
		
		FiberType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		public static FiberType[] getValues() {
			FiberType[] values = new FiberType[] { SSMF, TWRS, ELEAF };
			return values;
		}
		
		// the valueOfMethod
		public static FiberType fromInt(int value) {
			switch (value)
			{
				case 1:
					return SSMF;
				case 2:
					return TWRS;
				case 3:
					return ELEAF;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case SSMF:
					return "SSMF";
				case TWRS:
					return "TWRS";
				case ELEAF:
					return "ELEAF";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum OpticalAmplifierPossibleType {
		
		EDFA(1), FIRSTSTAGE(2), SECONDSTAGE(3), DCM(4), UNKNOWN(-1);
		
		private int value;
		
		OpticalAmplifierPossibleType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		public static OpticalAmplifierPossibleType[] getValues() {
			OpticalAmplifierPossibleType[] values = new OpticalAmplifierPossibleType[] { EDFA, FIRSTSTAGE, SECONDSTAGE, DCM };
			return values;
		}
		
		// the valueOfMethod
		public static OpticalAmplifierPossibleType fromInt(int value) {
			switch (value)
			{
				case 1:
					return EDFA;
				case 2:
					return FIRSTSTAGE;
				case 3:
					return SECONDSTAGE;
				case 4:
					return DCM;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case EDFA:
					return "EDFA";
				case FIRSTSTAGE:
					return "Fisrt Stage";
				case SECONDSTAGE:
					return "Second Stage";
				case DCM:
					return "DCM";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum AdminStatus {
		
		SHUTDOWN(1), NOSHUTDOWN(2);
		
		private int value;
		
		AdminStatus(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static AdminStatus fromInt(int value) {
			switch (value)
			{
				case 1:
					return SHUTDOWN;
				default:
					return NOSHUTDOWN;
			}
		}
		
		public static AdminStatus fromString(String value) {
			if("ShutDown".equalsIgnoreCase(value))
				return SHUTDOWN;
			else
				return NOSHUTDOWN;
		}
		
		public String toString() {
			switch (this)
			{
				case SHUTDOWN:
					return "Shutdown";
				case NOSHUTDOWN:
					return "NO Shutdown";
			}
			return "";
		}
	}
	
	public enum DataStatus {// enumeration to define the IPMPLS data status, valid for imported data
		PLANNED(1), VALID(2), NONE(-1);
		
		private int value;
		
		public static DataStatus[] getRoutingTableSources()
		{
			return new DataStatus[]{PLANNED, VALID};
		}
		
		private DataStatus(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static DataStatus fromInt(int value) {
			switch (value)
			{
				case 1:
					return PLANNED;
				case 2:
					return VALID;
				default:
					return NONE;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case PLANNED:
					return "Planned";
				case VALID:
					return "Valid";
				default:
					return "NONE";
					
			}
		}
		
		public static DataStatus valueOfDataStatus(String atype) {
			for (DataStatus type : DataStatus.values())
			{
				if(type.toString().compareTo(atype) == 0)
				{
					return type;
				}
			}
			return null;
		}
	}
	
	public enum Conductors {
		PLAINANNEALED(1), COPPERWIRE(2), STRANDED(3), UNKNOWN(-1);
		
		private int value;
		
		Conductors(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		public static Conductors[] getValues() {
			Conductors[] values = new Conductors[] { PLAINANNEALED, COPPERWIRE, STRANDED };
			return values;
		}
		
		// the valueOfMethod
		public static Conductors fromInt(int value) {
			switch (value)
			{
				case 1:
					return PLAINANNEALED;
				case 2:
					return COPPERWIRE;
				case 3:
					return STRANDED;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case PLAINANNEALED:
					return "Plain Annealed";
				case COPPERWIRE:
					return "Copper Wire";
				case STRANDED:
					return "Stranded";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum Cabling {
		TWISTEDPAIR(1), STARQUADS(2), UNKNOWN(-1);
		
		private int value;
		
		Cabling(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		public static Cabling[] getValues() {
			Cabling[] values = new Cabling[] { TWISTEDPAIR, STARQUADS };
			return values;
		}
		
		// the valueOfMethod
		public static Cabling fromInt(int value) {
			switch (value)
			{
				case 1:
					return TWISTEDPAIR;
				case 2:
					return STARQUADS;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case TWISTEDPAIR:
					return "Twisted Pair";
				case STARQUADS:
					return "StarQuads";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum SpliceType {
		
		MECHANICAL(1), FUSION(2);
		
		private int value;
		
		SpliceType(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static SpliceType[] getValues() {
			
			SpliceType[] values = new SpliceType[] { MECHANICAL, FUSION };
			return values;
		}
		
		public static SpliceType[] getSpliceType(PossibleCableType cableType) {
			
			SpliceType[] values;
			
			if(cableType.equals(PossibleCableType.COPPER_PAIR_CABLE)|| cableType.equals(PossibleCableType.COAX_PAIR_CABLE))
				values = new SpliceType[] { MECHANICAL };
			else
				values = new SpliceType[] { FUSION, MECHANICAL };
			
			return values;
		}
		
		public String toString() {
			switch (this)
			{
				case MECHANICAL:
					return "Mechanical";
				case FUSION:
					return "Fusion";
			}
			return "UNKNOWN";
		}
		
		// the valueOfMethod
		public static SpliceType fromInt(int value) {
			
			switch (value)
			{
				case 1:
					return MECHANICAL;
				case 2:
					return FUSION;
					
			}
			return MECHANICAL;
		}
		
		public static SpliceType fromString(String value) {
			if(value.equals("Mechanical"))
				return MECHANICAL;
			else
				return FUSION;
		}
	}
	
	public enum ClosureType {
		
		SHRINK_HEATING(1), MECHANICAL(2), PRESSURIZED(3), NON_PRESSURIZED(4);
		
		private int value;
		
		ClosureType(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static ClosureType[] getValues() {
			
			ClosureType[] values = new ClosureType[] { MECHANICAL, NON_PRESSURIZED, PRESSURIZED, SHRINK_HEATING };
			return values;
		}
		
		public static ClosureType[] getClosureType(PossibleCableType cableType, SpliceType spliceType) {
			
			ClosureType[] values;
			
			if(cableType.equals(PossibleCableType.COPPER_PAIR_CABLE)||cableType.equals(PossibleCableType.COAX_PAIR_CABLE))
			{
				if(spliceType.equals(SpliceType.MECHANICAL))
					values = new ClosureType[] { NON_PRESSURIZED, PRESSURIZED };
				else
					values = new ClosureType[] { NON_PRESSURIZED };
			}
			else
				values = new ClosureType[] { MECHANICAL, SHRINK_HEATING };
			
			return values;
		}
		
		public String toString() {
			switch (this)
			{
				case SHRINK_HEATING:
					return "Shrink Heating";
				case MECHANICAL:
					return "Mechanical";
				case PRESSURIZED:
					return "Pressurized";
				case NON_PRESSURIZED:
					return "Non Pressurized";
			}
			return "UNKNOWN";
		}
		
		// the valueOfMethod
		public static ClosureType fromInt(int value) {
			switch (value)
			{
				case 1:
					return SHRINK_HEATING;
				case 2:
					return MECHANICAL;
				case 3:
					return PRESSURIZED;
				case 4:
					return NON_PRESSURIZED;
					
			}
			return MECHANICAL;
		}
		
		public static ClosureType fromString(String value) {
			if(value.equals("Mechanical"))
				return MECHANICAL;
			else if(value.equals("Shrink Heating"))
				return SHRINK_HEATING;
			else if(value.equals("Pressurized"))
				return PRESSURIZED;
			else
				return NON_PRESSURIZED;
		}
	}
	
	public enum PossibleCableType {
		
		COPPER_PAIR_CABLE, FO_STRAND_CABLE, ODF_PORT, MDF_PORT, NODE_NODEINTERFACE, UNKNOWN,COAX_PAIR_CABLE;
		
		// private int value;
		
		public static PossibleCableType[] getValues() {
			
			PossibleCableType[] values = new PossibleCableType[] { COPPER_PAIR_CABLE, FO_STRAND_CABLE,COAX_PAIR_CABLE };
			return values;
		}
		
		public String toString() {
			switch (this)
			{
				case COPPER_PAIR_CABLE:
					return "COPPER_PAIR_CABLE";
				case FO_STRAND_CABLE:
					return "FO_STRAND_CABLE";
				case ODF_PORT:
					return "ODF PORT";
				case MDF_PORT:
					return "MDF PORT";
				case COAX_PAIR_CABLE:
					return "COAX_PAIR_CABLE";
				case NODE_NODEINTERFACE:
					return "Node Interface";
			default:
				break;
			}
			return "UNKNOWN";
		}
	}
	
	public enum PossibleFOStrandPortType {
		
		NODEINTERFACE, SPLICESPLITTER, ODFPORT, MDU, ONT, MTAN, OPTICALSPLITTER, MDFPORT, COPPERPAIR, FOSTRAND, UNKNOWN
		
	}
	
	public enum PhysicalConnectivityLinkType {
		
		JUMPERING, EXTERNALCONNECTION, CONNECTION
		
	}
	
	public enum DemarcationPointType {
		
		Site(1), ManHole(2), HandHole(3), Pole(4), PointAddedForDistanceCalc(5), StreetCabinet(6);
		
		private int value;
		
		DemarcationPointType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static DemarcationPointType fromInt(int value) {
			
			switch (value)
			{
			
				case 1:
					return Site;
				case 2:
					return ManHole;
				case 3:
					return HandHole;
				case 4:
					return Pole;
				case 5:
					return PointAddedForDistanceCalc;
				case 6:
					return StreetCabinet;
				default:
					return Site;
					
			}
		}
		
		public String toString() {
			
			switch (this)
			{
			
				case Site:
					return "Site";
				case ManHole:
					return "ManHole";
				case HandHole:
					return "HandHole";
				case Pole:
					return "Pole";
				case PointAddedForDistanceCalc:
					return "PointAddedForDistanceCalc";
				case StreetCabinet:
					return "StreetCabinet";
			}
			
			return "Site";
		}
	}
	
	public enum POMOptimizationType {
		
		VERSION_OPTIMIZATION(1), BSC_OPTIMIZATION(2), RNC_OPTIMIZATION(3), MISC_OPTIMIZATION(4);
		
		private int value;
		
		POMOptimizationType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static POMOptimizationType fromInt(int value) {
			
			switch (value)
			{
				case 2:
					return BSC_OPTIMIZATION;
				case 3:
					return RNC_OPTIMIZATION;
				case 4:
					return MISC_OPTIMIZATION;
			}
			return VERSION_OPTIMIZATION;
		}
		
		public String toString() {
			
			switch (this)
			{
				case BSC_OPTIMIZATION:
					return "Bsc Optimization";
				case RNC_OPTIMIZATION:
					return "Rnc Optimization";
				case MISC_OPTIMIZATION:
					return "Misc Optimization";
			default:
				break;
			}
			return "Version Optimization";
		}
	}
	
	// enum is sorted except NONE
	public enum CoreElementFunctionalRole {GGSN(0), HLR(1), MGW(2), MME(3), MSS(4), PGW(5), SGSN(6), SGW(7), SoftSwitch(8), STP(9), ATS(10), SE(11), SBS(12), PCRF(13), UIM(14), TRC(15), DRA(16), MRS(17), UPORTAL(18), NONE(-1);
		
		private int value;
		
		CoreElementFunctionalRole(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static CoreElementFunctionalRole fromInt(int value) {
			switch (value)
			{
				case 0:
					return GGSN;
				case 1:
					return HLR;
				case 2:
					return MGW;
				case 3:
					return MME;
				case 4:
					return MSS;
				case 5:
					return PGW;
				case 6:
					return SGSN;
				case 7:
					return SGW;
				case 8:
					return SoftSwitch;
				case 9:
					return STP;
				case 10:
					return ATS;
				case 11:
					return SE;
				case 12:
					return SBS;
				case 13:
					return PCRF;
				case 14:
					return UIM;
				case 15:
					return TRC;
				case 16:
					return DRA;
				case 17:
					return MRS;
				case 18:
					return UPORTAL;
				default:
					return NONE;
			}
		}
		
		public static CoreElementFunctionalRole fromString(String value) {
			if(value.equalsIgnoreCase("SGSN"))
				return SGSN;
			if(value.equalsIgnoreCase("GGSN"))
				return GGSN;
			if(value.equalsIgnoreCase("MSS"))
				return MSS;
			if(value.equalsIgnoreCase("MGW"))
				return MGW;
			if(value.equalsIgnoreCase("HLR"))
				return HLR;
			if(value.equalsIgnoreCase("STP"))
				return STP;
			if(value.equalsIgnoreCase("MME"))
				return MME;
			if(value.equalsIgnoreCase("PGW"))
				return PGW;
			if(value.equalsIgnoreCase("SOFTSWITCH"))
				return SoftSwitch;
			if(value.equalsIgnoreCase("SGW"))
				return SGW;
			if(value.equalsIgnoreCase("ATS"))
				return ATS;
			if(value.equalsIgnoreCase("SE"))
				return SE;
			if(value.equalsIgnoreCase("SBS"))
				return SBS;
			if(value.equalsIgnoreCase("PCRF"))
				return PCRF;
			if(value.equalsIgnoreCase("UIM"))
				return UIM;
			if(value.equalsIgnoreCase("TRC"))
				return TRC;
			if(value.equalsIgnoreCase("DRA"))
				return DRA;
			if(value.equalsIgnoreCase("MRS"))
				return MRS;
			if(value.equalsIgnoreCase("UPORTAL"))
				return UPORTAL;
			return NONE;
		}
		
		public static CoreElementFunctionalRole[] getValues() {
			return new CoreElementFunctionalRole[] { SGSN, GGSN, MSS, MGW, HLR, STP, MME, PGW, SGW, SoftSwitch, ATS, SE, SBS, PCRF, UIM, TRC, DRA, MRS, UPORTAL };
		}
		
		public String toString() {
			switch (this)
			{
				case SGSN:
					return "SGSN";
				case GGSN:
					return "GGSN";
				case MSS:
					return "MSS";
				case MGW:
					return "MGW";
				case HLR:
					return "HLR";
				case STP:
					return "STP";
				case MME:
					return "MME";
				case PGW:
					return "PGW";
				case SGW:
					return "SGW";
				case SoftSwitch:
					return "SOFTSWITCH";
				case ATS:
					return "ATS";
				case SE:
					return "SE";
				case SBS:	
					return "SBS";
				case PCRF:
					return "PCRF";
				case UIM:
					return "UIM";
				case TRC:
					return "TRC";
				case DRA:
					return "DRA";
				case MRS:
					return "MRS";
				case UPORTAL:
					return "UPORTAL";
			default:
				break;
			}
			return "NONE";
		}}
	
	public enum CellTechnology {
		
		NONE(-1), GSM(1), UMTS(2), LTE(3);
		
		private int value;
		
		private CellTechnology(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static CellTechnology fromInt(int value) {
			switch (value)
			{
				case 1:
					return GSM;
				case 2:
					return UMTS;
				case 3:
					return LTE;
					
				default:
					return NONE;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case GSM:
					return "GSM";
				case UMTS:
					return "UMTS";
				case LTE:
					return "LTE";
				default:
					return "<NONE>";
					
			}
		}
		
		public PossibleNodeType toPossibleNodeType() {
			switch (this)
			{
				case GSM:
					return PossibleNodeType.GSM_CELL;
				case UMTS:
					return PossibleNodeType.ThreeGCell;
				case LTE:
					return PossibleNodeType.LTE_CELL;
				default:
					break;
			}
			return null;
		}
		
		public static CellTechnology valueOf(PossibleNodeType node) {
			
			switch (node)
			{
				case GSM_CELL:
					return GSM;
				case ThreeGCell:
					return UMTS;
				case LTE_CELL:
					return LTE;
				default:
					break;
			}
			return null;
		}
	}
	
	public enum SignalFlowDirection {
		
		UNI(1), BI(2);
		
		private int value;
		
		SignalFlowDirection(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static SignalFlowDirection fromInt(int value) {
			
			switch (value)
			{
				case 1:
					return UNI;
				case 2:
					return BI;
					
			}
			return UNI;
		}
		
		public String toString() {
			
			switch (this)
			{
				case UNI:
					return "Unidirectional";
				case BI:
					return "Bidirectional";
					
			}
			return "Unidirectional";
		}
	}
	/**
	 * Logical circuit model is a generic model used for tunnel, pseudoNode,...
	 */
	public enum LogicalCircuitType {
		
		UNKNOWN(-1), TUNNEL(1);
		
		private int value;
		
		private LogicalCircuitType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static LogicalCircuitType fromInt(int value) {
			switch (value)
			{
				case 1:
					return TUNNEL;
					
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case TUNNEL:
					return "Tunnel";
				default:
					return "Unknown";
					
			}
		}
	}
	/**
	 * Interface type in the logical circuit hops
	 */
	public enum InterfaceTypeForCircuit {
		
		UNKNOWN(-1), PHYSICALINTERFACE(1), MANAGEMENTINTERFACE(2), LOGICALINTERFACE(3), SUBINTERFACE(4);
		
		private int value;
		
		private InterfaceTypeForCircuit(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static InterfaceTypeForCircuit fromInt(int value) {
			switch (value)
			{
				case 1:
					return PHYSICALINTERFACE;
				case 2:
					return MANAGEMENTINTERFACE;
				case 3:
					return LOGICALINTERFACE;
				case 4:
					return SUBINTERFACE;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case PHYSICALINTERFACE:
					return "PhysicalInterface";
				case MANAGEMENTINTERFACE:
					return "ManagementInterface";
				case LOGICALINTERFACE:
					return "LogicalInterface";
				case SUBINTERFACE:
					return "SubInterface";
				default:
					return "Unknown";
					
			}
		}
	}
	
	public enum TunnelType {
		LSP, STATIC, ASON, ELINE;
		public String toString() {
			switch (this)
			{
				case LSP:
					return "LSP";
				case STATIC:
					return "Static";
				case ELINE:
					return "E-Line";
				default :
					return "ASON";
			}
		}
		public static List<TunnelType> getListOfValues() {
			List<TunnelType> types = new ArrayList<TunnelType>();
			for(TunnelType tunnelType : TunnelType.values())
			{
				types.add(tunnelType);
			}
			return types;
		}
	};
		public enum MATCHED_TELLABS {
	    Matched (0),
	    Mismatch (1),
	    NotFoundInTellabs (2),
	    LocationMismatch (3),
	    BandWidthMismatch (4),
	    MissingSupplierRef(5),
	    NullBandwidthRequested(6);
	    private final int index;   

	    MATCHED_TELLABS(int index) {
	        this.index = index;
	    }

	    public int getValue() { 
	        return index; 
	    }
	    
	    public static String getStringValue(int i){
	    	if (i==0)
	    		return "Matched";
	    	else if(i == 1)
	    		return "Mismatched";
	    	else if (i == 2)
	    		return "FoundInCramer";
	    	else if(i == 3)
	    		return "LocationMismatch";
	    	else if(i == 4)
	    		return "BandwidthMismatch";
	    	else if(i == 5)
	    		return "Null Supplier Reference In Cramer";
	    	else 
	    		return "Null Bandwidth In Cramer";
	    }
	}
	
	public enum MATCHED {
	    Matched (0),
	    FoundInNEP (1),
	    FoundInOss (2);
	    
	    private final int index;   

	    MATCHED(int index) {
	        this.index = index;
	    }

	    public int getValue() { 
	        return index; 
	    }
	    
	    public static String getStringValue(int i){
	    	if (i==0)
	    		return "Matched";
	    	else if(i == 1)
	    		return "FoundInCramer";
	    	else
	    		return "FoundInLive";
	    }
	}
	
	public enum MATCHED_E1 {
	    Matched (0),
	    FoundInCramer (1),
	    FoundInLiveNetwork (2),
	    MismatchedE1Count (3),
	    MissingLiveNodeName (4),
	    MissingSupplierRef(5),
	    NullBandwidthRequested(6);
	    private final int index;   

	    MATCHED_E1(int index) {
	        this.index = index;
	    }

	    public int getValue() { 
	        return index; 
	    }
	    
	    public static String getStringValue(int i){
	    	if (i==0)
	    		return "Matched";
	    	else if(i == 1)
	    		return "FoundInCramer";
	    	else if (i == 2)
	    		return "FoundInLive";
	    	else if(i == 3)
	    		return "Mismatched E1 Count";
	    	else if(i == 4)
	    		return "MissingLiveNodeName";
	    	else if(i == 5)
	    		return "Empty Supplier Reference";
	    	else 
	    		return "Null Bandwidth Requested";
	    }
	}
	
	public enum MATCHED_BT {
	    Matched (0),
	    FoundInCramer (1),
	    FoundInLiveNetwork (2),
	    LocationMismatch (3),
	    BandWidthMismatch (4),
	    MissingSupplierRef(5),
	    NullBandwidthRequested(6),
	    FoundInCramerPlanned (7),
	    FoundInCramerService (8);
	    private final int index;   

	    MATCHED_BT(int index) {
	        this.index = index;
	    }

	    public int getValue() { 
	        return index; 
	    }
	    
	    public static String getStringValue(int i){
	    	if (i==0)
	    		return "Matched";
	    	else if(i == 1)
	    		return "FoundInCramer";
	    	else if (i == 2)
	    		return "FoundInLive";
	    	else if(i == 3)
	    		return "LocationMismatch";
	    	else if(i == 4)
	    		return "BandwidthMismatch";
	    	else if(i == 5)
	    		return "Null Supplier Reference In Cramer";
	    	else if(i == 7)
	    		return "FoundInCramer Planned";
	    	else if(i == 8)
	    		return "FoundInCramer In Service";
	    	else 
	    		return "Null Bandwidth In Cramer";
	    }
	}
	
	public enum MATCHED_BTS_NB_Parent {
	    Matched (0),
	    Mismatch (1),
	    ParentMissingInCramer (2),
	    LiveNodeNameMissing (3),
	    NodeNotFoundInLive (4);
	  
	    private final int index;   

	    MATCHED_BTS_NB_Parent(int index) {
	        this.index = index;
	    }

	    public int getValue() { 
	        return index; 
	    }
	    
	    public static String getStringValue(int i){
	    	if (i==0)
	    		return "Matched";
	    	else if(i == 1)
	    		return "Mismatched";
	    	else if (i == 2)
	    		return "Parent Missing in Cramer";	    
	    	else 
	    		return "NotFoundinLive";
	    }

	}
	
	public enum MATCHED_NSN {
	    IP_Matched (0),
	    IP_FoundInNEP (1),
	    IP_FoundInOss (2),
	    TDM_Matched (3),
	    TDM_FoundInNEP (4),
	    TDM_FoundInOss (5);
	    private final int index;   

	    MATCHED_NSN(int index) {
	        this.index = index;
	    }

	    public int getValue() { 
	        return index; 
	    }
	    
	    public static String getStringValue(int i){
	    	if (i==0)
	    		return "IP_Matched";
	    	else if(i == 1)
	    		return "IP_Found In Cramer";
	    	else if (i == 2)
	    		return "IP_Found In OSS";
	    	else if(i == 3)
	    		return "TDM_Matched";
	    	else if (i == 4)
	    		return "TDM_Found In Cramer";
	    	else 
	    		return "TDM_Found In OSS";
	    }

	}
	
	public enum UsedTechnology {
		TwoG, ThreeG, FourG;
		
		public String toString() {
			switch (this)
			{
				case TwoG:
					return "2G";
				case ThreeG:
					return "3G";
				case FourG:
					return "4G";
					
				default:
					break;
			}
			
			return super.toString();
		}
		
		public static UsedTechnology getValue(String value){
			if(value.equals(TwoG.toString()))
				return TwoG;
			if(value.equals(ThreeG.toString()))
				return ThreeG;
			if(value.equals(FourG.toString()))
				return FourG;
			return TwoG;
		}
	}
	
	
	public enum LogicalInterfaceType {
		
		LOOPBACK(1), L3_VLAN(2), PORTCHANNEL(3), TUNNEL(4), L2_VLAN(5), ETHERNET_TRUNK(6), IP_TRUNK(7), MP_GROUP(8), BDI(9), DIALER(10), LAG(11), SERVICE(12), SYSTEM(13), VIRTUAL_ETHERNET(14), RING(15),CPOS_Trunk(16),Global_MP_Group (17);
		
		private int value;
		
		LogicalInterfaceType(int value) {
			this.value = value;
		}
		
		// the identifierMethod
		public int toInt() {
			return value;
		}
		
		// the valueOfMethod
		public static LogicalInterfaceType fromInt(int value) {
			switch (value)
			{
				case 1:
					return LOOPBACK;
				case 2:
					return L3_VLAN;
				case 3:
					return PORTCHANNEL;
				case 4:
					return TUNNEL;
				case 5:
					return L2_VLAN;
				case 6:
					return ETHERNET_TRUNK;
				case 7:
					return IP_TRUNK;
				case 8:
					return MP_GROUP;
				case 9:
					return BDI;
				case 10:
					return DIALER;
				case 11:
					return LAG;
				case 12:
					return SERVICE;
				case 13:
					return SYSTEM;
				case 14:
					return VIRTUAL_ETHERNET;
				case 15:
					return RING;
				case 16:
					return CPOS_Trunk;
				case 17:
					return Global_MP_Group;
				default:
					return LOOPBACK;
			}
		}
		
		public static LogicalInterfaceType fromString(String value) {
			if(value.equalsIgnoreCase("Loopback"))
				return LOOPBACK;
			else if(value.equalsIgnoreCase("L3_Vlan"))
				return L3_VLAN;
			else if(value.equalsIgnoreCase("PortChannel"))
				return PORTCHANNEL;
			else if(value.equalsIgnoreCase("Tunnel"))
				return TUNNEL;
			else if(value.equalsIgnoreCase("L2_Vlan"))
				return L2_VLAN;
			else if(value.equalsIgnoreCase("Eth-Trunk"))
				return ETHERNET_TRUNK;
			else if(value.equalsIgnoreCase("IP-Trunk"))
				return IP_TRUNK;
			else if(value.equalsIgnoreCase("MP-Group"))
				return MP_GROUP;
			else if(value.equalsIgnoreCase(BDI.toString()))
				return BDI;
			else if(value.equalsIgnoreCase(DIALER.toString()))
				return DIALER;
			else if(value.equalsIgnoreCase(LAG.toString()))
				return LAG;
			else if(value.equalsIgnoreCase(SERVICE.toString()))
				return SERVICE;
			else if(value.equalsIgnoreCase("System"))
				return LogicalInterfaceType.SYSTEM;
			else if(value.equalsIgnoreCase("Virtual-Ethernet"))
				return LogicalInterfaceType.VIRTUAL_ETHERNET;
			else if(value.equalsIgnoreCase("Ring"))
				return LogicalInterfaceType.RING;
			else if(value.equalsIgnoreCase("CPOS-Trunk"))
				return LogicalInterfaceType.CPOS_Trunk;
			else if(value.equalsIgnoreCase("Global-Mp-Group"))
				return LogicalInterfaceType.Global_MP_Group;
			else
				return LOOPBACK;
		}
		
		public String toString() {
			switch (this)
			{
				case LOOPBACK:
					return "Loopback";
				case L3_VLAN:
					return "L3_Vlan";
				case PORTCHANNEL:
					return "PortChannel";
				case TUNNEL:
					return "Tunnel";
				case L2_VLAN:
					return "L2_Vlan";
				case ETHERNET_TRUNK:
					return "Eth-Trunk";
				case IP_TRUNK:
					return "IP-Trunk";
				case MP_GROUP:
					return "MP-Group";
				case BDI:
					return "Bridging Domain Interface";
				case DIALER:
					return "Dialer";
				case LAG:
					return "LAG";
				case SERVICE:
					return "SERVICE";
				case SYSTEM:
					return "SYSTEM";
				case VIRTUAL_ETHERNET:
					return "Virtual-Ethernet";
				case RING:
					return "Ring Interface";
				case CPOS_Trunk:
					return "CPOS-Trunk";
				case Global_MP_Group:
					return "Global-Mp-Group";
			}
			return "";
		}

		public boolean isVlan() {
			if(this.equals(L3_VLAN) || this.equals(L2_VLAN))
	        	return true;
	        return false;
        }

		public boolean isPortchannel() {
			if(this.equals(PORTCHANNEL) || this.equals(IP_TRUNK) || this.equals(ETHERNET_TRUNK) || this.equals(MP_GROUP)|| this.equals(LAG)|| this.equals(SERVICE))
	        	return true;
	        return false;
        }

		public static LogicalInterfaceType[] values(ManufacturerValue manufacturer) {
			
			List<LogicalInterfaceType> values = new ArrayList<LogicalInterfaceType>(Arrays.asList(LogicalInterfaceType.values()));
			
			if(!(manufacturer != null && (ManufacturerValue.Alcatel.equals(manufacturer) || ManufacturerValue.ALU.equals(manufacturer) || ManufacturerValue.Alcatel_Lucent.equals(manufacturer))))
			{
				values.remove(LAG);
				values.remove(SYSTEM);
			}
			if(!(manufacturer != null && (ManufacturerValue.Huawei.equals(manufacturer))))
			{
				values.remove(CPOS_Trunk);
				values.remove(Global_MP_Group);
			}
			
			return values.toArray(new LogicalInterfaceType[0]);
		}
	}
	
	public enum DimensioningType
	{
		STATISTICAL,BOARD
	}
	
	
	public enum SpuType
	{
		SPUa, SPUb, MPUa, MPUb, UNKNOWN;
		
		public static SpuType valueOfString(String value) {
			try
			{
				return valueOf(value);
			}
			catch(Exception e)
			{
				return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case SPUa:
					return "SPUa";
				case SPUb:
					return "SPUb";
				case MPUa:
					return "MPUa";
				case MPUb:
					return "MPUb";
			default:
				break;
			}
			return "";
		}
	}

	
	public enum ChannelType {
		
		BCCH(1), GSM(2), GPRS(3), EDGE(4), GPRS_EDGE(5), shared(6) ;
		
		@SuppressWarnings("unused")
		private int value;
		
		// the identifierMethod
		ChannelType(int value) {
			this.value = value;
		}
		
		// the valueOfMethod
		public static ChannelType fromInt(int value) {
			switch (value)
			{
				case 1:
					return BCCH;
				case 2:
					return GSM;
				case 3: 
					return GPRS;
				case 4: 
					return EDGE;
				case 5:
					return GPRS_EDGE;
				case 6:
					return shared; 
				default:
					return shared;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case BCCH:
					return "BCCH";
				case GSM:
					return "GSM";
				case GPRS:
					return "GPRS";
				case EDGE:
					return "EDGE";
				case GPRS_EDGE:
					return "GPRS_EDGE";
				case shared:
					return "shared";
			}
			return "shared";
		}
		
		public static List<ChannelType> getValues(){
			List<ChannelType> list = new ArrayList<UserTypes.ChannelType>();
			list.add(EDGE);
			list.add(GPRS_EDGE);
			list.add(shared);
			list.add(BCCH);
			list.add(GPRS);
			list.add(GSM);
			return list;
		}
		
	}
	
	public enum Duplex {
		
		FDD(1), TDD(2), FDD_TDD(3);
		
		@SuppressWarnings("unused")
		private int value;
		
		// the identifierMethod
		Duplex(int value) {
			this.value = value;
		}
		
		// the valueOfMethod
		public static Duplex fromInt(int value) {
			switch (value)
			{
				case 1:
					return FDD;
				case 2:
					return TDD;
				case 3: 
					return FDD_TDD;
				default:
					return FDD_TDD;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case FDD:
					return "FDD";
				case TDD:
					return "TDD";
				case FDD_TDD:
					return "FDD/TDD";

			}
			return "FDD/TDD";
		}
		
		public static List<Duplex> getValues(){
			List<Duplex> list = new ArrayList<UserTypes.Duplex>();
			list.add(FDD);
			list.add(TDD);
			list.add(FDD_TDD);
			return list;
		}
		
	}
	
	public enum PsTechnology {
		
		R99(1), HSPA(2), shared(3);
		
		@SuppressWarnings("unused")
		private int value;
		
		// the identifierMethod
		PsTechnology(int value) {
			this.value = value;
		}
		
		// the valueOfMethod
		public static PsTechnology fromInt(int value) {
			switch (value)
			{
				case 1:
					return R99;
				case 2:
					return HSPA;
				case 3: 
					return shared;
				default:
					return shared;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case R99:
					return "R99";
				case HSPA:
					return "HSPA";
				case shared:
					return "shared";

			}
			return "shared";
		}
		
		public static List<PsTechnology> getValues(){
			List<PsTechnology> list = new ArrayList<UserTypes.PsTechnology>();
			list.add(R99);
			list.add(HSPA);
			list.add(shared);
			return list;
		}
		
	}

	public enum CircuitRevisionStatus
	{
		PENDING, ACTIVE;
		
		public static CircuitRevisionStatus fromString(String value) {
			if(value.equalsIgnoreCase("Pending"))
				return PENDING;
			else if(value.equalsIgnoreCase("Active"))
				return ACTIVE;
			return PENDING;
		}
		
		public String toString() {
			switch (this)
			{
				case PENDING:
					return "Pending";
				case ACTIVE:
					return "Active";
			}
			return "";
		}
	}
	public enum DimensioningMethod
	{
		RNC, Cell;
		
		public static DimensioningMethod valueOfString(String value) {
			try
			{
				return valueOf(value);
			}
			catch(Exception e)
			{
				
			}
			
			return RNC;
		}
		
		public String toString() {
			switch (this)
			{
				case RNC:
					return "RNC";
				case Cell:
					return "Cell";
			}
			return "";
		}
	}
	
	public enum RanInterfaceTransmissionTechnology 
	{
		IP, TDM, ATM ,FR, IPOE; 
	}
	
	public enum FailureLevel
	{
		Full, Partial, Unknown;
		
		public static FailureLevel valueOfString(String value) {
			try
			{
				return valueOf(value);
			}
			catch(Exception e)
			{
				
			}
			
			return Full;
		}
		
		public String toString() {
			switch (this)
			{
				case Full:
					return "Full";
				case Partial:
					return "Partial";
				case Unknown:
					return "Unknown";
			}
			return "";
		}
	}
	
	public static enum OperandType {
		Auto_Install, Necessary;
		
		public static OperandType valueOfString(String value) {
			try
			{
				return valueOf(value);
			}
			catch(Exception e)
			{
				
			}
			
			return Auto_Install;
		}
		
		public String toString(){
			switch (this)
			{
				case Auto_Install:
					return "Auto_Install";
				case Necessary:
					return "Necessary";
			}
			return "";
		}
	};
	
	public static enum Operands {
		and, or;
		
		public static Operands valueOfString(String value) {
			try
			{
				return valueOf(value);
			}
			catch(Exception e)
			{
				
			}
			
			return and;
		}
		
		public String toString(){
			switch (this)
			{
				case and:
					return "and";
				case or:
					return "or";
			}
			return "";
		}
	};
	
	
	public static enum PortAngle {
		_0(1), _90(2), _180(3), _270(4);
		
		private int value;
		
		PortAngle(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public String toString() {
			switch (this)
			{
				case _0:
					return "0";
				case _90:
					return "90";
				case _180:
					return "180";
				case _270:
					return "270";
			}
			return "0";
		}

	};

	public static enum PhysicalInterfaceAssociationType {
		
		PHYSICALINTERFACE, SUBINTERFACE, PHYSICAL_SUBINTERFACE;
		
		public static PhysicalInterfaceAssociationType valueOfString(String value) {
			try
			{
				return valueOf(value);
			}
			catch(Exception e)
			{
				
			}
			return PHYSICALINTERFACE;
		}
		public String toString() {
			switch (this)
			{
				case PHYSICALINTERFACE:
					return "PHYSICALINTERFACE";
				case SUBINTERFACE:
					return "SUBINTERFACE";
				case PHYSICAL_SUBINTERFACE:
					return "PHYSICAL_SUBINTERFACE";
			}
			return "";
		}
		
		public boolean isForPhysical(){
			if(this.equals(PHYSICALINTERFACE) || this.equals(PHYSICAL_SUBINTERFACE))
				return true;
			return false;
		}
		
		public boolean isForSubInterface(){
			if(this.equals(SUBINTERFACE) || this.equals(PHYSICAL_SUBINTERFACE))
				return true;
			return false;
		}
	}
	
	public enum ProbableCause {
		
		SINGLEPOINTOFFAILURE(1), TRANSMISSIONLINKDOWN(2), PHYSICALPORTDOWN(3), BOARDDOWN(4), UNKNOWN(5);
		
		@SuppressWarnings("unused")
		private int value;
		
		// the identifierMethod
		ProbableCause(int value) {
			this.value = value;
		}
		
		// the valueOfMethod
		public static ProbableCause fromInt(int value) {
			switch (value)
			{
				case 1:
					return SINGLEPOINTOFFAILURE;
				case 2:
					return TRANSMISSIONLINKDOWN;
				case 3:
					return PHYSICALPORTDOWN;
				case 4:
					return BOARDDOWN;
				default:
					return UNKNOWN;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case SINGLEPOINTOFFAILURE:
					return "Single point of failure";
				case TRANSMISSIONLINKDOWN:
					return "Link down";
				case PHYSICALPORTDOWN:
					return "Physical port down";
				case BOARDDOWN:
					return "Board down";
				case UNKNOWN:
					return "Unknown";
			}
			return "Unknown";
		}
		
	}
	
	public enum FailuresCategory {
		
		TRANSMISSIONLINK(1), NE(2), NODEINTERFACE(3), BOARD(4), SITE(5);
		
		@SuppressWarnings("unused")
		private int value;
		
		// the identifierMethod
		FailuresCategory(int value) {
			this.value = value;
		}
		
		// the valueOfMethod
		public static FailuresCategory fromInt(int value) {
			switch (value)
			{
				case 1:
					return TRANSMISSIONLINK;
				case 2:
					return NE;
				case 3:
					return NODEINTERFACE;
				case 4:
					return BOARD;
				case 5:
					return SITE;
				default:
					return TRANSMISSIONLINK;
			}
		}
		
		public static FailuresCategory valueOfString(String category) {
			if(TRANSMISSIONLINK.toString().equalsIgnoreCase(category))
				return TRANSMISSIONLINK;
			else if(NE.toString().equalsIgnoreCase(category))
				return NE;
			else if(NODEINTERFACE.toString().equalsIgnoreCase(category))
				return NODEINTERFACE;
			else if(BOARD.toString().equalsIgnoreCase(category))
				return BOARD;
			else if(SITE.toString().equalsIgnoreCase(category))
				return SITE;
			return null;
		}
		
		public String toString() {
			switch (this)
			{
				case TRANSMISSIONLINK:
					return "TRANSMISSIONLINK";
				case NE:
					return "NE";
				case NODEINTERFACE:
					return "NODEINTERFACE";
				case BOARD:
					return "BOARD";
				case SITE:
					return "SITE";
			}
			return "Transmission Link";
		}
	}

		public enum OpexChartScenarios {one,two,three,four,five;
	public String toString() {

    	switch (this)
    	{
    		case one:
    			return "1";
    		case two:
    			return "2";
    		case three:
    			return "3";
    		case four:
    			return "4";
    		case five:
    		    return "5";
    	}
		return "UNKNOWN";
	}	
	
	public enum OPEX_CHARTS {
		MediumTypeChart(0),
		PlannedOpexChart(1),
		GlobalOpexChart(2);
		
		private final int index;   

		OPEX_CHARTS(int index) {
	        this.index = index;
	    }

	    public int getValue() { 
	        return index; 
	    }
	}
};

	public enum CM4TrLinkBillItemsSource {
		NEP_INTERNAL, NEP, UNKNOWN
	};
	
	public enum CM4TrLinkBillItemsHistoryStatus {
		NEW, HISTORY
	};
	
/*	public enum CM4TrLinkBillItemsMeduimType {
		BTRBS, BTMEASEAST, MLL, THUS, CW, NTL, KCOM, BtRbsRpcInfrastructure, BTRPC, BTISI, BTEAC, BTCSI, BTDAN, VIRGINMEDIA, BTMEASWEST;
		public String toString() {
			
			switch (this)
			{
				case BTRBS:
					return "BT RBS";
				case BTMEASEAST:
					return "BT MEASEAST";
				case MLL:
					return "MLL";
				case THUS:
					return "THUS";
				case CW:
					return "CW";
				case NTL:
					return "NTL";
				case KCOM:
					return "KCOM";
				case BtRbsRpcInfrastructure:
					return "BtRbsRpcInfrastructure";
				case BTRPC:
					return "BTRPC";
				case BTISI:
					return "BTISI";
				case BTCSI:
					return "BTCSI";
				case BTEAC:
					return "BTEAC";
				case BTDAN:
					return "BTDAN";
				case VIRGINMEDIA:
					return "VIRGINMEDIA";
				case BTMEASWEST:
					return "BTMEASWEST";
			}
			
			return "UNKNOWN";
		}
	};*/
	
	public enum OpexCostMatrixDistanceRange {
		METRO, R15, R35, R75, R150, R300, R301;
		public String toString() {
			
			switch (this)
			{
				case METRO:
					return "Metor";
				case R15:
					return "0 - 15 Km";
				case R35:
					return "16 - 35 Km";
				case R75:
					return "36 - 75 Km";
				case R150:
					return "36 - 150 Km";
				case R300:
					return "151 - 300 Km";
				case R301:
					return "301 Km+";
			}
			return "UNKNOWN";
		}
	};
	
	public enum DemandType {
		ACTUAL, PLANNED;
		
		public String toString() {
			switch (this)
			{
				case ACTUAL:
					return "Actual";
				case PLANNED:
					return "Planned";				
			}
			return "";
		}
	}

	public enum AllowProtectPortConnection {
		Yes("Yes"), No("No");
		@SuppressWarnings("unused")
		private String value;
		
		// the identifierMethod
		AllowProtectPortConnection(String value) {
			this.value = value;
		}
	};
	
	public enum PortectionType {
		BoardProectection("BoardProectection"), PortProtection("PortProtection");
		
		@SuppressWarnings("unused")
		private String value;
				
		// the identifierMethod
		PortectionType(String value) {
			this.value = value;
		}
	};
	
	public enum ServiceInstanceType {
		Ethernet, Trunk;
		
		public static ServiceInstanceType fromString(String value) {
			
			if(value.equalsIgnoreCase(Ethernet.toString()))
				return Ethernet;
			else if(value.equalsIgnoreCase(Trunk.toString()))
				return Trunk;
			else
				return null;
			
		}

		public String toString() {
			switch (this)
			{
				case Ethernet:
					return "Ethernet";
				case Trunk:
					return "Trunk";
			}
			return "";
		}
	}
	
	public enum Encapsulation {
		untagged, priorityTagged, dot1qAny, dot1q, defaultEncapsulation, qinq;
		
		public static Encapsulation fromString(String value) {
			
			if(value.equals(untagged.toString()))
				return untagged;
			else if(value.equals(priorityTagged.toString()))
				return priorityTagged;
			else if(value.equals(dot1qAny.toString()))
				return dot1qAny;
			else if(value.equals(dot1q.toString()))
				return dot1q;
			else if(value.equals(defaultEncapsulation.toString()))
				return defaultEncapsulation;
			else if(value.equals(qinq.toString()))
				return qinq;
			else
				return null;
			
		}

		public String toString() {
			switch (this)
			{
				case untagged:
					return "untagged";
				case priorityTagged:
					return "priority-tagged";
				case dot1qAny:
					return "dot1q any";
				case dot1q:
					return "dot1q";
				case defaultEncapsulation:
					return "default";
				case qinq:
					return "qinq";
			}
			
			return "default";
		}
	}
	
	public enum ElementState {
		NONE, UNDER_MODIFICATION, UNDER_APPLICATION;
	}

	public enum CommunicationProtocol {
		Telnet("TelNet"), SSH("SSH"), SSH2("SSH2");
		
		@SuppressWarnings("unused")
		private String value;
		
		// the identifierMethod
		CommunicationProtocol(String value) {
			this.value = value;
		}
	};
	
	public enum SystemTimeoutUnit{ Hour, Minute}
	
	
	public enum SiteAdditionalInfo{
		JVCO,POSTCODE,COUNTY,TOWN,ADDRESS2,EvenFlowStatus,STREET,BTEXCHANGE,TXMEDIUM,PLANNEDTXMEDIUM,FORECASTEDDATE;
		public String toString() {

			switch (this)
			{
			case JVCO:
				return "JVCO";
			case POSTCODE:
				return "Post Code";
			case COUNTY:
				return "County";
			case TOWN:
				return "Town";
			case ADDRESS2:
				return "Address2";
			case EvenFlowStatus:
				return "EvenFlowStatus";
			case STREET:
				return "street";
			case BTEXCHANGE:
				return "BT Exchange";
			case TXMEDIUM:
				return "txMedium";
			case PLANNEDTXMEDIUM:
				return "plannedTxMedium";
			case FORECASTEDDATE:
				return "Forecasted Date";
			}
			return "UNKNOWN";
		}
	}
	
	public enum IPType {
		Private(1), Public(2);
		private int value;
		
		IPType(int value) {
			this.value = value;
		}
		
		public int toInt() {
			return value;
		}
		
		public static IPType fromInt(int value) {
			switch (value)
			{
				case 1:
					return Private;
				case 2:
					return Public;
				default:
					return null;
			}
		}
		
		public String toString() {
			switch (this)
			{
				case Private:
					return "Private";
				case Public:
					return "Public";
					
			}
			return "";
		}
	}
	
	public enum OspParentType{
		MSAN, MDU, CABINET, MDF, ODF, OPTICALSPLITTER,AP,EXCHANGE;
		
		public static OspParentType valueOfString(String type){			
			if(type!=null && !type.isEmpty()){
				if(type.equalsIgnoreCase(OspParentType.MSAN.toString()))
					return MSAN;
				if(type.equalsIgnoreCase(OspParentType.MDU.toString()))
					return MDU;
				if(type.equalsIgnoreCase(OspParentType.CABINET.toString()))
					return CABINET;
				if(type.equalsIgnoreCase(OspParentType.MDF.toString()))
					return MDF;
				if(type.equalsIgnoreCase(OspParentType.ODF.toString()))
					return ODF;
				if(type.equalsIgnoreCase(OspParentType.OPTICALSPLITTER.toString()))
					return OPTICALSPLITTER;
				if(type.equalsIgnoreCase(OspParentType.AP.toString()))
					return AP;
				if(type.equalsIgnoreCase(OspParentType.EXCHANGE.toString()))
					return EXCHANGE;
				return valueOf(type);
			}
			return null;
		}
		
		public String toString(){
			switch (this)
			{
				case MSAN:
					return "MSAN";
				case MDU:
					return "MDU";
				case CABINET:
					return "Cabinet";
				case MDF:
					return "MDF";
				case ODF:
					return "ODF";
				case OPTICALSPLITTER:
					return "Optical Splitter";
				case AP:
					return "AP";
				case EXCHANGE:
					return "Exchange";					
			}
			return "";
		}
	}
	
	public enum IPDataSource {
		NEP_IPData, IPPool_IPData, NgoossIpManagement_IPData, Adsl_IPData, Ill_IPData, PublicIpPrefix_IPData, DhcpIp_IPData;
		
		public String toString(){
			switch (this)
			{
				case NEP_IPData:
					return "NEP_IPData";
				case IPPool_IPData:
					return "IP Pool";
				case NgoossIpManagement_IPData:
					return "NGOOSS Ip Management";
				case Adsl_IPData:
					return "ADSL";
				case Ill_IPData:
					return "ILL";
				case PublicIpPrefix_IPData:
					return "Public IP Prefix";
				case DhcpIp_IPData:
					return "DHCP IP";
			}
			return "";
		}
		
		public boolean isStaticIPData() {
			switch (this)
			{
				case NgoossIpManagement_IPData:
				case Adsl_IPData:
				case Ill_IPData:
				case PublicIpPrefix_IPData:
				case DhcpIp_IPData:
					return true;
				default:
					return false;
			}
		}
	}
	
	public enum NodeDomain {
		CORE, FIX, GENERIC, IP, OSP, RAN, RAN_PASSIVE, TRANSPORT, TRANSPORT_PASSIVE, MW, WDM, SDH, UNKNOWN;
		public String toString() {
			return this.name();
		}

		public static NodeDomain getNodeDomain(PossibleNodeType type) {
			switch (type) {
			case COREELEMENT:
			case IPCLK:
			case MSC:
			case SGW:
			case SGSN:
			case GGSN:
			case MFS:
			case TRAU:
			case MSS:
			case MGW:
			case MME:
			case TAC:
			case HLR:
			case CGP:
			case HSS:
			case PGW:
				return CORE;
			case Optical_Splitter:
			case MDU:
			case ONT:
			case MultiTechnologyAccess:
			case XDSL_BOX:
			case XDSL_SPLITTER:
				return FIX;
			case MiscTraffic:
			case Cloud:
				return GENERIC;
			case Router:
			case EthernetSwitch:
				return IP;
			case SpliceModule:
				return OSP;
			case BTS:
			case BSC:
			case NodeB:
			case eNodeB:
			case RNC:
			case RanBs:
			case SRanController:
			case TRX:
			case CELL:
			case GSM_CELL:
			case ThreeGCell:
			case LTE_CELL:
				return RAN;
			case AntennaSupport:
			case RadioAntenna:
			case Repeater:
			case Combiner:
			case Splitter:
			case TMA:
			case TMB:
			case Feeder:
			case Jumper:
			case AntennaArm:
			case AntennaSideArm:
				return RAN_PASSIVE;
			case DXX:
			case ATMSwitch:
			case SmartExtension:
				return TRANSPORT;
			case IDU:
				return MW;
			case WDM:
				return WDM;
			case ADM:
				return SDH;
			case DDF:
			case MWANTENNA:
			case FIBER_DISTRIBUTION_FRAME:
			case COPPER_DISTRIBUTION_FRAME:
				return TRANSPORT_PASSIVE;
			default:
				return UNKNOWN;
			}
		}
	}
}



