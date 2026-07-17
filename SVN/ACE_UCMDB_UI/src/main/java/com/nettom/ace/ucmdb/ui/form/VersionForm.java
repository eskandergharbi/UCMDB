package com.nettom.ace.ucmdb.ui.form;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.network.VersionBackupConfiguration;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.ui.common.CommonEditForm;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;

public class VersionForm extends CommonEditForm<Version> {

	private static final long serialVersionUID = 1L;

	private HorizontalLayout horizontalProperties = new HorizontalLayout();
	private TextField versionName;
	private ComboBox<Boolean> readOnlyCombo, defaultVersionCombo, updatedByImporterCombo, emptyBeforeUpdateCombo,
			applyCircuitCombo, backupBeforeEmptyCombo;
	private H3 title = new H3();
	private Button backupConfigurationBtn;
	private HorizontalLayout backupLayout;
	private Version version;

	private static final String VERSION_PROPERTIES = getTranslation("ucmdb.view.version.properties");
	private static final String VERSION_NAME = getTranslation("ucmdb.view.version.name");
	private static final String READ_ONLY = getTranslation("ucmdb.view.read.only");
	private static final String DEFAULT_VERSION = getTranslation("ucmdb.view.default.version");
	private static final String UPDATED_BY_IMPORTER = getTranslation("ucmdb.view.updated.by.importer");
	private static final String EMPTY_BEFORE_UPDATE = getTranslation("ucmdb.view.empty.before.update");
	private static final String APPLY_CIRCUIT = getTranslation("ucmdb.view.apply.circuit");
	private static final String BACKUP_BEFORE_EMPTY = getTranslation("ucmdb.view.backup.before.empty");
	private static final String NEW_VERSION = getTranslation("ucmdb.view.new.version");
	private static final String EDIT_VERSION = getTranslation("ucmdb.view.edit.version");
	private static final String BACKUP_CONFIGURATION = getTranslation("ucmdb.view.version.backup.configuration");

