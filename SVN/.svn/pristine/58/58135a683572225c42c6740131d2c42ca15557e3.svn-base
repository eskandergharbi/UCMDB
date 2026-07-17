package com.nettom.ace.ucmdb.domain.model.configuration;

import com.mobinets.toolbox.ua.ModuleEnum;

public interface IBeanConfiguration {
	
	public enum NEPBundles {
		nep,
		npt,
		dwdm,
		mpls,
		mw,
		ran,
		wf,
		userAdmin,
		lv,
		financialModel,
		pmDashboardModule, faultManagement,mobile;
		
		public ModuleEnum toModule() {
			switch(this) {
			case dwdm:
				return ModuleEnum.OSP;
			case mpls:
				return ModuleEnum.IPMPLS;
			case mw:
				return ModuleEnum.MW;
			case nep:
				return ModuleEnum.TX;
			case npt:
				return ModuleEnum.TX;
			case ran:
				return ModuleEnum.RAN;
			case userAdmin:
				return ModuleEnum.UA;
			case wf:
				return ModuleEnum.WF;
			case lv:
				return ModuleEnum.LV;
			default:
				return null;
			
			}
		}
	
	};
	

}
