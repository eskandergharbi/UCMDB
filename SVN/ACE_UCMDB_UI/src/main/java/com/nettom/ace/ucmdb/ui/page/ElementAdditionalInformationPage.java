package com.nettom.ace.ucmdb.ui.page;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.service.view.InvAdditionalInformationService;
import com.nettom.ace.ucmdb.ui.explorer.UcmdbViewLayout;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.explorer.views.ElementAdditionalInformationView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ELEMENT_ADDITIONAL_INFORMATION, layout = InventoryLayout.class)
public class ElementAdditionalInformationPage extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	public ElementAdditionalInformationPage(InvAdditionalInformationService service,
			PossibleNodeType possibleNodeType) {
		ElementAdditionalInformationView additionalInformationView = new ElementAdditionalInformationView(service,
				possibleNodeType);
		add(additionalInformationView);
	}

	public ElementAdditionalInformationPage() {
		ElementAdditionalInformationView additionalInformationView = new ElementAdditionalInformationView(
				UcmdbServiceProvider.getInstance().getInvAdditionalInformationService());
		add(additionalInformationView);
	}
}
