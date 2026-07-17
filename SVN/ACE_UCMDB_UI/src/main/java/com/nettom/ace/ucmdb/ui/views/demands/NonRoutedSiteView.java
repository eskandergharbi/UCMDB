package com.nettom.ace.ucmdb.ui.views.demands;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Pageable;

import com.nettom.ace.ucmdb.domain.model.dto.btsDemands.NonRoutedSiteDto;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.ui.common.GenericView;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;
@Route(value = AppRouteConstant.NON_ROUTED_SITE_REPORT, layout = InventoryLayout.class)
public class NonRoutedSiteView extends GenericView<NonRoutedSiteDto> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	 private final VersionService service;
	public NonRoutedSiteView(VersionService service) {
		 this.service = service;
		addButtons();
	    }
	@Override
	protected List<Expression<?>> getExpression() {
		 return new ArrayList<Expression<?>>();
	}



	   @Override
	    public long count(Predicate... filters) {
	        return service.countNonRoutedSites(getSelectedVersionId(), filters);
	    }

	   

	@Override
	public List<NonRoutedSiteDto> fetch(List<Expression<?>> projection, Pageable pageable, Predicate... filters) {
		 return service
	                .findNonRoutedSites(getSelectedVersionId(), pageable, filters)
	                .getContent();
	}
	protected void setupGrid() {
		addColumn(NonRoutedSiteDto::getSiteName, "site_name_key", getTranslation("ucmdb.view.nonRoutedSiteView.siteName"), null);
		addColumn(NonRoutedSiteDto::getAdjSites, "adj_sites_Key", getTranslation("ucmdb.view.nonRoutedSiteView.adjSites"),null);
	addColumn(NonRoutedSiteDto::getAdjRoutedSites, "adj_routed_sites_key", getTranslation("ucmdb.view.nonRoutedSiteView.adjRoutedSites"),null);
		addColumn(NonRoutedSiteDto::getDependentSites, "dependent_sites_name_key", getTranslation("ucmdb.view.nonRoutedSiteView.dependentSites"), null);
		addColumn(NonRoutedSiteDto::getMisc, "misc_key", getTranslation("ucmdb.view.nonRoutedSiteView.misc"), null);
		addColumn(NonRoutedSiteDto::getRan, "ran_key", getTranslation("ucmdb.view.nonRoutedSiteView.ran"), null);
		addColumn(NonRoutedSiteDto::getRanController, "ran_controller_key", getTranslation("ucmdb.view.nonRoutedSiteView.ranController"),null);
			addColumn(NonRoutedSiteDto::getCore, "core_key", getTranslation("ucmdb.view.nonRoutedSiteView.core"), null);
			
		super.setupGrid();
	}
	protected void addButtons() {
		Button importCsv = new Button("Import");
		//TODO
	addToolbarButton(importCsv);
	}
	
}
