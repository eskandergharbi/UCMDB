package com.nettom.ace.ucmdb.ui.views.container.rnc;

import com.nettom.ace.ucmdb.domain.model.view.logical.InvRanInterface;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.RanInterfaceAbstractPage;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.ParentLayout;
@ParentLayout(RncDetailsView.class)
public class RanInterfaceRncPage extends  RanInterfaceAbstractPage<InvRanInterface,String>{

	/**
	 *
	 */
	private static final String RAN_INTERFACES = getTranslation("ucmdb.page.tab.ranInterfaces");
	private static final String EDIT_RAN = getTranslation("ucmdb.page.tab.edit.ran");

	private static final long serialVersionUID = 7715229359506988884L;

	public RanInterfaceRncPage() {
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
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		if(reportTab==null)
			reportTab=openTab(getReportTabTitle(), RanInterfaceRncContainer.class,false,elementObjectId);
		buidTabBeforeEnter(NEW_RAN_INTERFACE,EDIT, RanInterfaceEditRncContainer.class, RanInterfaceEditRncContainer.class, event);
	}

}
