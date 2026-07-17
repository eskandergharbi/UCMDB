package com.nettom.ace.ucmdb.ui.form.routing;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.MulticastFamily;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.MulticastFamilyService;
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

public class BGPFamilyMulticastForm implements HasLogger {

	private static final String CONFIGURATION = getTranslation("ucmdb.view.transmission.link.configuration");

	private InvRouter invRouter;
	private MulticastFamily multicastFamily;
	private VerticalLayout bgpFamilyMulticastLayout;
	private FormLayout configurationFormLayout;
	private TextArea configurationArea;
	private Binder<MulticastFamily> binder;
	private String bgpId;
	private MulticastFamilyService multicastFamilyService;

	private static final String BGP_NEEDED = getTranslation("ucmdb.view.router.edit.bgp.needed");

	public BGPFamilyMulticastForm(InvRouter invRouter) {
		this.invRouter = invRouter;
		this.bgpFamilyMulticastLayout = new VerticalLayout();
		this.configurationFormLayout = new FormLayout();
		configurationArea = new TextArea();
		configurationArea.setWidthFull();
		this.configurationFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 1, LabelsPosition.TOP));

		String versionId = UcmdbConstantUtils.getSelectedVersionId();
		bgpId = null;
		BGPRoutingProtocol protocol = UcmdbServiceProvider.getInstance().getBgpRoutingProtocolService()
				.findByNodeIdAndVersionId(invRouter.getId(), versionId);
		
		multicastFamilyService = UcmdbServiceProvider.getInstance().getMulticastFamilyService();
		if (protocol != null) {
			multicastFamily = multicastFamilyService.findByBgpIdAndVersionId(protocol.getId(), versionId);
			bgpId = protocol.getId();
		}

		if (multicastFamily == null)
			multicastFamily = new MulticastFamily();

		// configure binder
		binder = new Binder<MulticastFamily>();
		binder.forField(configurationArea).withNullRepresentation("").bind(MulticastFamily::getFamilyCommand,
				MulticastFamily::setFamilyCommand);
		binder.setBean(multicastFamily);

		configurationFormLayout.addFormItem(configurationArea, CONFIGURATION);

		StreamResource resource = new StreamResource("save-16x16.png",
			    () -> getClass().getResourceAsStream("/static/images/save-16x16.png"));
		
		Button bgpSaveButton = new Button();
		Image floppyDiskIcon = new Image(resource, "Floppy Disk Icon");
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton.addClassName("border-resize");
		
		bgpSaveButton.addClickListener(event -> {
			saveMulticastFamily();
		});
		bgpSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(bgpSaveButton);

		bgpFamilyMulticastLayout.setPadding(false);
		bgpFamilyMulticastLayout.setSpacing(false);
		bgpFamilyMulticastLayout.setMargin(false);
		this.bgpFamilyMulticastLayout.add(actionsLayout, configurationFormLayout);
	}

	public InvRouter getInvRouter() {
		return invRouter;
	}

	public VerticalLayout getBgpFamilyMulticastLayout() {
		return bgpFamilyMulticastLayout;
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

	// function to handle saving of the multicast family
	// if it doesn't have a BGP routing protocol related to it
	// a one should be created first in config
	private void saveMulticastFamily() {
		try {
			if (bgpId == null) {
				throw new UcmdbException(BGP_NEEDED);
			}
			if (binder.validate().isOk()) {
				MulticastFamily bean = binder.getBean();
				bean.setBgpId(bgpId);
				bean.setVersionId(UcmdbConstantUtils.getSelectedVersionId());
				multicastFamilyService.saveMulticastFamily(bean);
				NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
			}
		} catch (Exception ex) {
			getLogger().error("Error while Saving BGP multicast family: ", ex);
			NotificationManager.autoCloseableErrorNotification("Error:" + ex.getMessage(), 3000, ex);
		}
	}
}
