package com.nettom.ace.ucmdb.ui.views.container.wdm;

import java.util.Collections;

import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.ui.views.networkelement.lambda.AddServiceFromLambdaComponent;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.WDM_PAGE_ADD_LAMBDA_SERVICE, layout = WdmDetailsView.class)
public class AddLambdaServiceWdmContainer extends ContentContainer<InvWdm> {

	private static final long serialVersionUID = 1L;

	private static final String SERVICE_ID_PARAM = "serviceId";

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);

		String nodeName = null;
		String versionId = null;
		String serviceId;

		Version selectedVersion = (Version) UI.getCurrent().getSession()
				.getAttribute(UcmdbConstant.NETWORK_VERSION);
		if (selectedVersion != null) {
			versionId = selectedVersion.getIdVersion();
		}

		if (elementObjectId != null && versionId != null) {
			NepObject wdm = UcmdbServices.getInstance().getVersionService()
					.loadNepObject(PossibleNodeType.WDM, elementObjectId, versionId);
			if (wdm instanceof InvNode) {
				nodeName = ((InvNode) wdm).getName();
			}
		}

		serviceId = queryParameters
				.getOrDefault(SERVICE_ID_PARAM, Collections.emptyList())
				.stream()
				.findFirst()
				.orElse(null);

		setContent(new AddServiceFromLambdaComponent(nodeName, versionId, serviceId));
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.ADD_LAMBDA_SERVICE_ON_WDM);
	}
}
