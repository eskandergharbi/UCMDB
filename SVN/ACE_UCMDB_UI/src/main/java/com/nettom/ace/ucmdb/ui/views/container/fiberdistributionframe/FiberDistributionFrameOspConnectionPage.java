package com.nettom.ace.ucmdb.ui.views.container.fiberdistributionframe;

import com.nettom.ace.ucmdb.domain.model.view.network.InvFiberDistributionFrame;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.common.AbstractSubPage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(FiberDistributionFrameDetailsView.class)
public class FiberDistributionFrameOspConnectionPage extends AbstractSubPage<InvFiberDistributionFrame, String> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6433275687026760843L;

	public FiberDistributionFrameOspConnectionPage() {
		super(UcmdbServiceProvider.getInstance().getInvOdfService());
	}

	@Override
	protected String getSubParamName() {
//		return "ospconnection";
		return AppConst.OSPCONEECTIONID;
	}

	@Override
	protected String getReportTabTitle() {
		return "Osp Connections";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if (reportTab == null)
			reportTab = openTab(getReportTabTitle(), FiberDistributionFrameOspConnectionContainer.class, false,
					elementObjectId);

		buidTabBeforeEnter("New Osp Connection", "Edit ", FiberDistributionFrameOspConnectionEditContainer.class,
				FiberDistributionFrameOspConnectionEditContainer.class, event);
	}

}
