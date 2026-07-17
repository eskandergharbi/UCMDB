package com.nettom.ace.ucmdb.ui.views.networkelement;

import java.util.List;
import java.util.Map;

import com.mobinets.nep.client.backend.repository.AbstractEntityRepository;
import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.catalog.IduType;
import com.nettom.ace.ucmdb.domain.model.catalog.NodeType;
import com.nettom.ace.ucmdb.domain.model.network.pointtemplate.PointTemplateElements.PointElementType;
import com.nettom.ace.ucmdb.domain.model.view.network.InvIdu;
import com.nettom.ace.ucmdb.domain.service.NetworkElementService;
import com.nettom.ace.ucmdb.ui.gis.GisContext;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.vaadin.flow.data.provider.DataProvider;

public class IduEditComponent extends NetworkElementEditComponent<InvIdu, IduType> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	public IduEditComponent(String elementId, GisContext mapBuilder, Map<String, List<String>> queryParameters) {
		super(UcmdbServices.getInstance().getInvIduService(), elementId, PossibleNodeType.IDU, mapBuilder,
				InvIdu.class, queryParameters);
	}

	public IduEditComponent(
			NetworkElementService<InvIdu, String, ? extends AbstractEntityRepository<InvIdu, String>> entityService,
			String elementId, PossibleNodeType nodeType, GisContext gmapBuilder) {
		super(entityService, elementId, nodeType, gmapBuilder, InvIdu.class);
	}

	@Override
	protected DataProvider<? extends NodeType, String> getNodeTypes() {
		return UcmdbServices.getInstance().getUcmdbDataProvider().fetchIduTypes();
	}

	@Override
	protected void saveAction() throws UcmdbException {
		UcmdbServices.getInstance().getIduService().saveIdu(editedElement, getSelectedVersionId(), false);
		if (!isEditView) {
			this.forcePageLeaving = true;
//			UcmdbUIUtils.navigate("inv/idu-page/" + this.editedElement.getObjectId() + "/general");
			UcmdbUIUtils.navigateToEditForm(this.editedElement.getObjectId(), AppRouteConstant.INV_IDU_PAGE);
		}
	}

	@Override
	protected PointElementType getPointElementType() {
		return PointElementType.IDU;
	}

	@Override
	protected String getLayerId() {
 		return UcmdbServices.getInstance().getIduLayerService().getLayerId();
	}
}