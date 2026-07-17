package com.nettom.ace.ucmdb.ui.form.routing;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.BGPRoutingProtocol;
import com.nettom.ace.ucmdb.domain.model.routingprotocol.bgp.VPLSAttributesFamily;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRouter;
import com.nettom.ace.ucmdb.domain.service.BGPRoutingProtocolService;
import com.nettom.ace.ucmdb.domain.service.VplsAttributesFamilyService;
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
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.radiobutton.RadioButtonGroup;
import com.vaadin.flow.component.radiobutton.RadioGroupVariant;
import com.vaadin.flow.component.textfield.IntegerField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.server.StreamResource;

public class BGPFamilyVPLSForm implements HasLogger {

	private static final String CLUSTER_ID = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpls.cluster-id");
	private static final String POLICY_VPN_TARGET = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.policy-vpn-target");
	private static final String RR_FILTER = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.vpnv4.rr-filter");
	private static final String RR_FILTER_NUMBER = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.extcomm-filter-number");
	private static final String RR_FILTER_NAME = getTranslation(
			"ucmdb.view.router.edit.routing-protocol.bgp.bgp-families.extcomm-filter-name");
	private static final String PEER = getTranslation("ucmdb.view.router.edit.routing-protocol.bgp.peers");
	private Pattern singleNumberPattern = Pattern.compile("^([0-9]+)?$");
	private String _255 = "(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)";
	private Pattern ipPattern = Pattern.compile("^(?:" + _255 + "\\.){3}" + _255 + "$");
	private static final long maxClusterId = 4294967295l;

	// validation
	private static final String REFLECTOR_CLUSTER_ID_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.reflector.cluster.id.range.validation");
	private static final String BGP_NEEDED = getTranslation("ucmdb.view.router.edit.bgp.needed");
	private static final String FILTER_NUMBER_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.vpls.filter.number.validation");
	private static final String FILTER_NAME_VALIDATION = getTranslation(
			"ucmdb.view.router.edit.bgp.vpls.filter.name.validation");

	private InvRouter invRouter;
	private TextField clusterIdTextField, filterNameTextField;
	private FormLayout attributeFormLayout;
	private Checkbox policyVpnTargetCheckBox;
	private IntegerField filterNumberField;
	private FormLayout rrFilterFormLayout;
	private RadioButtonGroup<String> rrFilterRadioGrp;
	private VPLSAttributesFamily vplsAttributesFamily;
	private VplsAttributesFamilyService vplsAttributesFamilyService;
	private Binder<VPLSAttributesFamily> binder;

	private VerticalLayout bgpFamilyVplsLayout;
	private String versionId;
	private BGPRoutingProtocolService bgpRoutingProtocolService;

	private BgpVplsPeerView bgpVplsPeerView;
	private String bgpId;

