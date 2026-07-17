package com.nettom.ace.ucmdb.ui.form.routing;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.L2VPNFamily;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.L2VPNFamilyService;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.UI;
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
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.server.StreamResource;

public class BGPFamilyL2VPNForm implements HasLogger{

	private static final String CONFIGURATION = getTranslation("ucmdb.view.transmission.link.configuration");
	private static final String BGP_NEEDED = getTranslation("ucmdb.view.router.edit.bgp.needed");
	private InvRouter invRouter;
	private L2VPNFamily l2vpnFamily;
	private VerticalLayout bgpFamilyL2VpnLayout;
	private FormLayout configurationFormLayout;
	private TextArea configurationArea;
	private String bgpId;
	private Binder<L2VPNFamily> binder;
	private L2VPNFamilyService l2vpnFamilyService;

	public BGPFamilyL2VPNForm(InvRouter invRouter) {
		this.invRouter = invRouter;
		this.l2vpnFamilyService = UcmdbServiceProvider.getInstance().getL2vpnFamilyService();
		this.bgpFamilyL2VpnLayout = new VerticalLayout();
		this.configurationFormLayout = new FormLayout();
		configurationArea = new TextArea();
		configurationArea.setWidthFull();
		this.configurationFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));
		this.bgpId = null;
		BGPRoutingProtocol protocol = UcmdbServiceProvider.getInstance().getBgpRoutingProtocolService()
				.findByNodeIdAndVersionId(invRouter.getId(), UcmdbConstantUtils.getSelectedVersionId());

		if (protocol != null) {
			l2vpnFamily = UcmdbServiceProvider.getInstance().getL2vpnFamilyService()
					.findByBgpIdAndVersionId(protocol.getId(), UcmdbConstantUtils.getSelectedVersionId());
			bgpId = protocol.getId();
		}

		if (l2vpnFamily == null)
			l2vpnFamily = new L2VPNFamily();

		// configure binder
		binder = new Binder<L2VPNFamily>();
		binder.forField(configurationArea).withNullRepresentation("").bind(L2VPNFamily::getFamilyCommand,
				L2VPNFamily::setFamilyCommand);
		binder.setBean(l2vpnFamily);

		configurationFormLayout.addFormItem(configurationArea, CONFIGURATION);

		StreamResource resource = new StreamResource("save-16x16.png",
			    () -> getClass().getResourceAsStream("/static/images/save-16x16.png"));
		
		Button bgpSaveButton = new Button();
		Image floppyDiskIcon = new Image(resource, "Floppy Disk Icon");
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton.addClassName("border-resize");
		bgpSaveButton.addClickListener(event -> {
			saveL2VPNFamily();
		});
		bgpSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(bgpSaveButton);

		bgpFamilyL2VpnLayout.setPadding(false);
		bgpFamilyL2VpnLayout.setSpacing(false);
		bgpFamilyL2VpnLayout.setMargin(false);
		this.bgpFamilyL2VpnLayout.add(actionsLayout, configurationFormLayout);
	}

	public InvRouter getInvRouter() {
		return invRouter;
	}

	public VerticalLayout getBgpFamilyL2VpnLayout() {
		return bgpFamilyL2VpnLayout;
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

	// function to handle saving of the l2 vpn family
	// if it doesn't have a BGP routing protocol related to it
	// a one should be created first in config
	private void saveL2VPNFamily() {
		try {
			if (bgpId == null) {
				throw new UcmdbException(BGP_NEEDED);
			}
			if (binder.validate().isOk()) {
				L2VPNFamily bean = binder.getBean();
				bean.setBgpId(bgpId);
				bean.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
				l2vpnFamilyService.saveL2VPNFamily(bean);
				NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
			}
		} catch (Exception ex) {
			getLogger().error("Error while Saving BGP L2VPN Family: ", ex);
			NotificationManager.autoCloseableErrorNotification("Error:" + ex.getMessage(), 3000, ex);
		}
	}
}
