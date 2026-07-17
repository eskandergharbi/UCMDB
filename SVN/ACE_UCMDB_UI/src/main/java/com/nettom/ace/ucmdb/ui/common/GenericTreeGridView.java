package com.nettom.ace.ucmdb.ui.common;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.treegrid.TreeGrid;
import com.vaadin.flow.data.provider.hierarchy.AbstractBackEndHierarchicalDataProvider;

public abstract class GenericTreeGridView<E, F, S extends AbstractBackEndHierarchicalDataProvider<E, F>> extends VerticalLayout {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	TreeGrid<E> treeGrid = new TreeGrid<>();

	public GenericTreeGridView(S dataProvider) {
		treeGrid.setWidthFull();
		treeGrid.setHeightFull();
		treeGrid.setDataProvider(dataProvider);

		treeGrid.setSelectionMode(TreeGrid.SelectionMode.SINGLE);

		add(treeGrid);

	}
	protected abstract boolean canActivate() ;

}
