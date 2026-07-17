package com.nettom.ace.ucmdb.ui.explorer.views;

import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.network.InvLambdaService;
import com.nettom.ace.ucmdb.domain.model.view.network.QInvLambdaService;
import com.nettom.ace.ucmdb.domain.service.view.InvLambdaServiceService;
import com.nettom.ace.ucmdb.ui.AppConst;
import com.nettom.ace.ucmdb.ui.ImageConstant;
import com.nettom.ace.ucmdb.ui.UcmdbActionConst;
import com.nettom.ace.ucmdb.ui.common.NotificationManager;
import com.nettom.ace.ucmdb.ui.explorer.GenericEntityCrudView;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.security.SecurityUtils;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.utils.UcmdbUIUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.QueryParameters;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LambdaServiceView extends GenericEntityCrudView<InvLambdaService, String> {

	private static final long serialVersionUID = 2046206344610198060L;

	private static final String NEW_LAMBDA_SERVICE = getTranslation("ucmdb.view.lambda.service.add-buttom");

	public LambdaServiceView(InvLambdaServiceService invLambdaSService) {
		super(QInvLambdaService.invLambdaService, invLambdaSService);

		StringPath versionId = QInvLambdaService.invLambdaService.versionId;
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		Predicate p = filters.addFilter(versionId, versionId.eq(selectedVersion.getIdVersion()));
		dataProvider.setFilter(p);

		exportItem(UcmdbActionConst.EXPORT_LAMBDA_SERVICE);
	}

	@Override
	protected void addButtons() {
		Button newBtn = new Button(NEW_LAMBDA_SERVICE);
		newBtn.setId("ADD_NODE");
		newBtn.addClickListener(element -> {

			Map<String, List<String>> parameters = new HashMap<>();
			parameters.put(AppConst.CREATE, Collections.singletonList("true"));
			QueryParameters param = new QueryParameters(parameters);
			UcmdbUIUtils.navigate(AppRouteConstant.INV_LAMBDA_SERVICE_GENERAL, param);
		});
		addToolbarButton(newBtn);
		super.addButtons();
	}

	@Override
	protected void setupGrid() {
		addActionsColumn((element) -> UcmdbUIUtils.navigateToEditForm(element.getName(), AppRouteConstant.INV_LAMBDA_SERVICE), this::delete);
		
		super.setupGrid();
	}

	private void delete(InvLambdaService node) {
		try {
			UcmdbServices.getInstance().getLambdaServiceService().deleteLambdaService(node.getId(),getSelectedVersionId(),false);
			NotificationManager.autoCloseableSuccessNotification(DELETE_SUCCESS, 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}

	@Override
	protected boolean canActivate() {
		return SecurityUtils.isAccessGranted(UcmdbActionConst.LAMBDA_SERVICE_SHOW_REPORT);
	}

	@Override
	protected List<Button> getAdditionalActions(InvLambdaService entity) {
		List<Button> buttons = new ArrayList<>();
		Button renameButton = createRenameButton(entity);
		buttons.add(renameButton);
		return buttons;
	}

	private Button createRenameButton(InvLambdaService entity) {
		IronIcon editIcon = new IronIcon(ImageConstant.VAADIN, ImageConstant.EDIT_ICON);
		Button renameButton = new Button(editIcon);
		renameButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_SMALL);
		renameButton.getElement().setAttribute("title", getTranslation("ucmdb.view.rename.element"));
		renameButton.addClickListener(event -> showRenameDialog(entity));
		return renameButton;
	}

	private void showRenameDialog(InvLambdaService entity) {
		Dialog renameDialog = new Dialog();
		renameDialog.setDraggable(true);
		renameDialog.setCloseOnEsc(true);
		renameDialog.setResizable(true);

		H4 title = new H4(getTranslation("ucmdb.view.rename.lambda.service"));

		TextField nameField = new TextField(getTranslation("ucmdb.view.new.name"));
		nameField.setValue(entity.getName() != null ? entity.getName() : "");
		nameField.setWidthFull();

		Button cancel = new Button(CANCEL_BTN, event -> renameDialog.close());

		Button confirm = new Button(SAVE_BTN, event -> {
			rename(entity, nameField.getValue());
			renameDialog.close();
		});
		confirm.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
		layout.setJustifyContentMode(JustifyContentMode.END);

		renameDialog.add(title, new Paragraph(), nameField, new Paragraph(), layout);
		renameDialog.open();
	}

	private void rename(InvLambdaService entity, String newName) {
		try {
			UcmdbServices.getInstance().getLambdaServiceService().renameService(entity.getId(), newName, getSelectedVersionId());
			NotificationManager.autoCloseableSuccessNotification(getTranslation("ucmdb.view.rename.success"), 3000);
			getDataProvider().refreshAll();
		} catch (Exception e) {
			NotificationManager.autoCloseableErrorNotification(e.getMessage(), 3000);
		}
	}
}
