package com.nettom.ace.ucmdb.domain.model.catalog;

import java.util.ArrayList;
import java.util.List;

import com.nettom.ace.ucmdb.domain.model.UserTypes.BoardLogicalRole;

public enum DTypeBoardType {
	WSS_DEMUXBoardType, FOADMBoardType, FANBoardType, WSS_MUXBoardType, ClockBoardType, BaseBandUnitBoardType,
	OpticalMultiplexerBoardType, OpticalDemultiplexerBoardType, InterleaverBoardType, VOABoardType,
	OpticalProtectionBoardType, BoardType, InterfaceAreaBoardType, TransponderBoardType, OpticalAmplifierBoardType,
	SystemControlAndCommunicationBoardType, RanInterfaceBoardType, LineBoardType, OpticalSupervisoryChannelBoardType,
	UnspecifiedBoardType, TributaryBoardType, CrossConnectBoardType, DCMBoardType, MuxDemuxBoardType, WssBoardType,
	PowerSupplyBoardType, SpectrumAnalyzerBoardType, SystemControlSupervisionAndCommunicationBoardType;

	public static BoardLogicalRole fromStringToBoardLogical(String value) {
		if (value.equalsIgnoreCase("UnspecifiedBoardType"))
			return BoardLogicalRole.UNSPECIFIED;
		else if (value.equalsIgnoreCase("OpticalAmplifierBoardType"))
			return BoardLogicalRole.AMPLIFIER;
		else if (value.equalsIgnoreCase("TransponderBoardType"))
			return BoardLogicalRole.TRANSPONDER;
		else if (value.equalsIgnoreCase("MuxDemuxBoardType"))
			return BoardLogicalRole.MUXDEMUX;
		else if (value.equalsIgnoreCase("WssBoardType"))
			return BoardLogicalRole.WSS;
		else if (value.equalsIgnoreCase("DCMBoardType"))
			return BoardLogicalRole.DCM;
		else if (value.equalsIgnoreCase("VOABoardType"))
			return BoardLogicalRole.VOA;
		else if (value.equalsIgnoreCase("ClockBoardType"))
			return BoardLogicalRole.Clock;
		else if (value.equalsIgnoreCase("CrossConnectBoardType"))
			return BoardLogicalRole.CrossConnect;
		else if (value.equalsIgnoreCase("FANBoardType"))
			return BoardLogicalRole.FAN;
		else if (value.equalsIgnoreCase("FOADMBoardType"))
			return BoardLogicalRole.FOADM;
		else if (value.equalsIgnoreCase("InterfaceAreaBoardType"))
			return BoardLogicalRole.InterfaceArea;
		else if (value.equalsIgnoreCase("InterleaverBoardType"))
			return BoardLogicalRole.Interleaver;
		else if (value.equalsIgnoreCase("LineBoardType"))
			return BoardLogicalRole.Line;
		else if (value.equalsIgnoreCase("OpticalDemultiplexerBoardType"))
			return BoardLogicalRole.OpticalDemultiplexer;
		else if (value.equalsIgnoreCase("OpticalMultiplexerBoardType"))
			return BoardLogicalRole.OpticalMultiplexer;
		else if (value.equalsIgnoreCase("OpticalProtectionBoardType"))
			return BoardLogicalRole.OpticalProtection;
		else if (value.equalsIgnoreCase("OpticalSupervisoryChannelBoardType"))
			return BoardLogicalRole.OpticalSupervisoryChannel;
		else if (value.equalsIgnoreCase("PowerSupplyBoardType"))
			return BoardLogicalRole.PowerSupply;
		else if (value.equalsIgnoreCase("SpectrumAnalyzerBoardType"))
			return BoardLogicalRole.SpectrumAnalyzer;
		else if (value.equalsIgnoreCase("SystemControlAndCommunicationBoardType"))
			return BoardLogicalRole.SystemControlAndCommunication;
		else if (value.equalsIgnoreCase("SystemControlSupervisionAndCommunicationBoardType"))
			return BoardLogicalRole.SystemControlSupervisionAndCommunication;
		else if (value.equalsIgnoreCase("TributaryBoardType"))
			return BoardLogicalRole.Tributary;
		else if (value.equalsIgnoreCase("WSS_DEMUXBoardType"))
			return BoardLogicalRole.WSS_DEMUX;
		else if (value.equalsIgnoreCase("WSS_MUXBoardType"))
			return BoardLogicalRole.WSS_MUX;
		else if (value.equalsIgnoreCase("RanInterfaceBoardType"))
			return BoardLogicalRole.RanInterface;
		else if (value.equalsIgnoreCase("BaseBandUnitBoardType"))
			return BoardLogicalRole.BaseBandUnit;
		return BoardLogicalRole.UNSPECIFIED;
	}
	
