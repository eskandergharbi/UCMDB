package com.nettom.ace.ucmdb.ui.views.container.passivecategory;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.ui.explorer.views.PassiveCategoryNodeView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvPassiveCategoryNodePage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NODE, layout = InvPassiveCategoryNodePage.class)
public class PassiveCategoryNodeViewContainer extends ContentContainer<InvPassiveCategory> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5343173534458088456L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new PassiveCategoryNodeView(UcmdbServices.getInstance().getInvPassiveCategoryService(),
				PossibleNodeType.PASSIVENODE));
	}

}
