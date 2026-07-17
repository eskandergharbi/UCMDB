package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.customer.InvCustomer;
import com.nettom.ace.ucmdb.domain.model.customer.QInvCustomer;
import com.nettom.ace.ucmdb.domain.service.view.InvCustomerService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.csvimport.containers.CustomNEAssociationCsvImportContainer;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.QueryParameters;

public class CustomerView extends GenericEntityCrudView<InvCustomer, String> {

	private static final long serialVersionUID = -6160550644608540440L;

	public static final String NEW_CUSTOMER = getTranslation("ucmdb.view.customer.add-buttom");
	public static final String DEACTIVE_CONFIRM_MESSAGE = getTranslation("ucmdb.view.deactive.confirm.message");
	private static final String YES_DEACTIVE = getTranslation("ucmdb.view.customer.deactive.yes");
	private static final String NO_DEACTIVE = getTranslation("ucmdb.view.customer.deactive.no");

	public CustomerView(InvCustomerService service) {
		super(QInvCustomer.invCustomer, service);
		exportItem(UcmdbActionConst.EXPORT_CUSTOMER_MANAGEMENT);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_CUSTOMER);
		newBtn.setId("ADD_CUSTOMER");

		if (!SecurityUtils.isAccessGranted(UcmdbActionConst.CREATE_CUSTOMER_MANAGEMENT))
			newBtn.setEnabled(false);
		else
			newBtn.setEnabled(true);

		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap();
			parameters.put(AppConst.CREATE, Arrays.asList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.STATIC_ELEMENT_CUSTOMER_GENERAL, param);
		});
		addImportCsvButton(CustomNEAssociationCsvImportContainer.class);
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		editAndDeactiveActionsColumn((element) -> {
//			UcmdbUIUtils.navigate("static_element/customer/" + element.getCustomerId() + "/general");
			UcmdbUIUtils.navigateToEditForm(element.getCustomerId(), AppRouteConstant.STATIC_ELEMENT_CUSTOMER);
		}, (element) -> {
			// delete(element);
		});
		super.setupGrid();
	}

	public void editAndDeactiveActionsColumn(Consumer<InvCustomer> editAction, Consumer<InvCustomer> deactiveAction) {
		this.getGrid().addComponentColumn(entity -> {
			HorizontalLayout actions = new HorizontalLayout();
			// edit action
			Button editButton = new Button(VaadinIcon.EDIT.create());
			editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE,
					ButtonVariant.LUMO_LARGE);
			editButton.getElement().setAttribute("title", "Edit Element");
			editButton.addClickListener(e -> {
				editAction.accept(entity);
			});

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.EDIT_CUSTOMER_MANAGEMENT))
				editButton.setEnabled(false);
			else
				editButton.setEnabled(true);

			actions.add(editButton);
			String status = null;
			if (entity != null && entity.getActivationStatus() != null) {
				status = entity.getActivationStatus().name();
			}
			Icon icon = createStatusIcon(status);
			Button deactiveButton = new Button(icon);
			Button enableButton = new Button();

			deactiveButton.getElement().setAttribute("title", getTranslation("ucmdb.view.deactive.element"));
			deactiveButton.getStyle().set("background-color", "transparent");
			deactiveButton.getStyle().set("border", "none");
			enableButton.getStyle().set("background-color", "transparent");
			enableButton.getStyle().set("border", "none");
			enableButton.setEnabled(false);

			if (!SecurityUtils.isAccessGranted(UcmdbActionConst.ACTIVE_DEACTIVE_CUSTOMER_MANAGEMENT))
				deactiveButton.setEnabled(false);
			else
				deactiveButton.setEnabled(true);

			deactiveButton.addClickListener(event -> {
				Dialog confirmDialog = new Dialog();
				confirmDialog.setCloseOnOutsideClick(false);
				confirmDialog.setCloseOnEsc(false);

				Span message = new Span(DEACTIVE_CONFIRM_MESSAGE);
				Button yesButton = new Button(YES_DEACTIVE, e -> {
					deactiveAction.accept(entity);
					try {
						UcmdbServiceProvider.getInstance().getCustomerService().deactiveCustomer(entity);
						NotificationManager
								.autoCloseableSuccessNotification("ace.ucmdb.customer.data.updated.successfully", 3000);
					} catch (UcmdbException msg) {
						msg.printStackTrace();
					}
					confirmDialog.close();
					this.getGrid().getDataProvider().refreshAll();
				});

				Button noButton = new Button(NO_DEACTIVE, e -> {
					deactiveAction.accept(entity);
					confirmDialog.close();
				});
				yesButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);
				noButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

				HorizontalLayout buttonLayout = new HorizontalLayout(yesButton, noButton);
				buttonLayout.setSpacing(true);

				confirmDialog.add(message, buttonLayout);
				confirmDialog.open();
			});
			if (status != null && "Active".equalsIgnoreCase(status))
				actions.add(deactiveButton);
			if (status != null && "Inactive".equalsIgnoreCase(status))
				actions.add(enableButton);

			return actions;
		}).setKey(UcmdbConstant.DEFAULT_ACTION_KEY).setHeader("");
	}

	private Icon createStatusIcon(String status) {
		if (status == null || status.trim().isEmpty()) {
			Icon icon = VaadinIcon.QUESTION.create();
			icon.getElement().getThemeList().add("badge");
			icon.getStyle().set("color", "gray");
			return icon;
		}
		boolean isAvailable = "Active".equalsIgnoreCase(status);
		Icon icon;
		if (isAvailable) {
			icon = VaadinIcon.CLOSE_SMALL.create();
			icon.getElement().getThemeList().add("badge success");
			icon.getStyle().set("color", "red");
		} else {
			icon = VaadinIcon.CHECK.create();
			icon.getElement().getThemeList().add("badge error");
			icon.getStyle().set("color", "red");
		}
		icon.getStyle().set("padding", "var(--lumo-space-xs");
		return icon;
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.CUSTOMER_MANAGEMENT_SHOW_REPORT);
	}
}
