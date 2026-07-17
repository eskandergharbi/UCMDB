package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.model.network.QVersion;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.service.VersionService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.VersionForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.CheckboxGroup;
import com.vaadin.flow.component.checkbox.CheckboxGroupVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.upload.Upload;

public class VersionManagementView extends GenericEntityCrudView<Version, String> {

	private static final long serialVersionUID = 1L;

	private static final String EDIT_VERSION = getTranslation("ucmdb.view.edit.version");
	private static final String NEW_VERSION = getTranslation("ucmdb.view.new.version");
	private static final String YES = getTranslation("ucmdb.view.yes");
	private static final String NO = getTranslation("ucmdb.view.no");
	private static final String EMPTY_VERSION = getTranslation("ucmdb.message.empty.version");
	private static final String WANT_TO_EMPTY = getTranslation("ucmdb.message.emptyMenuItem.wantToEmpty");
	private static final String BACKUP_GROUPS = getTranslation("ucmdb.view.empty.backup.groups");
	private static final String BACKUP_PASSIVE_ELEMENT = getTranslation("ucmdb.view.empty.backup.passiveData");
	private static final String CLEAR_DECOMMISSIONED_ASSET_HISTORY_FOR = getTranslation("ucmdb.view.cleat.decommissioned.asset.history.for");
	private static final String CLEAR_VERSION = getTranslation("ucmdb.message.clear.version");
	private static final String WANT_TO_CLEAR = getTranslation("ucmdb.message.clearAssetTrackingHistotyMenuItem.wantToClear");
	private static final String EMPTY_SUCCESS = getTranslation("ucmdb.message.empty.success");
	private static final String CLEAR_SUCCESS = getTranslation("ucmdb.message.clear.success");
	
	private VersionService service;

	public VersionManagementView(VersionService service, String elementId) {
		super(QVersion.version, service);
		this.service = service;

		exportItem(UcmdbActionConst.EXPORT_VERSION);
		addCrudEditColumn();
		setEditor(createVersionFormEditor(service));
	}

	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText(NEW_VERSION);
		newBtn.setId("ADD_NODE");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_VERSION))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addColumn(Version::getInsertBy, "insertBy", "Inserted By", QVersion.version.insertBy);
		addColumn(Version::getChangedby, "changedby", "Changed By", QVersion.version.changedby);
		addLocaleDateColumn(Version::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QVersion.version.insertdate);
		addLocaleDateColumn(Version::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QVersion.version.changedate);
	}

	private void delete(Version version) {
		try {
			this.service.delete(version);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	private void emptyVersion(String versionId) {
		try {
			this.service.emptyVersion(versionId);
			NotificationManager.autoCloseableSuccessNotification(EMPTY_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	private void clearVersion(Version version) {
		try {
			this.service.deleteDecomissionedAssetHistory(version.getId());
			NotificationManager.autoCloseableSuccessNotification(CLEAR_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}
	
	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.VERSION_SHOW_REPORT);
	}

	public BinderCrudEditor<Version> createVersionFormEditor(VersionService service) {
		VersionForm versionForm = new VersionForm(service);

		BinderCrudEditor<Version> bce = new BinderCrudEditor<Version>(versionForm.getBinder(), versionForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(Version item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				versionForm.setItem(item);

				super.setItem(item, validate);
			};

			@Override
			public Version getItem() {
				Version version = super.getItem();
				return versionForm.getItem(version);
			}
		};
		return bce;
	}

	@Override
	protected void addCrudEditColumn() {
		getGrid().addComponentColumn(element -> {
			HorizontalLayout actionLayout = new HorizontalLayout();
			actionLayout.setPadding(false);
			actionLayout.setMargin(false);
			actionLayout.getStyle().set("gap", "0px");

			IronIcon trashIcon = new IronIcon("vaadin", "trash");
			Button deleteButton = new Button(trashIcon);
			deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_SMALL);
			deleteButton.getElement().setAttribute("title", DELETE_ITEM);

			if (UcmdbActionConst.DELETE_VERSION != null) {
				if (!SecurityUtils.isAccessGranted(UcmdbActionConst.DELETE_VERSION))
					deleteButton.setEnabled(false);
				else
					deleteButton.setEnabled(true);
			}

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_VERSION);

			if (UcmdbActionConst.EDIT_VERSION != null) {
				if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_VERSION))
					editButton.setEnabled(false);
				else
					editButton.setEnabled(true);
			}

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> delete(element));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			IronIcon emptyIcon = new IronIcon("vaadin", "hourglass-empty");
			Button emptyButton = new Button(emptyIcon);
			emptyButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			emptyButton.getElement().setAttribute("title", EMPTY_VERSION + " " + element.getName());

			emptyButton.addClickListener(listener -> {
				createEmptyDialog(e -> emptyVersion(element.getId()));
			});
			
			if (UcmdbActionConst.EMPTY_BACKUP_VERSION != null) {
				if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EMPTY_BACKUP_VERSION))
					editButton.setEnabled(false);
				else
					editButton.setEnabled(true);
			}
			
			IronIcon clearIcon = new IronIcon("vaadin", "abacus");
			Button clearButton = new Button(clearIcon);
			clearButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_SMALL);
			clearButton.getElement().setAttribute("title", CLEAR_DECOMMISSIONED_ASSET_HISTORY_FOR + element.getName());

			clearButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(CLEAR_VERSION, WANT_TO_CLEAR,
						(e) -> clearVersion(element));
				confirmDialog.open();
			});
			
			if (UcmdbActionConst.CLEAR_VERSION != null) {
				if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CLEAR_VERSION))
					editButton.setEnabled(false);
				else
					editButton.setEnabled(true);
			}
			
			List<Button> lst = new ArrayList<>();

			List<ButtonVariant> themeVariants = new ArrayList<ButtonVariant>();
			themeVariants.add(ButtonVariant.LUMO_TERTIARY);
			themeVariants.add(ButtonVariant.LUMO_TERTIARY_INLINE);
			
			lst.add(editButton);
			lst.add(deleteButton);
			lst.add(emptyButton);
			lst.add(clearButton);
			
			getGrid().getColumnByKey("Version").setWidth(lst.size() * TO_DISTRIBUTE_COLUMN + "em");
