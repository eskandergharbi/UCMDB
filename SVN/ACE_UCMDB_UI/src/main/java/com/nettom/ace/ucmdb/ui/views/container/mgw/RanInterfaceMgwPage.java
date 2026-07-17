package com.nettom.ace.ucmdb.ui.views.container.mgw;

import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterface;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.RanInterfaceAbstractPage;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
@ParentLayout(MgwDetailsView.class)
public class RanInterfaceMgwPage extends  RanInterfaceAbstractPage<InvRanInterface,String>{

	/**
	 *
	 */
	private static final String RAN_INTERFACES = getTranslation("ucmdb.page.tab.ranInterfaces");
	private static final String EDIT_RAN = getTranslation("ucmdb.page.tab.edit.ran");

	private static final long serialVersionUID = 7715229359506988884L;

	public RanInterfaceMgwPage() {
		super(UcmdbServices.getInstance().getInvRanInterfaceService());
	}


	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	@Override
	protected String getReportTabTitle() {
		return RAN_INTERFACES;
	}
	@Override
	protected InvRanInterface loadSelectedElement(String editedelementId) {
		return new InvRanInterface();
	}


	@Override
	protected String getObjectId(InvRanInterface selectedElement) {
		return "";
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if(reportTab==null)
			reportTab=openTab(getReportTabTitle(), RanInterfaceMgwContainer.class,false,elementObjectId);

		buidTabBeforeEnter("New Ran Interface","Edit ", RanInterfaceEditMgwContainer.class, RanInterfaceEditMgwContainer.class, event);
	}

}
