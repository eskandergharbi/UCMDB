package com.nettom.ace.ucmdb.ui.common;

import static com.nettom.ace.ucmdb.domain.service.UcmdbGenericEntityService.getIdStatic;

import com.mobinets.nep.client.app.HasLogger;
import com.nettom.ace.ucmdb.domain.model.Followed;
import com.nettom.ace.ucmdb.ui.ScreenSize;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.utils.AuthenticationUtils;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep;
import com.vaadin.flow.component.formlayout.FormLayout.ResponsiveStep.LabelsPosition;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 
 * @author Manita
 *
 */
public class CommonForm extends VerticalLayout implements HasLogger {

	private static final long serialVersionUID = 1L;
	protected static final String H_20_PX = "20px";
	protected static final String CONFIRM_BUTTON = getTranslation("ace.ucmdb.form.button.save");
	protected static final String BUTTON_CANCEL = getTranslation("ace.ucmdb.form.button.cancel");

	private final FormLayout formLayout;
	protected Button saveButton;

	public static String getTranslation(String key) {
		Objects.requireNonNull(key, "Translation key cannot be null");
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public static String getTranslationWithParams(String key, Object... params) {
		Objects.requireNonNull(key, "Translation key cannot be null");
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale(), params);
	}

	public static HorizontalLayout createSectionHeader(String title) {
		Objects.requireNonNull(title, "Title cannot be null");

		HorizontalLayout section = new HorizontalLayout();
		H4 header = new H4(title);
		Hr hr = new Hr();
		section.add(header, hr);
		section.setDefaultVerticalComponentAlignment(HorizontalLayout.Alignment.CENTER);
		section.setWidthFull();
		return section;
	}

	public String getSelectedVersion() {
        return UcmdbConstantUtils.getSelectedVersionId();
	}

    public static <T extends Followed> T createNew(Class<T> clazz) {
        try {
            T instance = clazz.getDeclaredConstructor().newInstance();

            String userName = AuthenticationUtils.getUserName();
            LocalDateTime now = LocalDateTime.now();

            instance.setId(getIdStatic());
            instance.setInsertBy(userName);
            instance.setInsertdate(now);
            return instance;

        } catch (Exception e) {
            throw new IllegalStateException(
                "Unable to create Followed entity: " + clazz.getName(), e
            );
        }
    }
	public CommonForm() {
		formLayout = new FormLayout();
		setSizeFull();
		formLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		addClassName("border-resize");
		add(formLayout);
	}

	public CommonForm(boolean addToolBar) {
		formLayout = new FormLayout();
		saveButton = createSaveButton();
		setSizeFull();
		formLayout.setResponsiveSteps(new ResponsiveStep(ScreenSize.XS.size() + "px", 3, LabelsPosition.TOP));
		addClassName("border-resize");
		if (addToolBar)
			add(toolBarLayout());
		add(formLayout);
	}

	private Button createSaveButton() {
		Button saveButton = new Button("Save");

		saveButton.addClickListener(event -> {
			handleSaveAction();
		});
		
		saveButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		saveButton.getStyle().set("margin-inline-end", "auto");
	
		return saveButton;
	}

	protected void handleSaveAction() {

		Dialog confirmDialog = new Dialog();
		confirmDialog.add(new Text(UcmdbI18NProvider.getTranslation("ace.ucmdb.save.confirm.message")));

		Button confirmButton = new Button(CONFIRM_BUTTON, event -> {
			try {
				this.saveAction();
				NotificationManager.autoCloseableSuccessNotification("ace.ucmdb.saving.compeleted.successfully", 3000);

			} catch (Exception e) {
				getLogger().error("Error while Saving Element :", e);
				NotificationManager.autoCloseableErrorNotification(
						e.getMessage() != null ? e.getMessage() : "Error while saving", 3000);

			}
			confirmDialog.close();
		});
		Button cancelButton = new Button(BUTTON_CANCEL, event -> confirmDialog.close());
		cancelButton.getStyle().set("margin-left", "10px");
		HorizontalLayout btns = new HorizontalLayout();
		btns.add(confirmButton, cancelButton);
		btns.setJustifyContentMode(JustifyContentMode.CENTER);
		confirmDialog.add(btns);

		confirmDialog.open();

	}

	protected void saveAction() {

	}

	protected HorizontalLayout toolBarLayout() {
		HorizontalLayout actionsLayout = new HorizontalLayout();
		actionsLayout.setId("edit_tab_toolbar_actions");
		actionsLayout.setHeight(H_20_PX);
		actionsLayout.setMargin(false);
		actionsLayout.setPadding(false);
		actionsLayout.setAlignItems(Alignment.START);
		actionsLayout.setJustifyContentMode(JustifyContentMode.START);
		actionsLayout.addClassName("actions-layout");
		actionsLayout.setHeight("33px");
		actionsLayout.add(saveButton);
		return actionsLayout;
	}

	public FormLayout getFormLayout() {
		return formLayout;
	}
}
