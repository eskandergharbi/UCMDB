package com.nettom.ace.ucmdb.ui.views.container.passivenode;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.PassiveCatalogEditComponent;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.PASSIVE_CATALOG_GENERAL, layout = PassiveCatalogDetailsView.class)
public class PassiveCatalogEditContainer extends ContentContainer<InvPassiveElement> {

	private static final long serialVersionUID = -6474363748907296027L;

	protected GisContext gmapBuilder;
	protected PassiveCatalogEditComponent passiveCatalogEditComponent;

	public PassiveCatalogEditContainer(GisContext builder) {
		this.gmapBuilder = builder;
	}

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		InvPassiveElement invPassiveElement = UcmdbServices.getInstance().getInvPassiveElementService()
				.findCatalogByName(elementObjectId);
		if (invPassiveElement == null)
			passiveCatalogEditComponent = new PassiveCatalogEditComponent(
					UcmdbServices.getInstance().getInvPassiveElementService(), elementObjectId,
					PossibleNodeType.PassiveCatalog, gmapBuilder);
		if (passiveCatalogEditComponent == null)
			passiveCatalogEditComponent = new PassiveCatalogEditComponent(
					UcmdbServices.getInstance().getInvPassiveElementService(), invPassiveElement.getId(),
					PossibleNodeType.PassiveCatalog, gmapBuilder);
		setContent(passiveCatalogEditComponent);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_PASSIVE_CATALOG);
	}
}
