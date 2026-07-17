package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveNodeAttribute;
import com.nettom.ace.ucmdb.domain.service.view.InvPassiveNodeAttributeService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;

public class InvPassiveNodeAttributeView extends GenericEntityCrudView<InvPassiveNodeAttribute, String> {

	private static final long serialVersionUID = 1L;

	public InvPassiveNodeAttributeView(InvPassiveNodeAttributeService service, String vertexId) {
		super(null, service);
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.PASSIVE_NODE_ATTRIBUTE);
	}
}
