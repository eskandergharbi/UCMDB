package com.nettom.ace.ucmdb.ui.form;

import java.util.List;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.network.QVersionBackupAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.VersionBackupAdditionalInfo;
import com.nettom.ace.ucmdb.domain.model.network.VersionBackupConfiguration;
import com.nettom.ace.ucmdb.domain.model.network.VersionBackupConfiguration.SrcBackupVersion;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class BackupVersionForm extends CommonEditForm<VersionBackupConfiguration> {

	private static final long serialVersionUID = 1L;

	private static final String CURRENT_VERSION = getTranslation("ucmdb.view.current.version");
	private static final String NETWORK_ELEMENT_BACKUP = getTranslation("ucmdb.view.network.element.backup");
	private static final String PLANNING_VERSION = getTranslation("ucmdb.view.planning.version");
	private static final String GENERAL_ELEMENT_BACKUP = getTranslation("ucmdb.view.general.element.backup");
	private static final String IPAM = getTranslation("ucmdb.view.ipam");
	private static final String VLAN_MANAGEMENT = getTranslation("ucmdb.view.vlan.management");
	private static final String VRF_MANAGEMENT = getTranslation("ucmdb.view.vrf.management");
	private static final String CUSTOM_VIEW = getTranslation("ucmdb.view.custom.view");
	private static final String INDEPENDENT_CUSTOMIZED_CONFIGURATION = getTranslation(
			"ucmdb.view.independent.customized.configuration");
	private static final String CIRCUITS = getTranslation("ucmdb.view.circuits");
	private static final String SOURCE_VERSION = getTranslation("ucmdb.view.source.version");
	private static final String ADDITIONAL_INFO = getTranslation("ucmdb.view.additional.info");
	private static final String SAVE = getTranslation("ucmdb.view.form.save");
	private static final String CANCEL = getTranslation("ucmdb.catalog.btn.cancel");

	private MultiComboBox<String> currentVersionMultiCombo, planningVersionMultiCombo, additionalInfoMultiCombo;
	private HorizontalLayout horizontalNetworkElement, horizontalGeneralElement, saveDeleteHorizontal;
	private Span currentVersionField;
	private ComboBox<Version> versionCombo;
	private Checkbox ipamCheckBox, vlanManagementCheckBox, vrfManagmentCheckBox, customViewCheckBox,
			independanteCustomizedCheckBox, circuitCheckBox;
	private ComboBox<SrcBackupVersion> ipamCombo, vlanManagementCombo, vrfManagmentCombo, customViewCombo,
			independanteCustomizedCombo, circuitCombo;
	private Dialog dialog;
	private Button saveBtn, cancelBtn;

	public BackupVersionForm(Version version) {
		dialog = new Dialog();
		dialog.setCloseOnEsc(true);
		dialog.setDraggable(true);
		dialog.setResizable(true);
		dialog.setWidth("650px");
		dialog.setHeight("500px");
		dialog.open();

		horizontalNetworkElement = new HorizontalLayout();
		H4 textNetworkElement = new H4(NETWORK_ELEMENT_BACKUP);
		Hr hrNetworkElement = new Hr();
		horizontalNetworkElement.add(textNetworkElement, hrNetworkElement);
		horizontalNetworkElement.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalNetworkElement.setWidthFull();

		currentVersionField = new Span();
		currentVersionField.setText(CURRENT_VERSION + " " + version.getName());
		currentVersionField.setWidthFull();

		versionCombo = new ComboBox<Version>(PLANNING_VERSION);
		versionCombo.setItems(UcmdbServiceProvider.getInstance().getVersionService().findAnyMatching());
		versionCombo.setWidthFull();

		currentVersionMultiCombo = new MultiComboBox<String>();
//		currentVersionMultiCombo.setLabel(label);

		planningVersionMultiCombo = new MultiComboBox<String>();

		horizontalGeneralElement = new HorizontalLayout();
		H4 textGeneralElement = new H4(GENERAL_ELEMENT_BACKUP);
		Hr hrGeneralElement = new Hr();
		horizontalGeneralElement.add(textGeneralElement, hrGeneralElement);
		horizontalGeneralElement.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalGeneralElement.setWidthFull();

		ipamCheckBox = new Checkbox(IPAM);
		ipamCheckBox.setWidthFull();

		ipamCombo = new ComboBox<SrcBackupVersion>(SOURCE_VERSION);
		ipamCombo.setItems(SrcBackupVersion.CURRENTVERSION, SrcBackupVersion.PLANNINGVERSION);
		ipamCombo.setValue(SrcBackupVersion.CURRENTVERSION);
		ipamCombo.setEnabled(false);
		ipamCombo.setWidthFull();

		vlanManagementCheckBox = new Checkbox(VLAN_MANAGEMENT);
		vlanManagementCheckBox.setWidthFull();

		vlanManagementCombo = new ComboBox<SrcBackupVersion>(SOURCE_VERSION);
		vlanManagementCombo.setItems(SrcBackupVersion.CURRENTVERSION, SrcBackupVersion.PLANNINGVERSION);
		vlanManagementCombo.setValue(SrcBackupVersion.CURRENTVERSION);
		vlanManagementCombo.setEnabled(false);
		vlanManagementCombo.setWidthFull();

		vrfManagmentCheckBox = new Checkbox(VRF_MANAGEMENT);
		vrfManagmentCheckBox.setWidthFull();

		vrfManagmentCombo = new ComboBox<SrcBackupVersion>(SOURCE_VERSION);
		vrfManagmentCombo.setItems(SrcBackupVersion.CURRENTVERSION, SrcBackupVersion.PLANNINGVERSION);
		vrfManagmentCombo.setValue(SrcBackupVersion.CURRENTVERSION);
		vrfManagmentCombo.setEnabled(false);
		vrfManagmentCombo.setWidthFull();

		customViewCheckBox = new Checkbox(CUSTOM_VIEW);
		customViewCheckBox.setWidthFull();

		customViewCombo = new ComboBox<SrcBackupVersion>(SOURCE_VERSION);
		customViewCombo.setItems(SrcBackupVersion.CURRENTVERSION, SrcBackupVersion.PLANNINGVERSION);
		customViewCombo.setValue(SrcBackupVersion.CURRENTVERSION);
		customViewCombo.setEnabled(false);
		customViewCombo.setWidthFull();

		independanteCustomizedCheckBox = new Checkbox(INDEPENDENT_CUSTOMIZED_CONFIGURATION);
		independanteCustomizedCheckBox.setWidthFull();

		independanteCustomizedCombo = new ComboBox<SrcBackupVersion>(SOURCE_VERSION);
		independanteCustomizedCombo.setItems(SrcBackupVersion.CURRENTVERSION, SrcBackupVersion.PLANNINGVERSION);
		independanteCustomizedCombo.setValue(SrcBackupVersion.CURRENTVERSION);
		independanteCustomizedCombo.setEnabled(false);
		independanteCustomizedCombo.setWidthFull();

		circuitCheckBox = new Checkbox(CIRCUITS);
		circuitCheckBox.setWidthFull();

		circuitCombo = new ComboBox<SrcBackupVersion>(SOURCE_VERSION);
		circuitCombo.setItems(SrcBackupVersion.CURRENTVERSION, SrcBackupVersion.PLANNINGVERSION);
		circuitCombo.setValue(SrcBackupVersion.CURRENTVERSION);
		circuitCombo.setEnabled(false);
		circuitCombo.setWidthFull();

		additionalInfoMultiCombo = new MultiComboBox<String>();
		additionalInfoMultiCombo.setLabel(ADDITIONAL_INFO);

		VersionBackupConfiguration versionBC = UcmdbServiceProvider.getInstance().getVersionBackupConfigurationService()
				.findByVersionId(version.getId());

		if (versionBC != null && UcmdbServiceProvider.getInstance().getVersionBackupAdditionalInfoService()
				.findAnyMatching(QVersionBackupAdditionalInfo.versionBackupAdditionalInfo.versionBackupConfId
						.eq(versionBC.getId()))
				.size() > 0) {
			List<VersionBackupAdditionalInfo> lst = UcmdbServiceProvider.getInstance()
					.getVersionBackupAdditionalInfoService()
					.findAnyMatching(QVersionBackupAdditionalInfo.versionBackupAdditionalInfo.versionBackupConfId
							.eq(versionBC.getId()));
			additionalInfoMultiCombo.setItems(lst.stream().map(e -> e.getAdditionalInfoAttribute()));
		} else
			additionalInfoMultiCombo.setItems(UcmdbServiceProvider.getInstance().getElementCustomizedAttributeService()
					.findAnyMatching().stream().map(e -> e.getName()).collect(Collectors.toSet()));

		saveBtn = new Button(SAVE, e -> {

		});

		saveBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		cancelBtn = new Button(CANCEL, e -> {
			dialog.close();
		});

		cancelBtn.addThemeVariants(ButtonVariant.LUMO_ERROR);

		saveDeleteHorizontal = new HorizontalLayout(saveBtn, cancelBtn);
		saveDeleteHorizontal.setWidthFull();
		saveDeleteHorizontal.setJustifyContentMode(JustifyContentMode.END);

		ipamCheckBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (listener.getValue() == true)
					ipamCombo.setEnabled(true);
				else {
					ipamCombo.setEnabled(false);
					ipamCombo.setValue(SrcBackupVersion.CURRENTVERSION);
				}
		});

		vlanManagementCheckBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (listener.getValue() == true)
					vlanManagementCombo.setEnabled(true);
				else {
					vlanManagementCombo.setEnabled(false);
					vlanManagementCombo.setValue(SrcBackupVersion.CURRENTVERSION);
				}
		});

		vrfManagmentCheckBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (listener.getValue() == true)
					vrfManagmentCombo.setEnabled(true);
				else {
					vrfManagmentCombo.setEnabled(false);
					vrfManagmentCombo.setValue(SrcBackupVersion.CURRENTVERSION);
				}
		});

		customViewCheckBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (listener.getValue() == true)
					customViewCombo.setEnabled(true);
				else {
					customViewCombo.setEnabled(false);
					customViewCombo.setValue(SrcBackupVersion.CURRENTVERSION);
				}
		});

		independanteCustomizedCheckBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (listener.getValue() == true)
					independanteCustomizedCombo.setEnabled(true);
				else {
					independanteCustomizedCombo.setEnabled(false);
					independanteCustomizedCombo.setValue(SrcBackupVersion.CURRENTVERSION);
				}
		});

		circuitCheckBox.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (listener.getValue() == true)
					circuitCombo.setEnabled(true);
				else {
					circuitCombo.setEnabled(false);
					circuitCombo.setValue(SrcBackupVersion.CURRENTVERSION);
				}
		});

		binder.forField(ipamCheckBox).bind(VersionBackupConfiguration::getBackupIpam,
				VersionBackupConfiguration::setBackupIpam);
		binder.forField(ipamCombo).bind(VersionBackupConfiguration::getIpamSrcVersion,
				VersionBackupConfiguration::setIpamSrcVersion);
		binder.forField(vlanManagementCheckBox).bind(VersionBackupConfiguration::getBackupVlanMgmt,
				VersionBackupConfiguration::setBackupVlanMgmt);
		binder.forField(vlanManagementCombo).bind(VersionBackupConfiguration::getVlanMgmtSrcVersion,
				VersionBackupConfiguration::setVlanMgmtSrcVersion);
		binder.forField(vrfManagmentCheckBox).bind(VersionBackupConfiguration::getBackupVrfMgmt,
				VersionBackupConfiguration::setBackupVrfMgmt);
		binder.forField(vrfManagmentCombo).bind(VersionBackupConfiguration::getVrfMgmtSrcVersion,
				VersionBackupConfiguration::setVrfMgmtSrcVersion);
		binder.forField(customViewCheckBox).bind(VersionBackupConfiguration::getBackupCustomView,
				VersionBackupConfiguration::setBackupCustomView);
		binder.forField(customViewCombo).bind(VersionBackupConfiguration::getCustomViewSrcVersion,
				VersionBackupConfiguration::setCustomViewSrcVersion);
		binder.forField(independanteCustomizedCheckBox).bind(VersionBackupConfiguration::getBackupPassiveElement,
				VersionBackupConfiguration::setBackupPassiveElement);
		binder.forField(independanteCustomizedCombo).bind(VersionBackupConfiguration::getPassiveElementSrcVersion,
				VersionBackupConfiguration::setPassiveElementSrcVersion);
		binder.forField(circuitCheckBox).bind(VersionBackupConfiguration::getBackupCircuit,
				VersionBackupConfiguration::setBackupCircuit);
		binder.forField(circuitCombo).bind(VersionBackupConfiguration::getCircuitSrcVersion,
				VersionBackupConfiguration::setCircuitSrcVersion);
	}

	public void setItem(VersionBackupConfiguration item) {
		this.removeAll();

		if (item != null && item.getBackupIpam()) {
			ipamCheckBox.setValue(true);
			ipamCombo.setEnabled(true);
		}

		if (item != null && item.getBackupVlanMgmt()) {
			vlanManagementCheckBox.setValue(true);
			vlanManagementCombo.setEnabled(true);
		}

		if (item != null && item.getBackupVrfMgmt()) {
			vrfManagmentCheckBox.setValue(true);
			vrfManagmentCombo.setEnabled(true);
		}

		if (item != null && item.getBackupCustomView()) {
			customViewCheckBox.setValue(true);
			customViewCombo.setEnabled(true);
		}

		if (item != null && item.getBackupPassiveElement()) {
			independanteCustomizedCheckBox.setValue(true);
			independanteCustomizedCombo.setEnabled(true);
		}

		if (item != null && item.getBackupCircuit()) {
			circuitCheckBox.setValue(true);
			circuitCombo.setEnabled(true);
		}

		this.add(horizontalNetworkElement, 2);
		this.add(currentVersionField, versionCombo);
		this.add(currentVersionMultiCombo, planningVersionMultiCombo);
		this.add(horizontalGeneralElement, 2);
		this.add(ipamCheckBox, ipamCombo);
		this.add(vlanManagementCheckBox, vlanManagementCombo);
		this.add(vrfManagmentCheckBox, vrfManagmentCombo);
		this.add(customViewCheckBox, customViewCombo);
		this.add(independanteCustomizedCheckBox, independanteCustomizedCombo);
		this.add(circuitCheckBox, circuitCombo);
		this.add(additionalInfoMultiCombo, 2);
		this.add(saveDeleteHorizontal, 2);

		dialog.add(this);
	}

	public VersionBackupConfiguration getItem(VersionBackupConfiguration item) {
		return item;
	}
}
