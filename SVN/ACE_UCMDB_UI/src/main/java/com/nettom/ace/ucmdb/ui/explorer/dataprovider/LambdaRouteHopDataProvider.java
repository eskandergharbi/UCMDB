package com.nettom.ace.ucmdb.ui.explorer.dataprovider;

import java.util.stream.Stream;

import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaRouteHop;
import com.vaadin.flow.data.provider.hierarchy.AbstractBackEndHierarchicalDataProvider;
import com.vaadin.flow.data.provider.hierarchy.HierarchicalQuery;
import com.vaadin.flow.spring.annotation.SpringComponent;

@SpringComponent
public class LambdaRouteHopDataProvider extends AbstractBackEndHierarchicalDataProvider<InvLambdaRouteHop,Void>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5572965836979921066L;

	@Override
	public int getChildCount(HierarchicalQuery<InvLambdaRouteHop, Void> query) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean hasChildren(InvLambdaRouteHop item) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	protected Stream<InvLambdaRouteHop> fetchChildrenFromBackEnd(HierarchicalQuery<InvLambdaRouteHop, Void> query) {
		// TODO Auto-generated method stub
		return null;
	}

}
