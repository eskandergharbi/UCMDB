package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvAdditionalInformation;
import com.nettom.ace.ucmdb.domain.service.view.InvAdditionalInformationService;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.ElementAdditionalInfoCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.form.InvElementAdditionalInformationEditForm;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.DialogUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.BinderCrudEditor;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.crud.CrudI18n;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.data.provider.Query;

public class ElementAdditionalInformationView extends GenericEntityCrudView<InvAdditionalInformation, String> {

	private static final long serialVersionUID = -293554163219319098L;

	private static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	private static final String EDIT_ITEM = getTranslation("ucmdb.view.router.edit.vrf-routing-table.edit-vrf");
	private static final String ALL = getTranslation("ucmdb.views.all");
	private static final String UNCATEGORIZED = getTranslation("ucmdb.views.Uncategorized");
	private static final String EDIT = getTranslation("ucmdb.view.editCase");
	private static final String ELEMENT_ADDITIONAL_INFO = getTranslation("ucmdb.view.element.additional.info");
	private static final String NEW = getTranslation("ucmdb.views.new");

	private boolean fullReport;
	private String elementId;
	private PossibleNodeType nodeType;
	private boolean newCase = false;
	private String delete_permission;
	private String edit_permission;

	private Consumer<InvAdditionalInformation> afterDeletionAction = null;
	private Predicate predicate;
	public ElementAdditionalInformationView(InvAdditionalInformationService service, boolean fullReport,
			String elementId, PossibleNodeType possibleNodeType) {
		super(QInvAdditionalInformation.invAdditionalInformation, service, ELEMENT_ADDITIONAL_INFO);
		this.fullReport = fullReport;
		this.elementId = elementId;
		this.nodeType = possibleNodeType;
		 

		Predicate predicate = QInvAdditionalInformation.invAdditionalInformation.elementId.eq(elementId)
				.and(QInvAdditionalInformation.invAdditionalInformation.versionId
						.eq(UcmdbConstantUtils.getSelectedVersionId()));
		setFilter(predicate);
		

		dataProvider.refreshAll();

		delete_permission = UcmdbActionConst.getElementAdditionalInformationPermission(possibleNodeType).get("delete");
		edit_permission = UcmdbActionConst.getElementAdditionalInformationPermission(possibleNodeType).get("update");

		addCrudEditColumn();
 		setEditor(createInvAdditionalInformationEditor(service));
 		exportItem(UcmdbActionConst.getElementAdditionalInformationPermission(possibleNodeType).get("export"));
	}

	@Override
	protected void addButtons() {
		Button newBtn = addNewItemButton();
		newBtn.setText("New");
		newBtn.setId("ELEMENT_ADDITIONAL_INFO");
		newBtn.removeThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_PRIMARY);

