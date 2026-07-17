package com.nettom.ace.ucmdb.ui.views.networkelement;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.PgwType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvPgw;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.data.provider.DataProvider;
import com.vaadin.flow.router.QueryParameters;

public class PgwEditComponent extends NetworkElementEditComponent<InvPgw, PgwType> {

	/**
	 * 
	 */
	private static final long serialVersionUID = -8555981779864897292L;

	public PgwEditComponent(String elementId, GisContext mapBuilder, QueryParameters queryParameters) {
		super(UcmdbServices.getInstance().getInvPgwService(), elementId, PossibleNodeType.PGW, mapBuilder,InvPgw.class, queryParameters.getParameters());
	}

	@Override
	protected DataProvider<PgwType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchPgwTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getPgwService().savePgw((InvPgw)this.getInvNode(),getSelectedVersionId(),false);
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.PGW;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getPgwLayerService().getLayerId();
	}
}
