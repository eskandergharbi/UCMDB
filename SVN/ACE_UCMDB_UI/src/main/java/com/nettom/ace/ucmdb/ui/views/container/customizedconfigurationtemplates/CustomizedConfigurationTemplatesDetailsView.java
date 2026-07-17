package com.nettom.ace.ucmdb.ui.views.container.customizedconfigurationtemplates;

import com.nettom.ace.gis.ui.googlemap.vaadin.views.map.GMapOverlay;
import com.nettom.ace.ucmdb.domain.model.nodeinterfaces.ElementCustomizedAttribute;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.AbstractTabComponent;
import com.nettom.ace.ucmdb.ui.page.CustomizedConfigurationTemplatesPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.router.ParentLayout;

@ParentLayout(CustomizedConfigurationTemplatesPage.class)
public class CustomizedConfigurationTemplatesDetailsView extends AbstractTabComponent<ElementCustomizedAttribute> {

	private static final long serialVersionUID = 1L;

	public CustomizedConfigurationTemplatesDetailsView(GMapOverlay googleMapOverlay) {
		super(UcmdbServices.getInstance().getElementCustomizedAttributeService());

	}

	protected void createTabs() {
		super.createTabs();
		
		createTab(ELEMENT, CustomizedConfigurationTemplatesEditContainer.class, UcmdbActionConst.EDIT_CUSTOMIZED_CONFIGURATION_TEMPLATES);
//		createTab(CUSTOMIZABLE_CONFIGURATION, isEditElement, InvAdditionalInformationTwoGLacContainer.class, UcmdbActionConst.CREATE_TWOG_LAC_CUSTOMIZABLE_CONFIGURATION);
//		createTab(GSM_CELL, isEditElement, GsmCellTwoGLacContainer.class, UcmdbActionConst.TWOG_LAC_GSM_CELL);
 
		this.tabsContainer.removeAll();
		this.tabsContainer.add(tabs);

	}
}