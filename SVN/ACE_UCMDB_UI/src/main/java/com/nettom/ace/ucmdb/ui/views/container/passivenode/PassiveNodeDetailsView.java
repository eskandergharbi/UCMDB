package com.nettom.ace.ucmdb.ui.views.container.passivenode;

import com.nettom.ace.ucmdb.domain.model.view.passiveelement.InvPassiveElement;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.staticelement.PassiveNodePage;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(PassiveNodePage.class)
public class PassiveNodeDetailsView extends AbstractTabComponent<InvPassiveElement> {

	private static final long serialVersionUID = 1L;

	public PassiveNodeDetailsView() {
		super(UcmdbServiceProvider.getInstance().getInvPassiveElementService());
	}

	@Override
	protected void createTabs() {
		super.createTabs();

		createTab(ELEMENT, PassiveNodeEditContainer.class, UcmdbActionConst.PASSIVE_NODE_ELEMENT);
		createTab("Attributes", isEditElement, PassiveNodeAttributeContainer.class,
				UcmdbActionConst.PASSIVE_NODE_ATTRIBUTE);
		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationPassiveNodeContainer.class,
				UcmdbActionConst.PASSIVE_NODE_CUSTOMIZABLE_CONFIGURATION);
		createTab(DOCUMENT_MANAGEMENT, isEditElement, PassiveNodeManageDocumentContainer.class,
				UcmdbActionConst.MANAGE_DOCUMENTS_ON_PASSIVE_NODE);

		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);
	}
}
