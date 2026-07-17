package com.nettom.ace.ucmdb.ui.explorer.views;

import javax.transaction.Transactional;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvTransmissionLink;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvTransmissionLink;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;

public class InternalLinksView extends GenericEntityCrudView<InvTransmissionLink, String> {

	private static final long serialVersionUID = -8020044362167647880L;

	public InternalLinksView(InvTransmissionLinkService service) {
		super(QInvTransmissionLink.invTransmissionLink, service, PossibleNodeType.internal_link);

		StringPath versionId = QInvTransmissionLink.invTransmissionLink.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));

		StringPath fromSite = QInvTransmissionLink.invTransmissionLink.fromSite;
		StringPath toSite = QInvTransmissionLink.invTransmissionLink.toSite;
		Predicate q = filters.addFilter(fromSite, fromSite.eq(toSite));

		BooleanBuilder combined = new BooleanBuilder();
		combined.and(p);
		combined.and(q);
		setFilter(combined);

		dataProvider.refreshAll();
		setDataProvider(dataProvider);
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> {
			UcmdbUIUtils.navigateToEditForm(element.getObjectId(), "inv/internal-link/");
		}, (element) -> delete(element));

		super.setupGrid();
	}

	@Transactional
	private void delete(InvTransmissionLink node) {
		try {
			UcmdbServices.getInstance().getTransmissionLinkService().deleteTrLink(node, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			getLogger().error("Error while deleting Transmission Link", e);
			NotificationManager.autoCloseableErrorNotification("Error", 3000, e);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.INTERNAL_LINK_SHOW_REPORT);
	}
}
