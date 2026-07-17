package com.nettom.ace.ucmdb.domain.model.common.customer;


public enum CustomerGroup {
	EGOV, CORP, BANKNET, WHOLESALE, Financial_Sector, E_Gov_Sector, Government_Sector, Industrial_Sector, Oil_And_Gas_Sector,
	Regional_SME, Services_Sector, SME_Muscat_Region, BMB_Sales_Corporate_Sales_Consumer, Dhofar_Sales_Corporate_Sales_Consumer;
	
	public static CustomerGroup valueOfString(String value){
		if(value==null || value.isEmpty())
			return null;
		if(EGOV.toString().equalsIgnoreCase(value))
			return EGOV;
		if(CORP.toString().equalsIgnoreCase(value))
			return CORP;
		if(BANKNET.toString().equalsIgnoreCase(value))
			return BANKNET;
		if(WHOLESALE.toString().equalsIgnoreCase(value))
			return WHOLESALE;
		if (Financial_Sector.toString().equalsIgnoreCase(value) || "Financial Sector".equalsIgnoreCase(value))
			return Financial_Sector;
		if (E_Gov_Sector.toString().equalsIgnoreCase(value) || "E-Gov Sector".equalsIgnoreCase(value))
			return E_Gov_Sector;
		if (Government_Sector.toString().equalsIgnoreCase(value) || "Government Sector".equalsIgnoreCase(value))
			return Government_Sector;
		if (Industrial_Sector.toString().equalsIgnoreCase(value) || "Industrial Sector".equalsIgnoreCase(value))
			return Industrial_Sector;
		if (Oil_And_Gas_Sector.toString().equalsIgnoreCase(value) || "Oil & Gas Sector".equalsIgnoreCase(value))
			return Oil_And_Gas_Sector;
		if (Regional_SME.toString().equalsIgnoreCase(value) || "Regional SME".equalsIgnoreCase(value))
			return Regional_SME;
		if (Services_Sector.toString().equalsIgnoreCase(value) || "Services Sector".equalsIgnoreCase(value))
			return Services_Sector;
		if (SME_Muscat_Region.toString().equalsIgnoreCase(value) || "SME Muscat Region".equalsIgnoreCase(value))
			return SME_Muscat_Region;
		if (BMB_Sales_Corporate_Sales_Consumer.toString().equalsIgnoreCase(value)
				|| "BMB Sales Corporate Sales Consumer".equalsIgnoreCase(value))
			return BMB_Sales_Corporate_Sales_Consumer;
		if (Dhofar_Sales_Corporate_Sales_Consumer.toString().equalsIgnoreCase(value)
				|| "Dhofar Sales Corporate Sales Consumer".equalsIgnoreCase(value))
			return Dhofar_Sales_Corporate_Sales_Consumer;
		return null;
	}
	
	@Override
	public String toString() {
		switch (this){
		case EGOV:
			return "EGOV";
		case CORP:
			return "CORP";
		case BANKNET:
			return "BANKNET";
		case WHOLESALE:
			return "WHOLESALE";
		case Financial_Sector:
			return "Financial Sector";
		case E_Gov_Sector:
			return "E-Gov Sector";
		case Government_Sector:
			return "Government Sector";
		case Industrial_Sector:
			return "Industrial Sector";
		case Oil_And_Gas_Sector:
			return "Oil & Gas Sector";
		case Regional_SME:
			return "Regional SME";
		case Services_Sector:
			return "Services Sector";
		case SME_Muscat_Region:
			return "SME Muscat Region";
		case BMB_Sales_Corporate_Sales_Consumer:
			return "BMB Sales Corporate Sales Consumer";
		case Dhofar_Sales_Corporate_Sales_Consumer:
			return "Dhofar Sales Corporate Sales Consumer";
		default:
			return null;
		}
	}
}