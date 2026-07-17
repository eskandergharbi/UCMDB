package com.nettom.ace.ucmdb.domain.model.network.mpls;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.catalog.preferences.BandwitdthTechnology;
import com.nettom.ace.ucmdb.domain.model.network.TransmissionLinkVcCfg;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.NodeInterfaceType;

public enum SpeedUnit {
	Kbps,Mbps,Gbps,E1, E2, E3, E4,VC12, VC3, VC4, STM1, STM4, STM16, STM64, STM256;

	public static List <SpeedUnit> getSpeedUnitsByTechnology(BandwitdthTechnology technology){
		List <SpeedUnit> speedUnits = new ArrayList<SpeedUnit>();
		switch (technology) {
			case Ethernet:
				speedUnits.add(SpeedUnit.Mbps);
				speedUnits.add(SpeedUnit.Kbps);
				speedUnits.add(SpeedUnit.Gbps);
				break;
			case PDH:
				speedUnits.add(SpeedUnit.E1);
				speedUnits.add(SpeedUnit.E2);
				speedUnits.add(SpeedUnit.E3);
				speedUnits.add(SpeedUnit.E4);
				break;
			case SDH:
				speedUnits.add(SpeedUnit.STM1);
				speedUnits.add(SpeedUnit.VC12);
				speedUnits.add(SpeedUnit.VC3);
				speedUnits.add(SpeedUnit.VC4);
				speedUnits.add(SpeedUnit.STM4);
				speedUnits.add(SpeedUnit.STM16);
				speedUnits.add(SpeedUnit.STM64);
				speedUnits.add(SpeedUnit.STM256);
				break;
	
			default:
				break;
		}
		return speedUnits;
	}
	
	public static  SpeedUnit valueOfString(String value){
		if(value==null ||value.isEmpty())
			return null;
		if(Kbps.toString().equalsIgnoreCase(value))
			return Kbps;

		if(Mbps.toString().equalsIgnoreCase(value))
			return Mbps;
		
		if(Gbps.toString().equalsIgnoreCase(value))
			return Gbps;

		if(E1.toString().equalsIgnoreCase(value))
			return E1;
		
		if(E2.toString().equalsIgnoreCase(value))
			return E2;
		
		if(E3.toString().equalsIgnoreCase(value))
			return E3;
		
		if(E4.toString().equalsIgnoreCase(value))
			return E4;
		
		if(STM1.toString().equalsIgnoreCase(value))
			return STM1;
		
		if(VC12.toString().equalsIgnoreCase(value))
			return VC12;
		
		if(VC3.toString().equalsIgnoreCase(value))
			return VC3;
		
		if(VC4.toString().equalsIgnoreCase(value))
			return VC4;
		
		if(STM4.toString().equalsIgnoreCase(value))
			return STM4;
		
		if(STM16.toString().equalsIgnoreCase(value))
			return STM16;
		
		if(STM64.toString().equalsIgnoreCase(value))
			return STM64;
		
		if(STM256.toString().equalsIgnoreCase(value))
			return STM256;		
		
		return null;
	}
	public Class<?> getValueClass(){
		switch (this) {
		case Kbps:
		case Mbps :
		case Gbps:
			return Double.class;
		default:
			return Integer.class;
		}
	}
	
	public NodeInterfaceType toNodeInterfaceType(){
		switch(this){
		case E1 :
			return NodeInterfaceType.E1;
		case E2:
			return NodeInterfaceType.E2;
		case E3:
			return NodeInterfaceType.E3;
		case E4 :
			return NodeInterfaceType.E4;
		case STM1:
			return NodeInterfaceType.STM1;
		case STM4:
			return NodeInterfaceType.STM4;
		case STM16:
			return NodeInterfaceType.STM16;
		case STM64:
			return NodeInterfaceType.STM64;
		case STM256:
			return NodeInterfaceType.STM256;
		default:
			break;
		}
		return null;
	}
	
	public Double getUnitToMpbsConversionFactor(){
		switch(this){
		case E1 :
		case E2:
		case E3:
		case E4 :
		case STM1:
		case STM4:
		case STM16:
		case STM64:
		case STM256:
			NodeInterfaceType nodeInterfaceType =toNodeInterfaceType();
			if(nodeInterfaceType!=null)	{
				return nodeInterfaceType.getCapacity();
			}
			return null;
		case VC12:
			return new Double(TransmissionLinkVcCfg.VC12_CAPACITY);
		case  VC3:
			return new Double(TransmissionLinkVcCfg.VC3_CAPACITY);
		case VC4:
			return new Double(TransmissionLinkVcCfg.VC4_CAPACITY);
		case Kbps:
			return new Double((1.0/1024.0));
		case Mbps:
			return 1.0;
		case Gbps:
			return 1024.0;
		}
		return null;
	}
}


