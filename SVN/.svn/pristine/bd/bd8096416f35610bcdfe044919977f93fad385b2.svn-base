package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MscType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMsc;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class MscEditComponent extends NetworkElementEditComponent<InvMsc, MscType>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1277416558127113394L;

	public MscEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvMscService(), elementId, PossibleNodeType.MSC, mapBuilder,InvMsc.class, queryParameters.getParameters());
	}
 
	@Override
	protected DataProvider<MscType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchMscTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMscService().saveMsc((InvMsc)this.getInvNode(),getSelectedVersionId(),false);
		
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MSC;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getMscLayerService().getLayerId();
	}
}