//			getGrid().setTextAlign(ColumnTextAlign.START);
			
			actionLayout.add(editButton, deleteButton, emptyButton, clearButton);
			return actionLayout;
		}).setKey("Version");
	}

	public static Dialog createEmptyDialog(Consumer<String> action) {
		Dialog emptyDialog = new Dialog();
		emptyDialog.setDraggable(true);
		emptyDialog.setCloseOnEsc(true);
		emptyDialog.setResizable(true);

		H4 title = new H4(EMPTY_VERSION);

		Span confirmMessage = new Span(WANT_TO_EMPTY);

		Button cancel = new Button(CANCEL_BTN, event -> {
			emptyDialog.close();
		});

		cancel.getStyle().set("margin-inline-end", "auto");

		Button confirm = new Button(YES, event -> {
			action.accept(null);
			emptyDialog.close();
		});

		Button noBtn = new Button(NO, event -> {
			emptyDialog.close();
		});

		confirm.addThemeVariants(ButtonVariant.LUMO_ERROR);

		CheckboxGroup<String> checkboxGroup = new CheckboxGroup<>();
		checkboxGroup.setItems(BACKUP_GROUPS, BACKUP_PASSIVE_ELEMENT);
		checkboxGroup.addThemeVariants(CheckboxGroupVariant.LUMO_VERTICAL);
		
		Upload upload = new Upload();
		upload.getElement().setProperty("disabled", true);
		upload.setMaxFiles(0);
		upload.setDropAllowed(true);
		
		checkboxGroup.addValueChangeListener(listener -> {
			if(listener.getValue() != null && listener.getValue().size() > 0)
				upload.setMaxFiles(1);
			else
				upload.setMaxFiles(0);
		});

		HorizontalLayout layout = new HorizontalLayout(cancel, confirm, noBtn);
		layout.setJustifyContentMode(JustifyContentMode.END);

		emptyDialog.add(title, new Paragraph(), confirmMessage, new Paragraph(), checkboxGroup, upload, new Paragraph(),
				layout);
		emptyDialog.open();

		return emptyDialog;
	}
}