	public static DTypeBoardType fromStringDType(String value) {
		if (value.equalsIgnoreCase("UnspecifiedBoardType"))
			return DTypeBoardType.UnspecifiedBoardType;
		else if (value.equalsIgnoreCase("OpticalAmplifierBoardType"))
			return DTypeBoardType.OpticalAmplifierBoardType;
		else if (value.equalsIgnoreCase("TransponderBoardType"))
			return DTypeBoardType.TransponderBoardType;
		else if (value.equalsIgnoreCase("OpticalmultiplexeranddemultiplexerBoardType"))
			return DTypeBoardType.MuxDemuxBoardType;
		else if (value.equalsIgnoreCase("WssBoardType"))
			return DTypeBoardType.WssBoardType;
		else if (value.equalsIgnoreCase("DCMBoardType"))
			return DTypeBoardType.DCMBoardType;
		else if (value.equalsIgnoreCase("VariableOpticalAttenuatorBoardType"))
			return DTypeBoardType.VOABoardType;
		else if (value.equalsIgnoreCase("ClockBoardType"))
			return DTypeBoardType.ClockBoardType;
		else if (value.equalsIgnoreCase("CrossConnectBoardType"))
			return DTypeBoardType.CrossConnectBoardType;
		else if (value.equalsIgnoreCase("FANBoardType"))
			return DTypeBoardType.FANBoardType;
		else if (value.equalsIgnoreCase("FOADMBoardType"))
			return DTypeBoardType.FOADMBoardType;
		else if (value.equalsIgnoreCase("InterfaceAreaBoardType"))
			return DTypeBoardType.InterfaceAreaBoardType;
		else if (value.equalsIgnoreCase("InterleaverBoardType"))
			return DTypeBoardType.InterleaverBoardType;
		else if (value.equalsIgnoreCase("LineBoardType"))
			return DTypeBoardType.LineBoardType;
		else if (value.equalsIgnoreCase("OpticalDemultiplexerBoardType"))
			return DTypeBoardType.OpticalDemultiplexerBoardType;
		else if (value.equalsIgnoreCase("OpticalMultiplexerBoardType"))
			return DTypeBoardType.OpticalMultiplexerBoardType;
		else if (value.equalsIgnoreCase("OpticalProtectionBoardType"))
			return DTypeBoardType.OpticalProtectionBoardType;
		else if (value.equalsIgnoreCase("OpticalSupervisoryChannelBoardType"))
			return DTypeBoardType.OpticalSupervisoryChannelBoardType;
		else if (value.equalsIgnoreCase("PowerSupplyBoardType"))
			return DTypeBoardType.PowerSupplyBoardType;
		else if (value.equalsIgnoreCase("SpectrumAnalyzerBoardType"))
			return DTypeBoardType.SpectrumAnalyzerBoardType;
		else if (value.equalsIgnoreCase("SystemControlAndCommunicationBoardType"))
			return DTypeBoardType.SystemControlAndCommunicationBoardType;
		else if (value.equalsIgnoreCase("SystemControlSupervisionAndCommunicationBoardType"))
			return DTypeBoardType.SystemControlSupervisionAndCommunicationBoardType;
		else if (value.equalsIgnoreCase("TributaryBoardType"))
			return DTypeBoardType.TributaryBoardType;
		else if (value.equalsIgnoreCase("WSS_DEMUXBoardType"))
			return DTypeBoardType.WSS_DEMUXBoardType;
		else if (value.equalsIgnoreCase("WSS_MUXBoardType"))
			return DTypeBoardType.WSS_MUXBoardType;
		else if (value.equalsIgnoreCase("RanInterfaceBoardType"))
			return DTypeBoardType.RanInterfaceBoardType;
		else if (value.equalsIgnoreCase("BaseBandUnitBoardType"))
			return DTypeBoardType.BaseBandUnitBoardType;
		return DTypeBoardType.UnspecifiedBoardType;
	}
	