	public VersionForm(VersionService service) {
		super();

		H4 textProperties = new H4(VERSION_PROPERTIES);
		Hr hrProperties = new Hr();
		horizontalProperties.add(textProperties, hrProperties);
		horizontalProperties.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		horizontalProperties.setWidthFull();

		versionName = new TextField(VERSION_NAME);
		versionName.setWidthFull();

		readOnlyCombo = new ComboBox<Boolean>(READ_ONLY);
		readOnlyCombo.setItems(Boolean.FALSE, Boolean.TRUE);
		readOnlyCombo.setValue(Boolean.FALSE);
		readOnlyCombo.setWidthFull();

		defaultVersionCombo = new ComboBox<Boolean>(DEFAULT_VERSION);
		defaultVersionCombo.setItems(Boolean.FALSE, Boolean.TRUE);
		defaultVersionCombo.setValue(Boolean.FALSE);
		defaultVersionCombo.setWidthFull();

		updatedByImporterCombo = new ComboBox<Boolean>(UPDATED_BY_IMPORTER);
		updatedByImporterCombo.setItems(Boolean.FALSE, Boolean.TRUE);
		updatedByImporterCombo.setValue(Boolean.TRUE);
		updatedByImporterCombo.setWidthFull();

		emptyBeforeUpdateCombo = new ComboBox<Boolean>(EMPTY_BEFORE_UPDATE);
		emptyBeforeUpdateCombo.setItems(Boolean.FALSE, Boolean.TRUE);
		emptyBeforeUpdateCombo.setVisible(false);
		emptyBeforeUpdateCombo.setWidthFull();

		applyCircuitCombo = new ComboBox<Boolean>(APPLY_CIRCUIT);
		applyCircuitCombo.setItems(Boolean.FALSE, Boolean.TRUE);
		applyCircuitCombo.setValue(Boolean.FALSE);
		applyCircuitCombo.setVisible(false);
		applyCircuitCombo.setWidthFull();

		backupBeforeEmptyCombo = new ComboBox<Boolean>(BACKUP_BEFORE_EMPTY);
		backupBeforeEmptyCombo.setItems(Boolean.FALSE, Boolean.TRUE);
		backupBeforeEmptyCombo.setValue(Boolean.FALSE);
		backupBeforeEmptyCombo.setVisible(false);
		backupBeforeEmptyCombo.setWidthFull();

		backupConfigurationBtn = new Button(BACKUP_CONFIGURATION);
		backupConfigurationBtn.setWidthFull();
		backupConfigurationBtn.setEnabled(false);

		backupLayout = new HorizontalLayout(backupBeforeEmptyCombo, backupConfigurationBtn);
		backupLayout.setDefaultVerticalComponentAlignment(Alignment.CENTER);

		if (updatedByImporterCombo.getValue().equals(Boolean.TRUE)) {
			emptyBeforeUpdateCombo.setVisible(true);
			applyCircuitCombo.setVisible(true);
		} else {
			emptyBeforeUpdateCombo.setVisible(false);
			applyCircuitCombo.setVisible(false);

			emptyBeforeUpdateCombo.setValue(Boolean.FALSE);
			applyCircuitCombo.setValue(Boolean.FALSE);
		}

		binder.forField(versionName).bind(Version::getName, Version::setName);
		binder.forField(readOnlyCombo).bind(Version::isReadOnly, Version::setReadOnly);
		binder.forField(defaultVersionCombo).bind(Version::isDefaultVersion, Version::setDefaultVersion);
		binder.forField(updatedByImporterCombo).bind(Version::isUpdatableByImporter, Version::setUpdatableByImporter);
		binder.forField(emptyBeforeUpdateCombo).bind(Version::isEmptyBeforeUpdate, Version::setEmptyBeforeUpdate);
		binder.forField(applyCircuitCombo).bind(Version::isApplyCircuit, Version::setApplyCircuit);

		updatedByImporterCombo.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (listener.getValue().equals(Boolean.TRUE)) {
					emptyBeforeUpdateCombo.setVisible(true);
					emptyBeforeUpdateCombo.setValue(Boolean.FALSE);
					emptyBeforeUpdateCombo.setEnabled(false);
					applyCircuitCombo.setVisible(true);
				} else {
					emptyBeforeUpdateCombo.setVisible(false);
					applyCircuitCombo.setVisible(false);
					backupBeforeEmptyCombo.setVisible(false);
					backupConfigurationBtn.setVisible(false);

					emptyBeforeUpdateCombo.setValue(Boolean.FALSE);
					applyCircuitCombo.setValue(Boolean.FALSE);
					backupBeforeEmptyCombo.setValue(Boolean.FALSE);
				}
		});

		backupBeforeEmptyCombo.addValueChangeListener(listener -> {
			if (listener.getValue() != null)
				if (listener.getValue())
					backupConfigurationBtn.setEnabled(true);
				else
					backupConfigurationBtn.setEnabled(false);
		});
	}

	public HorizontalLayout getLayoutTitle() {
		return layoutTitle;
	}

	public void setLayoutTitle(HorizontalLayout layoutTitle) {
		this.layoutTitle = layoutTitle;
	}

	public void setItem(Version item) {
		this.removeAll();
		setVersion(item);

		if (item.getId() == null)
			title.setText(NEW_VERSION);
		else
			title.setText(EDIT_VERSION);

		if (item.isEmptyBeforeUpdate() == true) {
			emptyBeforeUpdateCombo.setVisible(true);
			applyCircuitCombo.setVisible(true);
			backupBeforeEmptyCombo.setVisible(true);
			backupBeforeEmptyCombo.setValue(Boolean.FALSE);
			backupConfigurationBtn.setVisible(true);
		} else {
			emptyBeforeUpdateCombo.setVisible(false);
			applyCircuitCombo.setVisible(false);
			backupBeforeEmptyCombo.setVisible(false);
			backupConfigurationBtn.setVisible(false);

			emptyBeforeUpdateCombo.setValue(Boolean.FALSE);
			applyCircuitCombo.setValue(Boolean.FALSE);
			backupBeforeEmptyCombo.setValue(Boolean.FALSE);
		}

		if (item.isEmptyBeforeUpdate() == false) {
			backupBeforeEmptyCombo.setVisible(false);
			backupConfigurationBtn.setVisible(false);
		} else {
			backupBeforeEmptyCombo.setVisible(true);
			backupConfigurationBtn.setVisible(true);
		}

		backupConfigurationBtn.addClickListener(listener -> {
			BackupVersionForm backupVersionForm = new BackupVersionForm(getVerion());
			VersionBackupConfiguration vBC = UcmdbServiceProvider.getInstance().getVersionBackupConfigurationService()
					.findByVersionId(getVerion().getId());
			backupVersionForm.setItem(vBC);
		});

		this.add(horizontalProperties, 2);
		this.add(versionName, readOnlyCombo, defaultVersionCombo, updatedByImporterCombo, emptyBeforeUpdateCombo,
				applyCircuitCombo);
		this.add(backupLayout, 2);
	}

	public Version getItem(Version item) {
		return item;
	}

	public Version getVerion() {
		return version;
	}

	public void setVersion(Version version) {
		this.version = version;
	}
}