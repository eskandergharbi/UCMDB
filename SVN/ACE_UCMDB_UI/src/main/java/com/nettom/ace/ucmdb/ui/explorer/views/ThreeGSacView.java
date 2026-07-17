package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvServiceArea;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.QInvServiceArea;
import com.nettom.ace.ucmdb.domain.service.view.InvServiceAreaService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.ThreeGSacForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.querydsl.core.types.Predicate;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class ThreeGSacView extends GenericEntityCrudView<InvServiceArea, String> {

	private static final long serialVersionUID = -293554163219319098L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.vrf-routing-table.edit-vrf");
	private static final String ThreeG_SAC = getTranslation("ucmdb.view.threeg.sac");

	private String elementId;
	private InvServiceAreaService service;
	private String id;

	public ThreeGSacView(InvServiceAreaService service, String elementId) {
		super(QInvServiceArea.invServiceArea, service, ThreeG_SAC);
		this.service = service;
		this.elementId = elementId;
		// TODO
//		this.nodeType = 
//		addVersionFilter(QServiceArea.serviceArea.versionId);
		if (elementId != null) {
			id = UcmdbServiceProvider.getInstance().getThreeGLocationAreaService()
					.findByObjectIdAndVersionId(elementId, getSelectedVersionId()).getId();
			Predicate predicate = QInvServiceArea.invServiceArea.lac.eq(id)
					.and(QInvServiceArea.invServiceArea.versionId.eq(getSelectedVersionId()));

			dataProvider.setFilter(predicate);
		}

		dataProvider.refreshAll();

		addNewItemButton();
		addCrudEditColumn();
		setEditor(createInvServiceAreaEditor(service));
	}

	public BinderCrudEditor<InvServiceArea> createInvServiceAreaEditor(InvServiceAreaService service) {
		ThreeGSacForm threeGSacForm = new ThreeGSacForm(service);

		BinderCrudEditor<InvServiceArea> bce = new BinderCrudEditor<InvServiceArea>(threeGSacForm.getBinder(),
				threeGSacForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvServiceArea item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				item.setVersionId(getSelectedVersionId());
//				item.setElementId(elementId);
				threeGSacForm.setItem(item, elementId);
				super.setItem(item, validate);
			};

			@Override
			public InvServiceArea getItem() {
				InvServiceArea invServiceArea = super.getItem();
				return threeGSacForm.getItem(invServiceArea, elementId);
			}
		};
		return bce;
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addColumn(InvServiceArea::getObjectId, "ID", "3G Sac ID", QInvServiceArea.invServiceArea.objectId);
		addColumn(InvServiceArea::getName, "NAME", "3G Sac Name", QInvServiceArea.invServiceArea.name);
		addColumn(InvServiceArea::getInsertBy, "INSERTED_BY", "Inserted By", QInvServiceArea.invServiceArea.insertBy);
		addColumn(InvServiceArea::getChangedby, "CHNAGED_BY", "Changed By", QInvServiceArea.invServiceArea.changedby);
		addLocaleDateColumn(InvServiceArea::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvServiceArea.invServiceArea.insertdate);
		addLocaleDateColumn(InvServiceArea::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvServiceArea.invServiceArea.changedate);
	}

	public void addEditColumn(Consumer<InvServiceArea> editAction) {
		this.getGrid().addComponentColumn(element -> {
			HorizontalLayout actions = new HorizontalLayout();

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", UcmdbConstant.EDIT_SITE);
			editButton.addClickListener(e -> {
				editAction.accept(element);
			});

			actions.add(editButton);
			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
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

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_ITEM);
//			editButton.addClickListener(listener -> {
//				try {
//					this.service.saveServiceArea(element, getSelectedVersionId());
//				} catch (UcmdbException e1) {
//					e1.printStackTrace();
//				}
//			});

			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteSac(element));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteSac(InvServiceArea invServiceArea) {
		try {
			this.service.deleteSac(invServiceArea.getId(), invServiceArea.getVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.THREEG_LAC_SAC_REPORT);
	}
}
