package com.nettom.ace.ucmdb.ui.views.container.sgsn;

import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterface;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.RanInterfaceAbstractPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
@ParentLayout(InvSgsnDetailsView.class)
public class RanInterfaceSgsnPage extends  RanInterfaceAbstractPage<InvRanInterface,String>{

	/**
	 *
	 */ 
	private static final long serialVersionUID = 7715229359506988884L;

	public RanInterfaceSgsnPage() {
		super(UcmdbServices.getInstance().getInvRanInterfaceService());
	}


	@Override
	protected String getReportTabTitle() {
		return RAN_INTERFACES;
	}
 
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if(reportTab==null)
			reportTab=openTab(getReportTabTitle(), RanInterfaceSgsnContainer.class,false,elementObjectId);
		buidTabBeforeEnter("New Ran Interface","Edit ", RanInterfaceEditSgsnContainer.class, RanInterfaceEditSgsnContainer.class, event);
	}

}
