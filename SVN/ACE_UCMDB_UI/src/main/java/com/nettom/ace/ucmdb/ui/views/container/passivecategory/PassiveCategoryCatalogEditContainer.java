package com.nettom.ace.ucmdb.ui.views.container.passivecategory;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveCategory;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.form.InvPassiveCategoryCatalogEditForm;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.CATALOG_GENERAL, layout = PassiveCategoryCatalogDetailsView.class)
public class PassiveCategoryCatalogEditContainer extends ContentContainer<InvPassiveCategory>{

	private static final long serialVersionUID = 5033716833728714129L;
	
	public PassiveCategoryCatalogEditContainer() {

	}
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new InvPassiveCategoryCatalogEditForm(elementObjectId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.getPreferencesPermission(PossibleNodeType.PassiveCatalog).get("update"));
	}
}
