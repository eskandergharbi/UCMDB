package com.nettom.ace.ucmdb.domain.model.catalog.transmission;


public enum CoreElementTypeCategory {
	UGW("UGW"),UMG("UMG"),USN("USN"),BRAS("BRAS"),SOFTSWITCH("SOFTSWITCH"),IGWB("IGWB"),
	MGW("MGW"),SBC("SBC"),SHLR("SHLR"),MRS("MRS"),DRA("DRA"),STP("STP"),
	PCRF("PCRF"),DNS("DNS"),SCG("SCG"),IMS_SPG("IMS-SPG"),IMS_I_S_CSCF("IMS-I/S-CSCF"),
	IMS_ATS("IMS-ATS"),IMS_CCF("IMS-CCF"),IMS_MRFP("IMS-MRFP"),IMS_UGC("IMS-UGC"),
	IMS_SBC("IMS-SBC"),IMS_MSOFTX("IMS-MSOFTX"),IMS_MSS("IMS-MSS"),IMS_MGW("IMS-MGW"),
	IMS_HSS("IMS-HSS"),IMS_ENS("IMS-ENS"),IN_MOBILE("IN-MOBILE"),IN_FIX("IN-FIX"),
	IN_VAS_VoMS("IN/VAS-VoMS"),IN_AS_OMIP("IN/VAS-OMIP"),IN_VAS_SMS_C("IN/VAS-SMS-C"),
	IN_VAS_AAG("IN/VAS-AAG"),IN_VAS_CBS("IN/VAS-CBS"),IN_VAS_MMS_C("IN/VAS-MMS-C"),
	IN_VAS_NWG("IN/VAS-NWG"),IN_VAS_ANTI_SPAM("IN/VAS-ANTI-SPAM"),IN_VAS_USSD_GW("IN_VAS-USSD-GW"),
	IN_VAS_VOICE_MAIL("IN/VAS-VOICE-MAIL"),IN_VAS_MTV_STREAMING("IN/VAS-MTV-STREAMING"),IN_VAS_MTV_MDSP("IN/VAS-MTV-MDSP"),
	IN_VAS_OTA("IN/VAS-OTA"),IN_VAS_ROAMING_MODULE("IN/VAS-ROAMING-MODULE"),N_VAS_E_TOP_UP("IN/VAS-E-Top-Up"),IN_VAS_CPN_VCID("IN/VAS-CPN/VCID"),
	MEDIA_BROADCAST("MEDIA/BROADCAST"),CORE_ELEMENT("CoreElement"), VOICE_SWITCH("Voice Switch"),PS_CORE("PS Core"),NGN_CORE("NGN Core")
	
	,IMS_CORE("IMS Core"),CS_CORE("CS Core"),OSS("OSS"),TDM_EXCHANGE("TDM Exchange")
	
	;
	
	
	private String name;
	
