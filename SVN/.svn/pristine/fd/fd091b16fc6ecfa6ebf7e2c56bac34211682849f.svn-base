package com.nettom.ace.ucmdb.ui.views.container.ospathways;

import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(OspPathwaysPage.class)
public class OspPathwaysDetailsView extends AbstractTabComponent<InvOspPathway> {

	private static final long serialVersionUID = -5699170330492442791L;

	public OspPathwaysDetailsView() {
		super(UcmdbServiceProvider.getInstance().getInvOspPathwayService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, OspPathwaysEditContainer.class, UcmdbActionConst.OSP_PATHWAY_ELEMENT);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationOspPathwayContainer.class,
				UcmdbActionConst.OSP_PATHWAY_CUSTOMIZABLE_CONFIGURATION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, InvOspPathwayManageDocumentContainer.class,
				UcmdbActionConst.OSP_PATHWAY_MANAGE_DOCUMENTS);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
