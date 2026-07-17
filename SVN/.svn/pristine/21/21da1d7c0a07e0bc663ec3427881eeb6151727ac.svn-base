package com.nettom.ace.ucmdb.ui.views.container.passivecategory;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.ui.explorer.views.PassiveCategoryCatalogView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvPassiveCategoryCatalogPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CATALOG, layout = InvPassiveCategoryCatalogPage.class)
public class PassiveCategoryCatalogViewContainer extends ContentContainer<InvPassiveCategory> {

	private static final long serialVersionUID = 2845916831598803187L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new PassiveCategoryCatalogView(UcmdbServices.getInstance().getInvPassiveCategoryService(),
				PossibleNodeType.PassiveCatalog));
	}
}
