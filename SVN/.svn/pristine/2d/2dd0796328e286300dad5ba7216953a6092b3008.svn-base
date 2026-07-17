package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.npt.NptConstants;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTrauBoard;
import com.nettom.ace.ucmdb.domain.service.csvhandler.TrauBoardClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.InvTrauBoardPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.TRAU_BOARD_IMPORT, layout = InvTrauBoardPage.class)
public class TrauBoardCsvImportContainer extends ImportCsvContainer<InvTrauBoard>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3064752693070787734L;
	
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NptConstants.TRAUBOARD ,new TrauBoardClientCsvHandler()));
	}

}
