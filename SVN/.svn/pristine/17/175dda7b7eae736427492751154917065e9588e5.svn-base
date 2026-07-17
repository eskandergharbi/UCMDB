package com.nettom.ace.ucmdb.ui.views.container.idu;

import java.util.Collections;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.model.catalog.transmission.IduTypeCategory;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.views.IduView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvIduPage;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.IDU, layout = InvIduPage.class)
public class InvIduViewContainer extends ContentContainer<InvIdu> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		// Read iduTypeCategory from query parameters
		IduTypeCategory iduTypeCategory = null;
		Optional<String> iduTypeCategoryOpt = queryParameters
				.getOrDefault(AppConst.TYPE_CATEGORY, Collections.emptyList())
				.stream()
				.findFirst();
		
		if (iduTypeCategoryOpt.isPresent()) {
			String categoryStr = UcmdbUIUtils.urlDecode(iduTypeCategoryOpt.get());
			iduTypeCategory = IduTypeCategory.fromString(categoryStr);
		}else
		{
			 
			queryParameters.put(AppConst.TYPE_CATEGORY, Collections.singletonList(IduTypeCategory.MW_IDU.toString()));
			UcmdbUIUtils.navigate("inv/idu",new QueryParameters(queryParameters));
		}
		
		setContent(new IduView(UcmdbServices.getInstance().getInvIduService(), iduTypeCategory));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.IDU_SHOW_REPORT);
	}
}