	private CoreElementTypeCategory(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
	public static CoreElementTypeCategory fromString(String string) {
		if(string == null)
			return null;
		if(string.equalsIgnoreCase("UGW"))
			return UGW;
		if(string.equalsIgnoreCase("UMG"))
			return UMG;
		if(string.equalsIgnoreCase("USN"))
			return USN;
		if(string.equalsIgnoreCase("BRAS"))
			return BRAS;
		if(string.equalsIgnoreCase("SOFTSWITCH"))
			return SOFTSWITCH;
		if(string.equalsIgnoreCase("IGWB"))
			return IGWB;
		if(string.equalsIgnoreCase("MGW"))
			return MGW;
		if(string.equalsIgnoreCase("SBC"))
			return SBC;
		if(string.equalsIgnoreCase("SHLR"))
			return SHLR;
		if(string.equalsIgnoreCase("MRS"))
			return MRS;
		if(string.equalsIgnoreCase("DRA"))
			return DRA;
		if(string.equalsIgnoreCase("STP"))
			return STP;
		if(string.equalsIgnoreCase("DNS"))
			return DNS;
		if(string.equalsIgnoreCase("SCG"))
			return SCG;
		if(string.equalsIgnoreCase("IMS-SPG"))
			return IMS_SPG;
		if(string.equalsIgnoreCase("IMS-I/S-CSCF,"))
			return IMS_I_S_CSCF;
		if(string.equalsIgnoreCase("IMS-ATS"))
			return IMS_ATS;
		if(string.equalsIgnoreCase("IMS-CCF"))
			return IMS_CCF;
		if(string.equalsIgnoreCase("IMS-MRFP"))
			return IMS_MRFP;
		if(string.equalsIgnoreCase("IMS-UGC"))
			return IMS_UGC;
		if(string.equalsIgnoreCase("IMS-SBC"))
			return IMS_SBC;
		if(string.equalsIgnoreCase("IMS-MSOFTX"))
			return IMS_MSOFTX;
		if(string.equalsIgnoreCase("IMS-MSS"))
			return IMS_MSS;
		if(string.equalsIgnoreCase("IMS-MGW"))
			return IMS_MGW;
		if(string.equalsIgnoreCase("IMS-HSS"))
			return IMS_HSS;
		if(string.equalsIgnoreCase("IMS-ENS"))
			return IMS_ENS;
		if(string.equalsIgnoreCase("IN-MOBILE"))
			return IN_MOBILE;
		if(string.equalsIgnoreCase("IN-FIX"))
			return IN_FIX;
		if(string.equalsIgnoreCase("IN/VAS-VoMS"))
			return IN_VAS_VoMS;
		if(string.equalsIgnoreCase("IN/VAS-OMIP"))
			return IN_AS_OMIP;
		if(string.equalsIgnoreCase("IN/VAS-SMS-C"))
			return IN_VAS_SMS_C;
		if(string.equalsIgnoreCase("IN/VAS-CBS"))
			return IN_VAS_CBS;
		if(string.equalsIgnoreCase("IN/VAS-MMS-C"))
			return IN_VAS_CBS;
		if(string.equalsIgnoreCase("IN/VAS-NWG"))
			return IN_VAS_NWG;
		if(string.equalsIgnoreCase("IN/VAS-ANTI-SPAM"))
			return IN_VAS_ANTI_SPAM;
		if(string.equalsIgnoreCase("IN_VAS-USSD-GW"))
			return IN_VAS_USSD_GW;
		if(string.equalsIgnoreCase("IN/VAS-VOICE-MAIL"))
			return IN_VAS_VOICE_MAIL;
		if(string.equalsIgnoreCase("IN/VAS-MTV-STREAMING"))
			return IN_VAS_MTV_STREAMING;
		if(string.equalsIgnoreCase("IN/VAS-MTV-MDSP"))
			return IN_VAS_MTV_MDSP;
		if(string.equalsIgnoreCase("IN/VAS-OTA"))
			return IN_VAS_OTA;
		if(string.equalsIgnoreCase("IN/VAS-ROAMING-MODULE"))
			return IN_VAS_ROAMING_MODULE;
		if(string.equalsIgnoreCase("IN/VAS-E-Top-Up"))
			return N_VAS_E_TOP_UP;
		if(string.equalsIgnoreCase("IN/VAS-CPN/VCID"))
			return IN_VAS_CPN_VCID;
		if(string.equalsIgnoreCase("CoreElement"))
			return CORE_ELEMENT;
		if(string.equalsIgnoreCase("MEDIA_BROADCAST")||string.equalsIgnoreCase("MEDIA & BROADCAST")||
				string.equalsIgnoreCase("MEDIA/BROADCAST"))
			return MEDIA_BROADCAST;
		if(string.equalsIgnoreCase("Voice Switch"))
			return VOICE_SWITCH;
		if(string.equalsIgnoreCase("PS Core"))
			return PS_CORE;
		if(string.equalsIgnoreCase("NGN Core"))
			 return NGN_CORE;
		if(string.equalsIgnoreCase("IMS Core"))
			 return IMS_CORE;
		 if(string.equalsIgnoreCase("CS Core"))
			 return CS_CORE;
		 if(string.equalsIgnoreCase("OSS"))
			 return OSS;
		 if(string.equalsIgnoreCase("TDM Exchange"))
			 return TDM_EXCHANGE;
													
		else
		 return null;
		
	}
}
	

