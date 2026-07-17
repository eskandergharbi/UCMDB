package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.InvUsedVlan;
import com.nettom.ace.ucmdb.domain.model.view.QInvUsedVlan;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;

public class UsedVlanView extends GenericEntityCrudView<InvUsedVlan, String> {

	private static final long serialVersionUID = 1L;

	public UsedVlanView(String elementObjectId, PossibleNodeType nodeType) {
		super(QInvUsedVlan.invUsedVlan, UcmdbServiceProvider.getInstance().getInvUsedVlanService());

		NepObject nepObject = UcmdbServices.getInstance().getVersionService().loadNepObject(nodeType, elementObjectId,
				UcmdbConstantUtils.getSelectedVersionId());

		StringPath versionId = QInvUsedVlan.invUsedVlan.versionId;

		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);

		Predicate p = filters.addFilter(versionId,
				versionId.eq(selectedVersion.getIdVersion()).and(QInvUsedVlan.invUsedVlan.id.eq(nepObject.getId()))
						.and(QInvUsedVlan.invUsedVlan.nodeType.eq(nodeType)));

		dataProvider.setFilter(p);
		dataProvider.refreshAll();
		exportItem(UcmdbActionConst.getUsedVlanPermission(nodeType).get("export"));
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ROUTER_USED_VALN_REPORT);
	}
}