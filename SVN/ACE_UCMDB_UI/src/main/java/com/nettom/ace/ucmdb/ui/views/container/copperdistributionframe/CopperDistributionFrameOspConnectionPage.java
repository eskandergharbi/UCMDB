package com.nettom.ace.ucmdb.ui.views.container.copperdistributionframe;

import com.nettom.ace.ucmdb.domain.model.view.network.InvCopperDistributionFrame;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.common.AbstractSubPage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(CopperDistributionFrameDetailsView.class)
public class CopperDistributionFrameOspConnectionPage extends AbstractSubPage<InvCopperDistributionFrame, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6433275687026760843L;

	public CopperDistributionFrameOspConnectionPage() {
		super(UcmdbServiceProvider.getInstance().getInvCopperDistributionFrameService());
	}

	@Override
	protected String getSubParamName() {
//		return "ospconnectionid";
		return AppConst.OSPCONEECTIONID;
	}
	@Override
	protected String getReportTabTitle() {
 		return "Osp Connections";
	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if(reportTab==null)
			reportTab=openTab(getReportTabTitle(), CopperDistributionFrameOspConnectionViewContainer.class,false,elementObjectId);
		buidTabBeforeEnter("New Osp Connection","Edit ", CopperDistributionFrameOspConnectionEditContainer.class, CopperDistributionFrameOspConnectionEditContainer.class, event);
	}

}
