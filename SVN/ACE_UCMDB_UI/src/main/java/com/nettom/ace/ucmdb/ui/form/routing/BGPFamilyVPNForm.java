package com.nettom.ace.ucmdb.ui.form.routing;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPNFamily;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.VPNFamilyService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.HasSize;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.accordion.Accordion;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.server.StreamResource;

public class BGPFamilyVPNForm implements HasLogger {
	private static final String CONFIGURATION = getTranslation("ucmdb.view.transmission.link.configuration");
	private static final String BGP_NEEDED = getTranslation("ucmdb.view.router.edit.bgp.needed");
	private InvRouter invRouter;
	private VerticalLayout bgpFamilyVpnLayout;
	private FormLayout commandLineFormLayout;
	private BgpVpnDtoView bgpVpnDtoView;
	private VPNFamily vpnFamily;
	private VPNFamilyService vpnFamilyService;
	String bgpId, versionId;
	private Binder<VPNFamily> binder;

	public BGPFamilyVPNForm(InvRouter invRouter) {
		this.invRouter = invRouter;
		this.bgpFamilyVpnLayout = new VerticalLayout();
		this.commandLineFormLayout = new FormLayout();

		this.commandLineFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));
		BGPRoutingProtocol protocol = UcmdbServiceProvider.getInstance().getBgpRoutingProtocolService()
				.findByNodeIdAndVersionId(invRouter.getId(), UcmdbConstantUtils.getSelectedVersionId());
		vpnFamilyService = UcmdbServiceProvider.getInstance().getVpnFamilyService();
		versionId = UcmdbConstantUtils.getSelectedVersionId();
		if (protocol != null) {
			vpnFamily = vpnFamilyService.findByBgpIdAndVersionId(protocol.getId(), versionId);
			bgpId = protocol.getId();
		}
		String vpnFamilyId = null;
		if (vpnFamily != null)
			vpnFamilyId = vpnFamily.getId();
		this.bgpVpnDtoView = new BgpVpnDtoView(invRouter.getId(), vpnFamilyId);

		StreamResource resource = new StreamResource("save-16x16.png",
			    () -> getClass().getResourceAsStream("/static/images/save-16x16.png"));
		
		Button bgpSaveButton = new Button();
		Image floppyDiskIcon = new Image(resource, "Floppy Disk Icon");
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton.addClassName("border-resize");
		bgpSaveButton.addClickListener(event -> {
			saveUnicastAttributesFamily();
		});
		bgpSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(bgpSaveButton);

		bgpFamilyVpnLayout.setPadding(false);
		bgpFamilyVpnLayout.setSpacing(false);
		bgpFamilyVpnLayout.setMargin(false);
		bgpFamilyVpnLayout.setHeightFull();
		bgpFamilyVpnLayout.setWidthFull();
		this.bgpFamilyVpnLayout.add(actionsLayout, commandLineFormLayout,
				createAccordion(CONFIGURATION, bgpVpnDtoView));
		configureBinder();
		binder.setBean(vpnFamily);
	}

	private void configureBinder() {
		binder = new Binder<VPNFamily>();

		// when the command line is created we can bind here maybe
	}

	private Accordion createAccordion(String title, Component... contents) {
		Accordion accordion = new Accordion();
		accordion.setWidthFull();
		accordion.setHeightFull();
		;
		for (Component content : contents) {
			((HasSize) content).setWidthFull();
		}
		VerticalLayout contentLayout = new VerticalLayout(contents);
		contentLayout.setWidthFull();
		contentLayout.setHeightFull();

		accordion.add(title, contentLayout);
		return accordion;
	}

	public InvRouter getInvRouter() {
		return invRouter;
	}

	public VerticalLayout getBgpFamilyVpnLayout() {
		return bgpFamilyVpnLayout;
	}

	public void setBgpFamilyVpnLayout(VerticalLayout bgpFamilyVpnLayout) {
		this.bgpFamilyVpnLayout = bgpFamilyVpnLayout;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private HorizontalLayout buildToolbarLayout() {
		HorizontalLayout actionsLayout = new HorizontalLayout();
		actionsLayout.setId("edit_toolbar_actions");
		actionsLayout.setHeight("20px");
		actionsLayout.setMargin(false);
		actionsLayout.setPadding(false);
		actionsLayout.setAlignItems(Alignment.START);
		actionsLayout.setJustifyContentMode(JustifyContentMode.START);
		actionsLayout.addClassName("actions-layout");
		actionsLayout.setHeight("33px");
		return actionsLayout;
	}

	// function to handle saving of the vpnv4 family
	// if it doesn't have a BGP routing protocol related to it
	// a one should be created first in config
	private void saveUnicastAttributesFamily() {
		try {
			if (bgpId == null) {
				throw new UcmdbException(BGP_NEEDED);
			}
			if (binder.validate().isOk()) {
				VPNFamily bean = binder.getBean();
				bean.setBgpId(bgpId);
				bean.setVersionId(versionId);

				vpnFamilyService.saveVpnFamily(bean);
				NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
			}

		} catch (Exception ex) {
			getLogger().error("Error while Saving BGP Peer: ", ex);
			NotificationManager.autoCloseableErrorNotification("Error:" + ex.getMessage(), 3000, ex);
		}
	}
}
