package com.nettom.ace.ucmdb.ui.views;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.ui.common.CommonForm;

public class CiscoQosComponent extends CommonForm{

	/**
	 * 
	 */
	private static final long serialVersionUID = -2502321448676777826L;
	private InvRouter invRouter;
	
	public CiscoQosComponent(InvRouter invRouter) {
		this.invRouter = invRouter;
	}

}
