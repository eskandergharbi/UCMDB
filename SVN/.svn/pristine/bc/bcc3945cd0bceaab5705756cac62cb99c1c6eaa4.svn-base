package com.nettom.ace.ucmdb.ui.views.container.nepgeneralpreferences;

import com.nettom.ace.ucmdb.domain.model.NamingRules;
import com.nettom.ace.ucmdb.ui.explorer.views.NamingRulesView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.NamingRulesPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NAMING_RULES, layout = NamingRulesPage.class)
public class NamingRulesViewContainer extends ContentContainer<NamingRules>{

	private static final long serialVersionUID = 2845916831598803187L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent( new NamingRulesView(UcmdbServices.getInstance().getNamingRulesService()));
	}
}