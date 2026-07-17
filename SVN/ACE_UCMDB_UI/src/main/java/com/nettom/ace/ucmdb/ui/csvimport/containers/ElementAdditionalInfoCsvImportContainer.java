package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.service.csvhandler.ElementAdditionalInfoClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.InvElementAdditionalInforamtionPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.ELEMENT_ADDITIONAL_INFO_PAGE_IMPORT, layout = InvElementAdditionalInforamtionPage.class)
public class ElementAdditionalInfoCsvImportContainer extends ImportCsvContainer<InvAdditionalInformation> {

	private static final long serialVersionUID = 1L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.ADDITIONALINFO,
				new ElementAdditionalInfoClientCsvHandler()));
	}
}