	public static List<DTypeBoardType> getDTypeRoleWithFreqConfiguration(){
		List<DTypeBoardType>  dtypeLogicalRoles=new ArrayList<DTypeBoardType>();
		dtypeLogicalRoles.add(OpticalMultiplexerBoardType);
		dtypeLogicalRoles.add(OpticalDemultiplexerBoardType);
		dtypeLogicalRoles.add(MuxDemuxBoardType);
		dtypeLogicalRoles.add(WssBoardType);
		dtypeLogicalRoles.add(FOADMBoardType);
		dtypeLogicalRoles.add(WSS_MUXBoardType);
		dtypeLogicalRoles.add(WSS_DEMUXBoardType);
		return dtypeLogicalRoles;

	}
	
	public static DTypeBoardType fromString(String value) {
		if (value.equalsIgnoreCase("UnspecifiedBoardType"))
			return DTypeBoardType.UnspecifiedBoardType;
		else if (value.equalsIgnoreCase("OpticalAmplifierBoardType"))
			return DTypeBoardType.OpticalAmplifierBoardType;
		else if (value.equalsIgnoreCase("TransponderBoardType"))
			return DTypeBoardType.TransponderBoardType;
		else if (value.equalsIgnoreCase("MuxDemuxBoardType"))
			return DTypeBoardType.MuxDemuxBoardType;
		else if (value.equalsIgnoreCase("WssBoardType"))
			return DTypeBoardType.WssBoardType;
		else if (value.equalsIgnoreCase("DCMBoardType"))
			return DTypeBoardType.DCMBoardType;
		else if (value.equalsIgnoreCase("VOABoardType"))
			return DTypeBoardType.VOABoardType;
		else if (value.equalsIgnoreCase("ClockBoardType"))
			return DTypeBoardType.ClockBoardType;
		else if (value.equalsIgnoreCase("CrossConnectBoardType"))
			return DTypeBoardType.CrossConnectBoardType;
		else if (value.equalsIgnoreCase("FANBoardType"))
			return DTypeBoardType.FANBoardType;
		else if (value.equalsIgnoreCase("FOADMBoardType"))
			return DTypeBoardType.FOADMBoardType;
		else if (value.equalsIgnoreCase("InterfaceAreaBoardType"))
			return DTypeBoardType.InterfaceAreaBoardType;
		else if (value.equalsIgnoreCase("InterleaverBoardType"))
			return DTypeBoardType.InterleaverBoardType;
		else if (value.equalsIgnoreCase("LineBoardType"))
			return DTypeBoardType.LineBoardType;
		else if (value.equalsIgnoreCase("OpticalDemultiplexerBoardType"))
			return DTypeBoardType.OpticalDemultiplexerBoardType;
		else if (value.equalsIgnoreCase("OpticalMultiplexerBoardType"))
			return DTypeBoardType.OpticalMultiplexerBoardType;
		else if (value.equalsIgnoreCase("OpticalProtectionBoardType"))
			return DTypeBoardType.OpticalProtectionBoardType;
		else if (value.equalsIgnoreCase("OpticalSupervisoryChannelBoardType"))
			return DTypeBoardType.OpticalSupervisoryChannelBoardType;
		else if (value.equalsIgnoreCase("PowerSupplyBoardType"))
			return DTypeBoardType.PowerSupplyBoardType;
		else if (value.equalsIgnoreCase("SpectrumAnalyzerBoardType"))
			return DTypeBoardType.SpectrumAnalyzerBoardType;
		else if (value.equalsIgnoreCase("SystemControlAndCommunicationBoardType"))
			return DTypeBoardType.SystemControlAndCommunicationBoardType;
		else if (value.equalsIgnoreCase("SystemControlSupervisionAndCommunicationBoardType"))
			return DTypeBoardType.SystemControlSupervisionAndCommunicationBoardType;
		else if (value.equalsIgnoreCase("TributaryBoardType"))
			return DTypeBoardType.TributaryBoardType;
		else if (value.equalsIgnoreCase("WSS_DEMUXBoardType"))
			return DTypeBoardType.WSS_DEMUXBoardType;
		else if (value.equalsIgnoreCase("WSS_MUXBoardType"))
			return DTypeBoardType.WSS_MUXBoardType;
		else if (value.equalsIgnoreCase("RanInterfaceBoardType"))
			return DTypeBoardType.RanInterfaceBoardType;
		else if (value.equalsIgnoreCase("BaseBandUnitBoardType"))
			return DTypeBoardType.BaseBandUnitBoardType;
		return DTypeBoardType.UnspecifiedBoardType;
	}
}