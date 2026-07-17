package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.network.gsm.InvExchange;
import com.nettom.ace.ucmdb.domain.model.view.network.gsm.QInvExchange;
import com.nettom.ace.ucmdb.domain.service.view.InvExchangeService;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ExchangeCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.EXCHANGE, layout = InventoryLayout.class)
public class ExchangeView extends GenericEntityCrudView<InvExchange, String>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3295813650049786027L;
	
	protected static final String INSERT_DATE=getTranslation("ucmdb.view.nodeb.insert.date.report");
	protected static final String CHANGE_DATE=getTranslation("ucmdb.view.nodeb.change.date.report");
	protected static final String INSTALL_DATE=getTranslation("ucmdb.view.nodeb.install.date.report"); 

	public ExchangeView(InvExchangeService service) {
		super(QInvExchange.invExchange, service);
		
	}
	
	@Override
	protected void addButtons() {		
		addImportCsvButton(ExchangeCsvImportContainer.class);
		super.addButtons();
	}
	
	@Override
	protected void setupGrid() {
		super.setupGrid();
		
		addLocaleDateColumn(InvExchange::getInstallationDate,"installationDate", INSTALL_DATE,UcmdbConstantUtils.getChoiceOfDateFormat(),QInvExchange.invExchange.installationDate);
		addLocaleDateColumn(InvExchange::getInsertdate,"insertdate", INSERT_DATE,UcmdbConstantUtils.getChoiceOfDateFormat(),QInvExchange.invExchange.insertdate);
		addLocaleDateColumn(InvExchange::getChangedate,"changedate", CHANGE_DATE,UcmdbConstantUtils.getChoiceOfDateFormat(),QInvExchange.invExchange.changedate);
		
	}

}
