package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.rsvp.Rsvp;
import com.nettom.ace.ucmdb.domain.service.csvhandler.RsvpClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.RsvpPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.RSVP_IMPORT, layout = RsvpPage.class)
public class RsvpCsvImportContainer extends ImportCsvContainer<Rsvp> {

	private static final long serialVersionUID = 6900284135775692393L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.RSVP, new RsvpClientCsvHandler()));
	}
}
