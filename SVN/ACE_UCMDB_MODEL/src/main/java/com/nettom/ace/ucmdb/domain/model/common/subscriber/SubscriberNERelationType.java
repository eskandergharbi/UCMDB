package com.nettom.ace.ucmdb.domain.model.common.subscriber;


public enum SubscriberNERelationType {
	
	Data,Voice,GPON,DP_AP,CABINET,OPTICAL_SPLITTER,MDF_VERTICAL,MDF_HORIZONTAL,CABINET_PRINCIPAL,CABINET_SECONDARY, PHYSICAL_PORT;
	
	public String toString()
	{
		switch (this)
		{
			case MDF_HORIZONTAL:
				return "Horizontal";
			case MDF_VERTICAL:
				return "Vertial";
			case CABINET_PRINCIPAL:
				return "Primary";
			case CABINET_SECONDARY:
				return "Secondary";
			case DP_AP:
				return "DP Port";
			default:
				return super.toString();
		}
	}
}
