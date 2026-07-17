package com.nettom.ace.ucmdb.ui.explorer;

import java.util.Arrays;
import java.util.List;

import com.mobinets.nep.vaadin.custom.ui.explorer.ExplorerCrudPanel;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.component.AbstractField.ComponentValueChangeEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasElement;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.function.ValueProvider;
import com.vaadin.flow.router.AfterNavigationEvent;
import com.vaadin.flow.router.ParentLayout;
import com.vaadin.flow.router.QueryParameters;
import com.vaadin.flow.router.RouterLayout;

/**
 * Copyright (C) MobiNetS SAL All Rights Reserved.
 *
 * @author majouz
 */
@ParentLayout(UcmdbViewLayout.class)
public class UcmdbItemViewLayout extends ExplorerCrudPanel<UcmdbItem> 
		implements RouterLayout {
	
	private static final long serialVersionUID = 1L;
	
	Grid<UcmdbItem> grid;

	public UcmdbItemViewLayout() {
		super(UcmdbItem.class);
	}
	
	@Override
	protected void setupGrid(Grid<UcmdbItem> grid) {
		super.setupGrid(grid);
		this.grid = grid;
	}

	@Override
	protected Component buildDetailPanel(UcmdbItem selected) {
		return null;//no need forthis feature we use navigate instead
	}
	
	@Override
	protected ValueProvider<UcmdbItem, String> getNameColumnValueProvider() {		
		return UcmdbItem::getLabel;
	}
	
	@Override
	public void setParameter(List<String> parameters, QueryParameters queryParamerters) {
	}
	
	@Override
	public void afterNavigation(AfterNavigationEvent event) {
	}
	
	@Override
	public String getPageTitle() {
		return "ucmdb explorer ";
	}

	
	
	@Override
	public final void showRouterLayoutContent(HasElement content) {
		setDetailComponent(null);
		Component target = null;
		if (content != null) {
			target = content.getElement().getComponent()
					.orElseThrow(() -> new IllegalArgumentException("PageLayout content must be a Component"));
		}
		setDetailComponent(target);
	}
	
	@Override
	protected List<UcmdbItem> findAll() {
		
//		final List<Group> userGroupList = getUserAdminManager().getAllGroups();
//		return userGroupList;
		return Arrays.asList(
				 
		);
	}
	
	@Override
	public void valueChangeListener(ComponentValueChangeEvent<Grid<UcmdbItem>, UcmdbItem> event) {
		UcmdbItem ci = (UcmdbItem)event.getValue();
		if (ci != null) {
			UcmdbUIUtils.navigate(ci.getNavTarget());
		}
		else {
			setDetailComponent(null);
		}
		
	}
	
	

}
