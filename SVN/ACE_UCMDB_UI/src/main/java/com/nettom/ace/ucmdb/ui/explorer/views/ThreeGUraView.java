package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.model.view.network.threeg.InvRegistrationArea;
import com.nettom.ace.ucmdb.domain.model.view.network.threeg.QInvRegistrationArea;
import com.nettom.ace.ucmdb.domain.service.network.threeg.InvRegistrationAreaService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.ThreeGUraForm;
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

public class ThreeGUraView extends GenericEntityCrudView<InvRegistrationArea, String> {

	private static final long serialVersionUID = -293554163219319098L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.vrf-routing-table.edit-vrf");
	private static final String ThreeG_URA = getTranslation("ucmdb.view.threeg.ura");

	private String elementId;
	private InvRegistrationAreaService service;
	private String id;

	public ThreeGUraView(InvRegistrationAreaService service, String elementId) {
		super(QInvRegistrationArea.invRegistrationArea, service, ThreeG_URA);
		this.service = service;
		this.elementId = elementId;
		// TODO
//		this.nodeType = 
//		addVersionFilter(QServiceArea.serviceArea.versionId);
		if (elementId != null) {
			id = UcmdbServiceProvider.getInstance().getThreeGRoutingAreaService()
					.findByObjectIdAndVersionId(elementId, getSelectedVersionId()).getId();
			Predicate predicate = null;
			if (id != null) {
				predicate = QInvRegistrationArea.invRegistrationArea.rac.eq(id)
						.and(QInvRegistrationArea.invRegistrationArea.versionId.eq(getSelectedVersionId()));
			}

			dataProvider.setFilter(predicate);
		}

		dataProvider.refreshAll();

		addNewItemButton();
		addCrudEditColumn();
		setEditor(createInvRegistrationAreaEditor(service));
	}

	public BinderCrudEditor<InvRegistrationArea> createInvRegistrationAreaEditor(InvRegistrationAreaService service) {
		ThreeGUraForm threeGUraForm = new ThreeGUraForm(service);

		BinderCrudEditor<InvRegistrationArea> bce = new BinderCrudEditor<InvRegistrationArea>(threeGUraForm.getBinder(),
				threeGUraForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvRegistrationArea item, boolean validate) {
				CrudI18n i18n = CrudI18n.createDefault();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				item.setVersionId(getSelectedVersionId());
//				item.setElementId(elementId);
				threeGUraForm.setItem(item, elementId);
				super.setItem(item, validate);
			};

			@Override
			public InvRegistrationArea getItem() {
				InvRegistrationArea invRegistrationArea = super.getItem();
				return threeGUraForm.getItem(invRegistrationArea, elementId);
			}
		};
		return bce;
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();

		addColumn(InvRegistrationArea::getObjectId, "ID", "3G Rac ID",
				QInvRegistrationArea.invRegistrationArea.objectId);
		addColumn(InvRegistrationArea::getName, "NAME", "3G Rac Name", QInvRegistrationArea.invRegistrationArea.name);
		addColumn(InvRegistrationArea::getInsertBy, "INSERTED_BY", "Inserted By",
				QInvRegistrationArea.invRegistrationArea.insertBy);
		addColumn(InvRegistrationArea::getChangedby, "CHNAGED_BY", "Changed By",
				QInvRegistrationArea.invRegistrationArea.changedby);
		addLocaleDateColumn(InvRegistrationArea::getInsertdate, "insertdate", UcmdbConstant.INSERT_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRegistrationArea.invRegistrationArea.insertdate);
		addLocaleDateColumn(InvRegistrationArea::getChangedate, "changedate", UcmdbConstant.UPDATE_DATE,
				UcmdbConstantUtils.getChoiceOfDateFormat(), QInvRegistrationArea.invRegistrationArea.changedate);
	}

	public void addEditColumn(Consumer<InvRegistrationArea> editAction) {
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
						(e) -> deleteUra(element));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteUra(InvRegistrationArea invRegistrationArea) {
		try {
			this.service.deleteUra(invRegistrationArea.getId(), invRegistrationArea.getVersionId());
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.THREEG_RAC_URA_REPORT);
	}
}