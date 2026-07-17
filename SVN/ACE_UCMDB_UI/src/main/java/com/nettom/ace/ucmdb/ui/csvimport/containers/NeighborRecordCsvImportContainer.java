package com.nettom.ace.ucmdb.ui.csvimport.containers;

import com.nettom.ace.ucmdb.domain.model.treenode.IconNode.NODES;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvNeighbordRecord;
import com.nettom.ace.ucmdb.domain.service.csvhandler.NeighborRecordClientCsvHandler;
import com.nettom.ace.ucmdb.ui.csvimport.CsvImportComponent;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.ne.NeighborRecordPage;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NEIGHBOR_RECOED_IMPORT, layout = NeighborRecordPage.class)
public class NeighborRecordCsvImportContainer extends ImportCsvContainer<InvNeighbordRecord> {

	private static final long serialVersionUID = -7768783635824960455L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new CsvImportComponent(NODES.NEIGHBOR_RECORD.toString(), new NeighborRecordClientCsvHandler()));
	}
}