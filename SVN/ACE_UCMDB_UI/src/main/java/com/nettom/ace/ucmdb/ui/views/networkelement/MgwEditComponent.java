package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.MgwType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvMgw;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class MgwEditComponent extends NetworkElementEditComponent<InvMgw, MgwType>{

	/**
	 * 
	 */
	private static final long serialVersionUID = -8976809425101592010L;

	public MgwEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvMgwService(), elementId, PossibleNodeType.MGW, mapBuilder,InvMgw.class, queryParameters.getParameters());
	}
 
	@Override
	protected DataProvider<MgwType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchMgwTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getMgwService().saveMgw((InvMgw)this.getInvNode(),getSelectedVersionId(),false);
		
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.MGW;
	}
	
	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getMgwLayerService().getLayerId();
	}
 
}
