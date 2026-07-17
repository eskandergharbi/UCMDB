package com.nettom.ace.ucmdb.domain.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.UserTypes.RanInterfaceTransmissionTechnology;

public enum InterfacesTypes {
	ABIS, ABISBTS, A, GB, IUB, IUPS, IUR, IUCS, S1MME, S1U, ATER, PB, X2, S1, MC, AU, AUCSU, AC, NC, IUCSC, IUCSU, S11, S10, SGsSv, GS, CD, NB, GRS6D, GNGP, S16, S3, S4, S6A,GR,GC,S5S8, SH, RX,S9,GXC,
	Diameter,SIGTRAN, MGCP, SS7, IUPS_C, IUPS_U, GN;
	public static InterfacesTypes valueOfType(String value) {
		for (InterfacesTypes types : InterfacesTypes.values())
			if(types.toString().equalsIgnoreCase(value))
				return types;
		return valueOf(value);
	}
	
	public String toString() {
		switch (this)
		{
			case ABIS:
				return "Abis";
			case GB:
				return "Gb";
			case IUB:
				return "Iub";
			case IUCS:
				return "Iu-CS";
			case IUPS:
				return "Iu-PS";
			case IUR:
				return "Iur";
			case S1MME:
				return "S1-MME";
			case S1U:
				return "S1-U";
			case ATER:
				return "Ater";
			case PB:
				return "Pb";
			case ABISBTS:
				return "Abis BTS-BTS";
			case MC:
				return "Mc";
			case AU:
				return "A-u";
			case AUCSU:
				return "AuCS-u";
			case AC:
				return "A-C";
			case NC:
				return "Nc";
			case IUCSC:
				return "IuCS-C";
			case IUCSU:
				return "IuCS-U";
			case S11:
				return "S11";
			case SGsSv:
				return "SGs/Sv";
			case S10:
				return "S10";
			case NB:
				return "Nb";
			case CD:
				return "C/D";
			case GRS6D:
				return "Gr/S6d";
			case GNGP:
				return "Gn/Gp";
			case S6A:
				return "S6a";
			case GR:
				return "Gr";
			case GC:
				return "Gc";
			case S5S8:
				return "S5/S8";
			case SH:
				return "Sh";
			case RX:
				return "Rx";
			case S9:
				return "S9";
			case GXC:
				return "Gxc";
			case Diameter:
				return "Diameter";
			case SIGTRAN:
				return "SIGTRAN";
			case MGCP:
				return "MGCP";
			case SS7:
				return "SS7";
			case IUPS_C:
				return "IuPS-C";
			case IUPS_U:
				return "IuPS-U";
			case GN:
				return "Gn";
			default:
				break;
		
		}
		
		return super.toString();
	}
	
	public boolean isPointCodeType(){
		   if(   this.equals(InterfacesTypes.IUCSC) || this.equals(InterfacesTypes.NC) || this.equals(InterfacesTypes.IUCS)
				|| this.equals(InterfacesTypes.AC)|| this.equals(InterfacesTypes.A)
				|| this.equals(InterfacesTypes.CD)|| this.equals(InterfacesTypes.GS) || this.equals(InterfacesTypes.GRS6D)
				|| this.equals(InterfacesTypes.IUPS)|| this.equals(InterfacesTypes.GB) || this.equals(InterfacesTypes.GR) || this.equals(InterfacesTypes.MC))
			return true;
		   
		return false;
	}
	