		if (nodeType != null && !SecurityUtils
				.isAccessGranted(UcmdbActionConst.getElementAdditionalInformationPermission(nodeType).get("create")))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		addToolbarButton(newBtn);
		addImportCsvButton(ElementAdditionalInfoCsvImportContainer.class);
		super.addButtons();
	}

	public BinderCrudEditor<InvAdditionalInformation> createInvAdditionalInformationEditor(
			InvAdditionalInformationService service) {

		InvElementAdditionalInformationEditForm invElementAdditionalInformationEditForm = new InvElementAdditionalInformationEditForm(
				service);

		BinderCrudEditor<InvAdditionalInformation> bce = new BinderCrudEditor<InvAdditionalInformation>(
				invElementAdditionalInformationEditForm.getBinder(), invElementAdditionalInformationEditForm) {
			private static final long serialVersionUID = 1L;

			@Override
			public void setItem(InvAdditionalInformation item, boolean validate) {
				if (item.getId() != null)
					newCase = false;
				else
					newCase = true;

				CrudI18n i18n = CrudI18n.createDefault();

				i18n.setEditItem("");
				i18n.setNewItem("");
				getCrud().setI18n(i18n);
				item.setVersionId(getSelectedVersionId());
				item.setElementId(elementId);
				invElementAdditionalInformationEditForm.setItem(item, nodeType, newCase);
				super.setItem(item, validate);
			};

			@Override
			public InvAdditionalInformation getItem() {
				InvAdditionalInformation additionalInformation = super.getItem();
				return invElementAdditionalInformationEditForm.getItem(additionalInformation, elementId, nodeType);
			}
		};
		return bce;
	}

	public ElementAdditionalInformationView(InvAdditionalInformationService service,
			PossibleNodeType possibleNodeType) {
		this(service, true, null, possibleNodeType);
	}

	@Override
	protected void setupGrid() {
		super.setupGrid();
		if (fullReport) {

			addColumn(InvAdditionalInformation::getElementType, "Object Type", "Object Type",
					QInvAdditionalInformation.invAdditionalInformation.elementType);
		}
	}

	public void addEditColumn(Consumer<InvAdditionalInformation> editAction) {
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

			if (delete_permission != null) {
				if (!SecurityUtils.isAccessGranted(delete_permission))
					deleteButton.setEnabled(false);
				else
					deleteButton.setEnabled(true);
			}

			IronIcon eyeIcon = new IronIcon("vaadin", "edit");
			Button editButton = new Button(eyeIcon);
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", EDIT_ITEM);

			if (edit_permission != null) {
				if (!SecurityUtils.isAccessGranted(edit_permission))
					editButton.setEnabled(false);
				else
					editButton.setEnabled(true);
			}
			
			deleteButton.addClickListener(event -> {
				Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE,
						(e) -> deleteInvAdditionalInformation(element));
				confirmDialog.open();
			});

			editButton.addClickListener(e -> edit(element, Crud.EditMode.EXISTING_ITEM));

			actionLayout.add(editButton, deleteButton);
			return actionLayout;
		});
	}

	private void deleteInvAdditionalInformation(InvAdditionalInformation invAdditionalInformation) {
		try {
			if (invAdditionalInformation.getdType().equals("ElementAdditionalInfoFixed")) {
				Notification
						.show("You Can't delete " + invAdditionalInformation.getAttribute()
								+ " it's an Element Additional Info fixed", 3000, Notification.Position.MIDDLE)
						.addThemeVariants(NotificationVariant.LUMO_ERROR);
			} else {
				UcmdbServices.getInstance().getInvAdditionalInformationService().delete(invAdditionalInformation);
				NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);

				if (afterDeletionAction != null)
					afterDeletionAction.accept(invAdditionalInformation);

				getDataProvider().refreshAll();
			}
		} catch (Exception e) {
			NotificationManager.showErrorNotification("Error", e);
		}
	}

	public List<String> getListCategory(InvAdditionalInformation item) {
		List<InvAdditionalInformation> allItemsList = this.getGrid().getDataProvider().fetch(new Query<>())
				.collect(Collectors.toList());

		List<String> categories = new ArrayList<>();

		categories = allItemsList.stream().map(InvAdditionalInformation::getCategory).filter(Objects::nonNull)
				.collect(Collectors.toList());

		if (item.getId() != null) {
			InvAdditionalInformation invAdditionalInformation = UcmdbServices.getInstance()
					.getInvAdditionalInformationService().getElementById(item.getId());

			if (invAdditionalInformation != null && invAdditionalInformation.getCategory() != null)
				categories.remove(invAdditionalInformation.getCategory());
			categories.add(item.getCategory());
		} else {
			if (!categories.contains(item.getCategory()))
				categories.add(item.getCategory());

		}

		categories.add(0, ALL);
		categories.add(1, UNCATEGORIZED);

		List<String> categoriesList = new ArrayList<>(new LinkedHashSet<>(categories));
		return categoriesList;
	}

	public List<String> getListCategoryOnDelete(InvAdditionalInformation item) {
		List<InvAdditionalInformation> allItemsList = this.getGrid().getDataProvider().fetch(new Query<>())
				.collect(Collectors.toList());

		List<String> categories = new ArrayList<>();

		categories = allItemsList.stream().map(InvAdditionalInformation::getCategory).filter(Objects::nonNull)
				.collect(Collectors.toList());

		categories.remove(item.getCategory());

		categories.add(0, ALL);
		categories.add(1, UNCATEGORIZED);

		List<String> categoriesList = new ArrayList<>(new LinkedHashSet<>(categories));
		return categoriesList;
	}

	public void setAfterDeletionAction(Consumer<InvAdditionalInformation> afterDeletionAction) {
		this.afterDeletionAction = afterDeletionAction;
	}

	public ElementAdditionalInformationView(InvAdditionalInformationService service) {
		super(QInvAdditionalInformation.invAdditionalInformation, service, ELEMENT_ADDITIONAL_INFO);
		this.fullReport = true;
		addVersionFilter(QInvAdditionalInformation.invAdditionalInformation.versionId);
		dataProvider.refreshAll();

		addCrudEditColumn();
		setEditor(createInvAdditionalInformationEditor(service));
	}

	@Override
	protected void onSaveSuccess(InvAdditionalInformation entity) {
		NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);
	}
	@Override
	protected Predicate setUpInitialFilter(Predicate filter) {
		    Predicate finalPredicate;

		    if (this.predicate != null && filter != null) {
		        finalPredicate = ExpressionUtils.allOf(this.predicate, filter);
		    } else if (this.predicate != null) {
		        finalPredicate = this.predicate;
		    } else {
		        finalPredicate = filter;
		    }

		    return finalPredicate;
		}

	
}