	public BGPFamilyVPLSForm(InvRouter invRouter) {
		this.invRouter = invRouter;
		this.versionId = UcmdbConstantUtils.getSelectedVersionId();
		this.bgpRoutingProtocolService = UcmdbServiceProvider.getInstance().getBgpRoutingProtocolService();
		BGPRoutingProtocol bgpRoutingProtocol = bgpRoutingProtocolService
				.findByNodeIdAndVersionId(this.invRouter.getId(), versionId);
		if (bgpRoutingProtocol == null)
			bgpRoutingProtocol = new BGPRoutingProtocol();
		this.bgpId = bgpRoutingProtocol.getId();
		this.vplsAttributesFamilyService = UcmdbServiceProvider.getInstance().getVplsAttributesFamilyService();
		vplsAttributesFamily = vplsAttributesFamilyService.findByBgpIdAndVersionId(bgpId, versionId);
		if (vplsAttributesFamily == null) {
		    vplsAttributesFamily = new VPLSAttributesFamily();
		    bgpVplsPeerView = new BgpVplsPeerView(null);
		} else {
		    bgpVplsPeerView = new BgpVplsPeerView(vplsAttributesFamily.getId());
		}


		bgpVplsPeerView.getEditForm().fillCommandCBox(VPLSAttributesFamily.getAcceptablePeerCommand());

		this.bgpFamilyVplsLayout = new VerticalLayout();
		this.attributeFormLayout = new FormLayout();
		this.rrFilterFormLayout = new FormLayout();

		this.rrFilterRadioGrp = new RadioButtonGroup<String>();
		this.rrFilterRadioGrp.setItems(RR_FILTER_NUMBER, RR_FILTER_NAME);
		this.rrFilterRadioGrp.setValue(RR_FILTER_NUMBER);
		this.rrFilterRadioGrp.setLabel(RR_FILTER);
		this.rrFilterRadioGrp.addThemeVariants(RadioGroupVariant.LUMO_VERTICAL);
		this.rrFilterRadioGrp.addValueChangeListener(event -> handleRRFilterRadioGrpChange());
		this.attributeFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 4, LabelsPosition.TOP));
		this.rrFilterFormLayout
				.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 6, LabelsPosition.TOP));

		clusterIdTextField = new TextField();
		policyVpnTargetCheckBox = new Checkbox();
		filterNumberField = new IntegerField();
		filterNameTextField = new TextField();
		filterNameTextField.setMaxLength(51);

		clusterIdTextField.setWidthFull();

		bgpFamilyVplsLayout.setPadding(false);
		bgpFamilyVplsLayout.setSpacing(false);

		filterNumberField.setWidthFull();
		filterNameTextField.setWidthFull();

		handleRRFilterRadioGrpChange();

		VerticalLayout frrLayout = new VerticalLayout();
		frrLayout.setSpacing(false);
		frrLayout.setMargin(false);
		frrLayout.setPadding(false);
		frrLayout.add(filterNumberField, filterNameTextField);

		attributeFormLayout.addFormItem(clusterIdTextField, CLUSTER_ID);
		attributeFormLayout.addFormItem(policyVpnTargetCheckBox, POLICY_VPN_TARGET);
		rrFilterFormLayout.add(rrFilterRadioGrp);
		rrFilterFormLayout.add(frrLayout);

		VerticalLayout bgpVplsPeerLayout = new VerticalLayout();
		bgpVplsPeerLayout.setMargin(false);
		bgpVplsPeerLayout.setPadding(false);
		bgpVplsPeerLayout.setSpacing(false);

		bgpVplsPeerLayout.add(bgpVplsPeerView);

		StreamResource resource = new StreamResource("save-16x16.png",
			    () -> getClass().getResourceAsStream("/static/images/save-16x16.png"));
		
		Button bgpSaveButton = new Button();
		Image floppyDiskIcon = new Image(resource, "Floppy Disk Icon");
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton = new Button(floppyDiskIcon);
		bgpSaveButton.addClassName("border-resize");
		bgpSaveButton.addClickListener(event -> {
			saveBgpVplsAttributesFamily();
		});
		bgpSaveButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
				ButtonVariant.LUMO_LARGE);
		HorizontalLayout actionsLayout = buildToolbarLayout();
		actionsLayout.add(bgpSaveButton);

		this.bgpFamilyVplsLayout.add(actionsLayout, attributeFormLayout, rrFilterFormLayout,
				createAccordion(PEER, bgpVplsPeerLayout));
		configureBinder();
		binder.setBean(vplsAttributesFamily);

		if (vplsAttributesFamily.getExtcommFilterNumber() != null)
			rrFilterRadioGrp.setValue(RR_FILTER_NUMBER);
		else
			rrFilterRadioGrp.setValue(RR_FILTER_NAME);
	}

	private void configureBinder() {
		binder = new Binder<VPLSAttributesFamily>();
		binder.forField(clusterIdTextField).withNullRepresentation("")
				.withValidator(value -> validateClusterId(), REFLECTOR_CLUSTER_ID_VALIDATION)
				.bind(VPLSAttributesFamily::getClusterId, VPLSAttributesFamily::setClusterId);
		binder.forField(policyVpnTargetCheckBox).bind(VPLSAttributesFamily::isPolicyVpnTarget,
				VPLSAttributesFamily::setPolicyVpnTarget);
		binder.forField(filterNumberField)
				.withConverter(value -> value != null ? value.longValue() : null,
						value -> value != null ? value.intValue() : null)
				.withValidator(value -> value == null || (value >= 1L && value <= 399L), FILTER_NUMBER_VALIDATION)
				.bind(VPLSAttributesFamily::getExtcommFilterNumber, VPLSAttributesFamily::setExtcommFilterNumber);
		binder.forField(filterNameTextField).withNullRepresentation("")
				.withValidator(value -> validateStringWithoutSpaces(value, 51), FILTER_NAME_VALIDATION)
				.bind(VPLSAttributesFamily::getExtcommFilterName, VPLSAttributesFamily::setExtcommFilterName);
	}

	private Accordion createAccordion(String title, Component... contents) {
		Accordion accordion = new Accordion();
		accordion.setWidthFull();
		for (Component content : contents) {
			((HasSize) content).setWidthFull();
		}
		VerticalLayout contentLayout = new VerticalLayout(contents);
		contentLayout.setWidthFull();

		accordion.add(title, contentLayout);
		return accordion;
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

	public InvRouter getInvRouter() {
		return invRouter;
	}

	public VerticalLayout getBgpFamilyVplsLayout() {
		return bgpFamilyVplsLayout;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	private void handleRRFilterRadioGrpChange() {
		String selected = rrFilterRadioGrp.getValue();
		if (selected == RR_FILTER_NUMBER) {
			filterNumberField.setEnabled(true);
			filterNameTextField.setValue("");
			filterNameTextField.setEnabled(false);
		} else if (selected == RR_FILTER_NAME) {
			filterNameTextField.setEnabled(true);
			filterNumberField.setValue(null);
			filterNumberField.setEnabled(false);
		}
	}

	private boolean validateClusterId() {
		if (clusterIdTextField.getValue() == null || clusterIdTextField.getValue().isEmpty())
			return true;

		Matcher matcher = singleNumberPattern.matcher(clusterIdTextField.getValue());
		if (matcher.matches()) {
			try {
				Long id = Long.parseLong(clusterIdTextField.getValue());
				if (id >= 1 && id <= maxClusterId)
					return true;
			} catch (NumberFormatException e) {
			}

			matcher = ipPattern.matcher(clusterIdTextField.getValue());
			if (matcher.matches())
				return true;
		}
		return false;
	}

	private boolean validateStringWithoutSpaces(String value, int length) {
		if (value == null || value.trim().isEmpty())
			return true;
		Pattern pattern = Pattern.compile("\\s");
		Matcher matcher = pattern.matcher(value);
		if (matcher.find())
			return false;
		if (value.length() > length)
			return false;
		return true;
	}

	// function to save the bgp vpls attributes family
	// a bgp routing protocol must be created beforehand from the config
	private void saveBgpVplsAttributesFamily() {
		try {
			if (bgpId == null) {
				throw new UcmdbException(BGP_NEEDED);
			}

			if (binder.validate().isOk()) {
				VPLSAttributesFamily bean = binder.getBean();
				bean.setBgpId(bgpId);
				bean.setVersionId(versionId);
				vplsAttributesFamilyService.saveBgpVplsAttributesFamily(bean);
				NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
			}
		} catch (Exception ex) {
			getLogger().error("Error while Saving BGP VPLS Family: ", ex);
			NotificationManager.autoCloseableErrorNotification("Error:" + ex.getMessage(), 3000, ex);
		}
	}
}
