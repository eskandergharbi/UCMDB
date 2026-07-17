package com.nettom.ace.ucmdb.ui.views.container.elementsstatus;

import com.nettom.ace.ucmdb.domain.model.NepStatusAttribute;
import com.nettom.ace.ucmdb.ui.explorer.views.NepStatusAttributeConfigurationView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.page.NepStatusAttributesConfigurationPage;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

/**
 *
 * @author tarbass :)
 *
 */

@Route(value = AppRouteConstant.STATUS_ELEMENTS, layout = NepStatusAttributesConfigurationPage.class)
public class NepStatusAttributesConfigurationViewContainer extends ContentContainer<NepStatusAttribute> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4560069567227894379L;

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		// container layout to hold everything
		HorizontalLayout containerLayout = new HorizontalLayout();
		containerLayout.setSizeFull();
		containerLayout.setPadding(false);
		containerLayout.setMargin(false);
		// components to add
		NepStatusAttributeConfigurationView nepStatusAttributeConfigurationView = new NepStatusAttributeConfigurationView(
				UcmdbServices.getInstance().getNepStatusAttributeService());
		VerticalLayout elementGridLayout = (VerticalLayout) nepStatusAttributeConfigurationView.getElementTypeLayout();
		// add them
		containerLayout.add(elementGridLayout, nepStatusAttributeConfigurationView);
		containerLayout.setFlexGrow(1, nepStatusAttributeConfigurationView);
		setContent(containerLayout);
	}
}
