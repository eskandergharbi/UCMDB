package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.Operator;
import com.nettom.ace.ucmdb.domain.model.QOperator;
import com.nettom.ace.ucmdb.ui.csvimport.containers.OperatorCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.Route;
 
@Route(value = "operators", layout = InventoryLayout.class)
public class OperatorView extends GenericEntityCrudView <Operator,String>{
 
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
 
	public OperatorView() {
		super(QOperator.operator, UcmdbServiceProvider.getInstance().getOperatorService());
	}
	
	
	@Override
	protected void setupGrid() {
 
 
		addColumn(Operator::getName, "name", "Name", QOperator.operator.name);
		addColumn(Operator::getColor, "color", "Color", QOperator.operator.color);
		addColumn(Operator::getIsDefault, "default", "Default", QOperator.operator.isDefault);
		super.setupGrid();
	}
	
	@Override
	protected void addButtons() {
		addImportCsvButton(OperatorCsvImportContainer.class);
		super.addButtons();
	}
 
}