	public Map<PossibleNodeType, PossibleNodeType[]> getPossibleDestinationTypes() {
		Map<PossibleNodeType, PossibleNodeType[]> map = new HashMap<PossibleNodeType, PossibleNodeType[]>();
		switch (this)
		{
			case ABIS:
				map.put(PossibleNodeType.BTS, new PossibleNodeType[] { PossibleNodeType.BSC });
				map.put(PossibleNodeType.RanBs, new PossibleNodeType[] { PossibleNodeType.BSC });
				map.put(PossibleNodeType.BSC, new PossibleNodeType[] { PossibleNodeType.BTS ,PossibleNodeType.RanBs});
				break;
			case ABISBTS:
				map.put(PossibleNodeType.BTS, new PossibleNodeType[] { PossibleNodeType.BTS });
				break;
			case IUB:
				map.put(PossibleNodeType.NodeB, new PossibleNodeType[] { PossibleNodeType.RNC });
				map.put(PossibleNodeType.RanBs, new PossibleNodeType[] { PossibleNodeType.RNC });
				map.put(PossibleNodeType.RNC, new PossibleNodeType[] { PossibleNodeType.NodeB,PossibleNodeType.RanBs});
				break;
			case IUR:
				map.put(PossibleNodeType.RNC, new PossibleNodeType[] { PossibleNodeType.RNC });
				break;
			case S1MME:
				map.put(PossibleNodeType.eNodeB, new PossibleNodeType[] { PossibleNodeType.MME ,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.RanBs, new PossibleNodeType[] { PossibleNodeType.MME ,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.MME, new PossibleNodeType[] { PossibleNodeType.eNodeB,PossibleNodeType.RanBs});
				map.put(PossibleNodeType.COREELEMENT,new PossibleNodeType[] { PossibleNodeType.eNodeB,PossibleNodeType.RanBs});
				break;
			case S1U:
				map.put(PossibleNodeType.eNodeB, new PossibleNodeType[] { PossibleNodeType.SGW,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.RanBs, new PossibleNodeType[] { PossibleNodeType.SGW,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.SGW, new PossibleNodeType[] { PossibleNodeType.eNodeB,PossibleNodeType.RanBs });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.eNodeB,PossibleNodeType.RanBs });
				break;
			case X2:
				map.put(PossibleNodeType.eNodeB, new PossibleNodeType[] { PossibleNodeType.eNodeB,PossibleNodeType.RanBs});
				map.put(PossibleNodeType.RanBs, new PossibleNodeType[] { PossibleNodeType.eNodeB,PossibleNodeType.RanBs});

				break;
			case IUPS:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] { PossibleNodeType.RNC });
				map.put(PossibleNodeType.COREELEMENT,new PossibleNodeType[]{PossibleNodeType.RNC});
				map.put(PossibleNodeType.RNC, new PossibleNodeType[] { PossibleNodeType.SGSN ,PossibleNodeType.COREELEMENT });
				break;
			case GB:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] { PossibleNodeType.BSC });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.BSC });
				map.put(PossibleNodeType.BSC, new PossibleNodeType[] { PossibleNodeType.SGSN ,PossibleNodeType.COREELEMENT });

				break;
			case MC:
				
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] { PossibleNodeType.MGW,PossibleNodeType.COREELEMENT, PossibleNodeType.SOFTSWITCH});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.MGW ,PossibleNodeType.COREELEMENT,PossibleNodeType.MSC,PossibleNodeType.MSS, PossibleNodeType.SOFTSWITCH});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] { PossibleNodeType.MGW ,PossibleNodeType.COREELEMENT, PossibleNodeType.SOFTSWITCH});
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] { PossibleNodeType.MSS ,PossibleNodeType.MSC,PossibleNodeType.COREELEMENT, PossibleNodeType.SOFTSWITCH});
				map.put(PossibleNodeType.SOFTSWITCH, new PossibleNodeType[] { PossibleNodeType.MGW ,PossibleNodeType.COREELEMENT,PossibleNodeType.MSC,PossibleNodeType.MSS});
				
				break;
			case IUCS:
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] { PossibleNodeType.RNC });
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] { PossibleNodeType.RNC });
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] { PossibleNodeType.RNC });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.RNC });
				map.put(PossibleNodeType.RNC, new PossibleNodeType[] { PossibleNodeType.MSC, PossibleNodeType.MSS ,PossibleNodeType.MGW,PossibleNodeType.COREELEMENT});
				
				break;
			case A:
				
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] { PossibleNodeType.BSC });
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] { PossibleNodeType.BSC});
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] { PossibleNodeType.BSC});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.BSC});
				map.put(PossibleNodeType.BSC, new PossibleNodeType[] { PossibleNodeType.MSC, PossibleNodeType.MSS,PossibleNodeType.MGW, PossibleNodeType.COREELEMENT} );
				
				break;
			case NC:
				
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] { PossibleNodeType.MSC, PossibleNodeType.MSS,PossibleNodeType.COREELEMENT });
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] { PossibleNodeType.MSC, PossibleNodeType.MSS,PossibleNodeType.COREELEMENT });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.MSC, PossibleNodeType.MSS,PossibleNodeType.COREELEMENT });
				break;
			case IUCSC:
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] { PossibleNodeType.RNC ,PossibleNodeType.MGW});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] { PossibleNodeType.RNC ,PossibleNodeType.MGW});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.RNC,PossibleNodeType.MGW});
				map.put(PossibleNodeType.RNC, new PossibleNodeType[] { PossibleNodeType.MSC, PossibleNodeType.MSS, PossibleNodeType.COREELEMENT, PossibleNodeType.MGW} );
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] { PossibleNodeType.MSC, PossibleNodeType.MSS, PossibleNodeType.COREELEMENT, PossibleNodeType.RNC} );
				break;
			case AC:
				
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] { PossibleNodeType.BSC ,PossibleNodeType.MGW});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] { PossibleNodeType.BSC ,PossibleNodeType.MGW});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.BSC,PossibleNodeType.MGW});
				map.put(PossibleNodeType.BSC, new PossibleNodeType[] { PossibleNodeType.MSC, PossibleNodeType.MSS, PossibleNodeType.COREELEMENT, PossibleNodeType.MGW} );
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] { PossibleNodeType.MSC, PossibleNodeType.MSS, PossibleNodeType.COREELEMENT, PossibleNodeType.BSC} );
				break;
			
			case CD:
				
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] { PossibleNodeType.HLR,PossibleNodeType.HSS,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] { PossibleNodeType.HLR,PossibleNodeType.HSS,PossibleNodeType.COREELEMENT });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.COREELEMENT,PossibleNodeType.MSS, PossibleNodeType.MSC ,PossibleNodeType.HLR,PossibleNodeType.HSS});
				map.put(PossibleNodeType.HLR, new PossibleNodeType[] { PossibleNodeType.MSS, PossibleNodeType.MSC ,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.HSS, new PossibleNodeType[] { PossibleNodeType.MSS, PossibleNodeType.MSC ,PossibleNodeType.COREELEMENT});
				break;
			
			case GS:
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] { PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] { PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.MSS, PossibleNodeType.MSC ,PossibleNodeType.SGSN});
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] { PossibleNodeType.MSS, PossibleNodeType.MSC ,PossibleNodeType.COREELEMENT});
				break;
			case SGsSv:
				
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] { PossibleNodeType.MME,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] { PossibleNodeType.MME,PossibleNodeType.COREELEMENT });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.MSS, PossibleNodeType.MSC ,PossibleNodeType.MME,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.MME, new PossibleNodeType[] { PossibleNodeType.MSS, PossibleNodeType.MSC ,PossibleNodeType.COREELEMENT});
				
				break;
			case NB:
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] { PossibleNodeType.MGW ,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.MGW ,PossibleNodeType.COREELEMENT});
				break;
			case IUCSU:
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] { PossibleNodeType.RNC });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.RNC });
				map.put(PossibleNodeType.RNC, new PossibleNodeType[] { PossibleNodeType.MGW,PossibleNodeType.COREELEMENT});
				break;
			case AU:
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] { PossibleNodeType.BSC });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.BSC});
				map.put(PossibleNodeType.BSC, new PossibleNodeType[] { PossibleNodeType.MGW, PossibleNodeType.COREELEMENT} );
				break;
			case GRS6D:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] { PossibleNodeType.HLR,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.HLR, new PossibleNodeType[] { PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.HLR,PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				break;
			case GNGP:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] { PossibleNodeType.GGSN, PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT });
				map.put(PossibleNodeType.GGSN, new PossibleNodeType[] { PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.GGSN,PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				break;
			case S16:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] { PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT });
				break;
			case S3:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] { PossibleNodeType.MME, PossibleNodeType.SGW ,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.MME, new PossibleNodeType[] { PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT });
				map.put(PossibleNodeType.SGW, new PossibleNodeType[] { PossibleNodeType.SGSN ,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.MME, PossibleNodeType.SGW ,PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				break;
			case S6A:
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.HSS,PossibleNodeType.MME});
				map.put(PossibleNodeType.MME, new PossibleNodeType[] { PossibleNodeType.HSS,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.HSS, new PossibleNodeType[] { PossibleNodeType.MME,PossibleNodeType.COREELEMENT});
				break;
			case GR:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] { PossibleNodeType.HLR,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.HLR, new PossibleNodeType[] { PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.HLR,PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				break;
			case GC:
				map.put(PossibleNodeType.GGSN, new PossibleNodeType[] { PossibleNodeType.HLR,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.HLR, new PossibleNodeType[] { PossibleNodeType.GGSN,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.HLR,PossibleNodeType.GGSN,PossibleNodeType.COREELEMENT});

				break;
			case S5S8:
				map.put(PossibleNodeType.PGW, new PossibleNodeType[] { PossibleNodeType.SGW,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.SGW, new PossibleNodeType[] { PossibleNodeType.PGW,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.SGW,PossibleNodeType.PGW,PossibleNodeType.COREELEMENT});
				break;
			case S11:
				map.put(PossibleNodeType.MME, new PossibleNodeType[] { PossibleNodeType.SGW,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.SGW, new PossibleNodeType[] { PossibleNodeType.MME,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.SGW,PossibleNodeType.MME,PossibleNodeType.COREELEMENT});
				break;
			case S4:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] { PossibleNodeType.SGW,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.SGW, new PossibleNodeType[] { PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.SGW,PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
				break;
			case S10:
				map.put(PossibleNodeType.MME, new PossibleNodeType[] { PossibleNodeType.MME,PossibleNodeType.COREELEMENT });
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] { PossibleNodeType.MME,PossibleNodeType.COREELEMENT });
				break;
			case S9:
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] {PossibleNodeType.COREELEMENT});
			case GXC:
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.GGSN,PossibleNodeType.SGW,PossibleNodeType.PGW});
				map.put(PossibleNodeType.GGSN, new PossibleNodeType[] {PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.PGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.SGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.PCRF});
				map.put(PossibleNodeType.PCRF, new PossibleNodeType[] {PossibleNodeType.SGW});
				break;
			case RX:
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] {PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.PCRF, new PossibleNodeType[] {PossibleNodeType.ATS});
				map.put(PossibleNodeType.ATS, new PossibleNodeType[] {PossibleNodeType.PCRF});
				break;
			case SH:
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.HSS});
				map.put(PossibleNodeType.ATS, new PossibleNodeType[] {PossibleNodeType.HLR,PossibleNodeType.HSS});
				map.put(PossibleNodeType.HSS, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.ATS});
				map.put(PossibleNodeType.HLR, new PossibleNodeType[] {PossibleNodeType.ATS});
				break;
			case Diameter:
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.HSS,PossibleNodeType.MSS,PossibleNodeType.MGW,PossibleNodeType.SGW,PossibleNodeType.PGW,PossibleNodeType.GGSN,PossibleNodeType.SGSN,PossibleNodeType.MME,PossibleNodeType.MSC,PossibleNodeType.HLR});
				map.put(PossibleNodeType.HSS, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.DRA, new PossibleNodeType[] {PossibleNodeType.MGW,PossibleNodeType.SGW,PossibleNodeType.PGW,PossibleNodeType.GGSN,PossibleNodeType.MME,PossibleNodeType.MSS,PossibleNodeType.MSC,PossibleNodeType.HLR,PossibleNodeType.HSS,PossibleNodeType.STP,PossibleNodeType.MRS,PossibleNodeType.ATS,PossibleNodeType.PCRF,PossibleNodeType.UPORTAL,PossibleNodeType.SE,PossibleNodeType.SBS,PossibleNodeType.DRA});
				map.put(PossibleNodeType.SGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.PGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.GGSN, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.MME, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.HLR, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.DRA});
				map.put(PossibleNodeType.STP, new PossibleNodeType[] {PossibleNodeType.DRA});
				map.put(PossibleNodeType.MRS, new PossibleNodeType[] {PossibleNodeType.DRA});
				map.put(PossibleNodeType.ATS, new PossibleNodeType[] {PossibleNodeType.DRA});
				map.put(PossibleNodeType.PCRF, new PossibleNodeType[] {PossibleNodeType.DRA});
				map.put(PossibleNodeType.UPORTAL, new PossibleNodeType[] {PossibleNodeType.DRA});
				map.put(PossibleNodeType.SE, new PossibleNodeType[] {PossibleNodeType.DRA});
				map.put(PossibleNodeType.SBS, new PossibleNodeType[] {PossibleNodeType.DRA});
				break;
			case SIGTRAN:
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.HSS,PossibleNodeType.MSS,PossibleNodeType.MGW,PossibleNodeType.SGW,PossibleNodeType.PGW,PossibleNodeType.GGSN,PossibleNodeType.SGSN,PossibleNodeType.MME,PossibleNodeType.MSC,PossibleNodeType.HLR});
				map.put(PossibleNodeType.HSS, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.STP, new PossibleNodeType[] {PossibleNodeType.MGW,PossibleNodeType.SGW,PossibleNodeType.PGW,PossibleNodeType.GGSN,PossibleNodeType.MME,PossibleNodeType.MSS,PossibleNodeType.MSC,PossibleNodeType.HLR,PossibleNodeType.HSS,PossibleNodeType.STP,PossibleNodeType.MRS,PossibleNodeType.ATS,PossibleNodeType.PCRF,PossibleNodeType.UPORTAL,PossibleNodeType.SE,PossibleNodeType.SBS,PossibleNodeType.DRA});
				map.put(PossibleNodeType.SGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.PGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.GGSN, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.MME, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.HLR, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.DRA, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.MRS, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.ATS, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.PCRF, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.UPORTAL, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.SE, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.SBS, new PossibleNodeType[] {PossibleNodeType.STP});
			case MGCP:
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.MSS,PossibleNodeType.MSC});
				map.put(PossibleNodeType.MRS, new PossibleNodeType[] {PossibleNodeType.MSS,PossibleNodeType.MSC,PossibleNodeType.SOFTSWITCH});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] {PossibleNodeType.MRS,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] {PossibleNodeType.MRS,PossibleNodeType.COREELEMENT});
				map.put(PossibleNodeType.SOFTSWITCH, new PossibleNodeType[] {PossibleNodeType.MRS});
			case SS7:
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.HSS,PossibleNodeType.MSS,PossibleNodeType.MGW,PossibleNodeType.SGW,PossibleNodeType.PGW,PossibleNodeType.GGSN,PossibleNodeType.SGSN,PossibleNodeType.MME,PossibleNodeType.MSC,PossibleNodeType.HLR});
				map.put(PossibleNodeType.HSS, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.MSS, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.MGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.STP, new PossibleNodeType[] {PossibleNodeType.MGW,PossibleNodeType.SGW,PossibleNodeType.PGW,PossibleNodeType.GGSN,PossibleNodeType.MME,PossibleNodeType.MSS,PossibleNodeType.MSC,PossibleNodeType.HLR,PossibleNodeType.HSS,PossibleNodeType.STP,PossibleNodeType.MRS,PossibleNodeType.ATS,PossibleNodeType.PCRF,PossibleNodeType.UPORTAL,PossibleNodeType.SE,PossibleNodeType.SBS,PossibleNodeType.DRA});
				map.put(PossibleNodeType.SGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.PGW, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.GGSN, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.MME, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.MSC, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.HLR, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.STP});
				map.put(PossibleNodeType.DRA, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.MRS, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.ATS, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.PCRF, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.UPORTAL, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.SE, new PossibleNodeType[] {PossibleNodeType.STP});
				map.put(PossibleNodeType.SBS, new PossibleNodeType[] {PossibleNodeType.STP});
			case IUPS_C:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[]{PossibleNodeType.RNC});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[]{PossibleNodeType.RNC});
				map.put(PossibleNodeType.RNC, new PossibleNodeType[]{PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
			case IUPS_U:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[]{PossibleNodeType.RNC});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[]{PossibleNodeType.RNC});
				map.put(PossibleNodeType.RNC, new PossibleNodeType[]{PossibleNodeType.SGSN,PossibleNodeType.COREELEMENT});
			case GN:
				map.put(PossibleNodeType.SGSN, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.SGSN});
				map.put(PossibleNodeType.COREELEMENT, new PossibleNodeType[] {PossibleNodeType.COREELEMENT,PossibleNodeType.SGSN});
				break;
			default:
				break;
		
		}
		return map;
	}
	
	public static InterfacesTypes[] getInterfacesTypesByPossibleNodeType(PossibleNodeType nodeType) {
		{
			switch (nodeType)
			{
				case BTS:
					return new InterfacesTypes[] { ABIS, ABISBTS };
				case BSC:
					return new InterfacesTypes[] { ABIS, A, GB, AC, AU};
				case RanBs:
					return new InterfacesTypes[] {ABIS,IUB,S1MME,S1U,X2};
				case RNC:
					return new InterfacesTypes[] { IUB, IUCS, IUCSC, IUCSU, IUPS, IUPS_C, IUPS_U, IUR };
				case NodeB:
					return new InterfacesTypes[] { IUB };
				case eNodeB:
					return new InterfacesTypes[] { S1MME, S1U, X2 };
				case MSC:
					return new InterfacesTypes[] { MC, NC, AC, A, IUCSC, IUCS, CD, GS, SGsSv,SS7 };
				case SGSN:
					return new InterfacesTypes[] { GRS6D, GNGP, S16, GS, IUPS, GB, S3,S4, GR,SIGTRAN,SS7, IUPS_C, IUPS_U, GN};
				case MSS:
					return new InterfacesTypes[] { MC, NC, AC, A,IUCS,IUCSC, CD, GS, SGsSv, Diameter,SS7 };
				case MGW:
					return new InterfacesTypes[] { MC, NB, AC, AU, A,IUCS,IUCSC, IUCSU, Diameter,SS7};
				case HLR:
					return new InterfacesTypes[] { GR, CD, GC,SIGTRAN,SS7};
				case COREELEMENT:
					return new InterfacesTypes[] { S5S8, GNGP, S1MME, S10, S11, SGsSv, S6A, GXC, RX, SH,CD,IUPS,GR, Diameter,SIGTRAN, MGCP,NC,MC,SS7,IUPS_C, IUPS_U, GN };
				case GGSN:
					return new InterfacesTypes[] { GNGP, GC ,GXC};
				case HSS:
					return new InterfacesTypes[] { GR, CD, GC, S6A,SH, Diameter,SIGTRAN,SS7};
				case PGW:
					return new InterfacesTypes[] { S5S8,GXC };
				case SGW:
					return new InterfacesTypes[] { S1U, S11, S4, S5S8 ,GXC};
				case MME:
					return new InterfacesTypes[] { S1U, S11, S6A, S10, SGsSv, S3,S1MME,SIGTRAN };
				default:
					break;
			}
		}
		return new InterfacesTypes[0];
	}
	
	public RanInterfaceTransmissionTechnology[] getTechnologyModel(PossibleNodeType nodeType) {
		switch (this)
		{
			case ABIS:
			case ABISBTS:
			case A:
			case AU:
			case AC:
			case GS:
			case GRS6D:
			case GR:
			case SS7:
			case IUPS_C:
			case IUPS_U:
				return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.TDM, RanInterfaceTransmissionTechnology.IP };
			case MC:
			case NC:
			case CD:
			case SGsSv:
			case GNGP:
			case S3:
			case S4:
			case S11:
			case S1U:
			case S16:
			case S5S8:
			case S10:
			case GC:
			case SIGTRAN:
			{
				switch (nodeType)
				{
					case HSS:
					case HLR:
						return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.IP , RanInterfaceTransmissionTechnology.TDM };
					default:
						return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.IP };
				}
				
			}
			case IUB:
			case IUR:
			case IUCS:
			case IUPS:
			case IUCSC:
			case IUCSU:
				return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.ATM, RanInterfaceTransmissionTechnology.IP };
			case NB:
				return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.TDM, RanInterfaceTransmissionTechnology.ATM, RanInterfaceTransmissionTechnology.IP };
			case GB:
			{
				switch (nodeType)
				{
					case SGSN:
					case BSC:
						return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.FR, RanInterfaceTransmissionTechnology.IP };
					default:
						return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.ATM, RanInterfaceTransmissionTechnology.IP };
				}
			}
			case MGCP:
			case Diameter:
			case GN:
			case S6A:
				return new RanInterfaceTransmissionTechnology[] { RanInterfaceTransmissionTechnology.IP };
			default:
				break;
		}
		
		return new RanInterfaceTransmissionTechnology[0];
	}
	
	public int getInterafcePriority() {
		switch(this)
		{
			case IUPS_U:
				return 29;
			case IUPS_C:
				return 28;
			case SS7:
			    return 27;
			case SIGTRAN:
				return 26;
			case GC:
				return 25;
			case S3:
				return 24;
			case GS:
				return 23;
			case MGCP:
			case Diameter:
				return 22;
			case SH:
				return 21;
			case RX:
				return 20;
			case GXC:
				return 19;
			case S9:
				return 18;
			case S10:
				return 17;
			case S4:
				return 16;
			case S11:
				return 15;
			case S5S8:
				return 14;
			case NB:
				return 13;
			case GNGP:
				return 12;
			case CD:
				return 11;
			case MC:
				return 10;
			case AC:
				return 9;
			case AU:
				return 8;
			case A:
				return 7;
			case NC:
				return 6;
			case SGsSv:
				return 5;
			case IUCSU:
				return 4;
			case IUCSC:
				return 3;
			case IUCS:
				return 2;
			case S1U:
				return 1;
			case S1MME:
				return 0;
			default:
				return -1;
			
		}
	}
	
	public static InterfacesTypes[] getPossibleInterfacesTypesByFunctionalRole(String functionalRoleName) {
		if(functionalRoleName == null || functionalRoleName.isEmpty())
			return new InterfacesTypes[0];
		else
		{
			if(functionalRoleName.equalsIgnoreCase("SGW"))
				return new InterfacesTypes[] { S5S8, S11, GXC };
			if(functionalRoleName.equalsIgnoreCase("PGW"))
				return new InterfacesTypes[] { S5S8, S11 };
			if(functionalRoleName.equalsIgnoreCase("SGSN"))
				return new InterfacesTypes[] { GNGP, IUPS , GN};
			if(functionalRoleName.equalsIgnoreCase("GGSN"))
				return new InterfacesTypes[] { GNGP };
			if(functionalRoleName.equalsIgnoreCase("MME"))
				return new InterfacesTypes[] { S1MME, S10, S11, SGsSv, S6A };
			if(functionalRoleName.equalsIgnoreCase("MSS"))
				return new InterfacesTypes[] { SGsSv , NC , MC , IUCS , A, IUCSC , AC , CD , GS , Diameter , SIGTRAN , MGCP , SS7};
			if(functionalRoleName.equalsIgnoreCase("MSC"))
				return new InterfacesTypes[] { SGsSv , NC , MC , IUCS , A, IUCSC , AC , CD , GS , Diameter , SIGTRAN , MGCP , SS7};
			if(functionalRoleName.equalsIgnoreCase("HSS"))
				return new InterfacesTypes[] { S6A };
			if(functionalRoleName.equalsIgnoreCase("HLR"))
				return new InterfacesTypes[] { S6A };
			if(functionalRoleName.equalsIgnoreCase("DRA"))
				return new InterfacesTypes[] { Diameter };
			if(functionalRoleName.equalsIgnoreCase("STP"))
				return new InterfacesTypes[] { SIGTRAN };
			if(functionalRoleName.equalsIgnoreCase("MRS"))
				return new InterfacesTypes[] { MGCP };
			if(functionalRoleName.equalsIgnoreCase("PCRF"))
				return new InterfacesTypes[] { GXC, RX };
			if(functionalRoleName.equalsIgnoreCase("ATS"))
				return new InterfacesTypes[] { RX, SH };
			if(functionalRoleName.equalsIgnoreCase("MGW"))
				return new InterfacesTypes[] { MC , IUCS , A , IUCSC , AC , NB , IUCSU , AU , Diameter , SIGTRAN , SS7 };
			if(functionalRoleName.equalsIgnoreCase("SOFTSWITCH"))
				return new InterfacesTypes[] { MC ,MGCP};
			return new InterfacesTypes[0];
		}
		
	}
	
	public List<String> getPossibleFunctionalRoles() {
		
		switch (this)
		{
			case S5S8:
				return Arrays.asList("SGW", "PGW");
			case S11:
				return Arrays.asList("SGW", "PGW", "MME");
			case GXC:
				return Arrays.asList("SGW", "PCRF");
			case GNGP:
				return Arrays.asList("SGSN", "GGSN");
			case IUPS:
				return Arrays.asList("SGSN");
			case S1MME:
				return Arrays.asList("MME");
			case S10:
				return Arrays.asList("MME");
			case SGsSv:
				return Arrays.asList("MME", "MSS", "MSC");
			case S6A:
				return Arrays.asList("MME", "HLR", "HSS");
			case Diameter:
				return Arrays.asList("DRA");
			case SIGTRAN:
				return Arrays.asList("STP");
			case MGCP:
				return Arrays.asList("MRS");
			case RX:
				return Arrays.asList("PCRF", "ATS");
			case SH:
				return Arrays.asList("ATS");
			case GN:
				return Arrays.asList("SGSN");
			case NC:
				return Arrays.asList("MSC" , "MSS");
			case MC:
				return Arrays.asList("MSC" , "MSS" , "MGW" , "SOFTSWITCH");
			default:
				break;
		}
		
		return Collections.emptyList();
	}
}