package com.nettom.ace.ucmdb.domain.model.autoimporter;


/**
 * @author osarih
 */

public enum ImporterConnector {
	
	// Manufacturers
		Alcatel_Alu16xx("ALU"),Alcatel_AluDwdm1350OmsNtr105("ALU"),Alcatel_AluEptv36("ALU"),Alcatel_AluIp77507705("ALU"),Alcatel_AluOms1350McmlV030X("ALU"),Alcatel_Alu1830("ALU"),
		Alcatel_Dwdm16xx("ALU"),Alcatel_Mpr9500E("ALU"),Alcatel_OmsMtosi("ALU"),Cisco_CiscoIpVrf("Cisco"),Cisco_IpRouteMap("Cisco"),Cisco_Ons15454Sdh("Cisco"),Cisco_ST12x("Cisco"),Cramer_CramerVf(""),
		 Ericsson_Mle("Ericsson"),Ericsson_R3("Ericsson"),Ericsson_R3_TN("Ericsson"),FlexiNsn_FlexiNsn("NSN"),Huawei_M2000("Huawei"),Huawei_HuaweiNeRouters("Huawei"),Huawei_U2V1R0("Huawei"),Huawei_Fixed_Access("Huawei"),huawei_Fixed_Ngn("Huawei"),Nsn_NetViewerV10("NSN"),NsnCore_NsnCoreNeTact("NSN"),
		 Sagem_SagemAdm("SAGEM"),Siae_Tellabs("SIAE"),Siae_SiaeAlcPlus2("SIAE"),Tellabs_Inm8000("Tellabs"),Zte_Zte("ZTE"),Nera_NetMaster_R12000("Nera"),Alu_Awy_Mpr("ALU"),Hughes_Ab9800_R011908("Hughes"),
			NsnCore_NeTact_Rg20Ru30("NSN"),Hughes_Tellabs("Hughes"),Nera_Tellabs("Nera"),Nec("NEC"),
		ALU_OMP_R("ALU"),
		IONOG(""),
		NERA("Nera"),Alcatel_Omni_Switch("ALU"),SIAE_AGS20_AlfoPlus("SIAE"),
		ALU_MW("ALU"),
		Cisco_IP("Cisco"),
		Ethernet(""), VC12(""), Juniper_IP("Juniper"), Avaya_IP("Avaya"),
			
		
		// Customers
		Alfa(""),  Iam(""),  Inwi(""),  Meditel(""),  MtcTouch(""),  Oci(""),  OrangeKenya(""),  SyriaTel(""),  Tunisiana(""),  Vodacom(""),  Wataniya(""),  Zain(""), VF_India(""),  Tellabs_TellabsIpVrf(""),  Tellabs_IpRouteMap(""), VHA(""),  ZainKuwait(""),  Alfa3x(""),  Ericsson_Rbs(""), 
		CellC(""), MtnIran(""),  ooredooMyan(""),  Mobinil(""), FiberHome("FiberHome");

		ImporterConnector(String vendor) {
			this.vendor = vendor;
		}
		
		public  String getVendor() {
			return this.vendor ;
		}
		
		private String vendor;
}
