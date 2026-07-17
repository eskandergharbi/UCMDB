package com.nettom.ace.ucmdb.ui.utils;

import java.util.HashSet;
import java.util.function.Consumer;

import com.hazelcast.util.function.BiConsumer;
import com.nettom.ace.ucmdb.domain.model.NepObject;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H4;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent.JustifyContentMode;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class DialogUtils {

	public static final String DELETE_BTN = getTranslation("ucmdb.view.btn.delete");
	public static final String CANCEL_BTN = getTranslation("ucmdb.ui.page.button.cancel");
	public static final String DELETE_MESSAGE = getTranslation("ucmdb.view.delete-item");
	private static final String DELETE_CONFIRM = getTranslation("ucmdb.view.delete-item-confirm");
	private static final String DELETE_CANCEL = getTranslation("ucmdb.view.delete-item-cancel");
	protected static final String CONFIRM_BUTTON = getTranslation("ace.ucmdb.form.button.save");
	protected static final String BUTTON_CANCEL = getTranslation("ace.ucmdb.form.button.cancel");
	private static final String BUTTON_DISCARD = getTranslation("ace.ucmdb.form.button.discard");
	protected static final String SAVE_CHANGE_BUTTON = getTranslation("ace.ucmdb.form.button.save.change");

	public static Dialog createConfirmDialog(String dialogTitle, String confirmationMessage, Consumer<String> action) {
		Dialog deleteDialog = new Dialog();
		deleteDialog.setDraggable(true);
		deleteDialog.setCloseOnEsc(true);
		deleteDialog.setResizable(true);

		H4 title = new H4(dialogTitle);

		Span confirmMessage = new Span(confirmationMessage);

		Button cancel = new Button(CANCEL_BTN, event -> {
			deleteDialog.close();
		});

		Button confirm = new Button(DELETE_BTN, event -> {
			action.accept(null);
			deleteDialog.close();
		});

		confirm.addThemeVariants(ButtonVariant.LUMO_ERROR);

		HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
		layout.setJustifyContentMode(JustifyContentMode.END);

		deleteDialog.add(title, new Paragraph(), confirmMessage, new Paragraph(), layout);
		deleteDialog.open();

		return deleteDialog;
	}
	
	public static Dialog createConfirmationDialog(String dialogTitle, String confirmationMessageWithSpaces, Consumer<String> action) {
		Dialog deleteDialog = new Dialog();
		deleteDialog.setDraggable(true);
		deleteDialog.setCloseOnEsc(true);
		deleteDialog.setResizable(true);

		H3 title = new H3(dialogTitle);
		title.getStyle()
	    .set("font-weight", "bold")
	    .set("font-size", "1.5em")
	    .set("margin-bottom", "0.5em");

		Paragraph confirmMessage = new Paragraph(confirmationMessageWithSpaces);
//		confirmMessage.getStyle().set("white-space", "pre-line");
		confirmMessage.getStyle()
	    .set("white-space", "pre-line")
	    .set("font-size", "1.1em")
	    .set("color", "var(--lumo-body-text-color)")
	    .set("font-weight", "500");
		
		Button cancel = new Button(CANCEL_BTN, event -> {
			deleteDialog.close();
		});

		Button confirm = new Button(CONFIRM_BUTTON, event -> {
			action.accept(null);
			deleteDialog.close();
		});

		confirm.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
		layout.setJustifyContentMode(JustifyContentMode.END);

		deleteDialog.add(title, new Paragraph(), confirmMessage, new Paragraph(), layout);
		deleteDialog.open();

		return deleteDialog;
	}

	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	public static Dialog createConfirmDialog(NepObject invNode, BiConsumer<NepObject, String> action) {

		Dialog confirmDialog = new Dialog();

		Text headline = new Text(DELETE_MESSAGE);

		Button confirmButton = new Button(DELETE_CONFIRM);
		confirmButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_ERROR);

		confirmDialog.add(headline);

		confirmButton.addClickListener(event -> {
			action.accept(invNode, invNode.getId());
			confirmDialog.close();
		});

		Button cancelButton = new Button(DELETE_CANCEL, event -> confirmDialog.close());
		cancelButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		HorizontalLayout buttonsLayout = new HorizontalLayout();
		buttonsLayout.setWidthFull();

		FlexLayout horizontalLayout = new FlexLayout();
		horizontalLayout.setWidthFull();
		buttonsLayout.setJustifyContentMode(JustifyContentMode.END);

		buttonsLayout.add(cancelButton, confirmButton);

		confirmDialog.add(buttonsLayout, horizontalLayout);

		return confirmDialog;
	}

	public static Dialog createConfirmDeleteDialog(String dialogTitle, String confirmationMessage,
			Consumer<ClickEvent<Button>> confirmAction, Consumer<ClickEvent<Button>> cancelAction) {
		Dialog deleteDialog = new Dialog();
		deleteDialog.setDraggable(true);
		deleteDialog.setCloseOnEsc(true);
		deleteDialog.setResizable(true);

		H4 title = new H4(dialogTitle);

		Span confirmMessage = new Span(confirmationMessage);

		Button cancel = new Button(CANCEL_BTN, event -> {
			cancelAction.accept(event);
			deleteDialog.close();
		});

		Button confirm = new Button(DELETE_BTN, event -> {
			confirmAction.accept(event);
			deleteDialog.close();
		});

		confirm.addThemeVariants(ButtonVariant.LUMO_ERROR);

		HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
		layout.setJustifyContentMode(JustifyContentMode.END);

		deleteDialog.add(title, new Paragraph(), confirmMessage, new Paragraph(), layout);
		deleteDialog.open();

		return deleteDialog;
	}

	public static Dialog createConfirmDialog(String dialogTitle, String confirmationMessage, String confirmButton,
			Consumer<ClickEvent<Button>> confirmAction, Consumer<ClickEvent<Button>> cancelAction) {
		Dialog deleteDialog = new Dialog();
		deleteDialog.setDraggable(true);
		deleteDialog.setCloseOnEsc(true);
		deleteDialog.setResizable(true);

		H4 title = new H4(dialogTitle);

		Span confirmMessage = new Span(confirmationMessage);

		Button cancel = new Button(CANCEL_BTN, event -> {
			cancelAction.accept(event);
			deleteDialog.close();
		});

		Button confirm = new Button(confirmButton, event -> {
			confirmAction.accept(event);
			deleteDialog.close();
		});

		confirm.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		HorizontalLayout layout = new HorizontalLayout(cancel, confirm);
		layout.setJustifyContentMode(JustifyContentMode.END);

		deleteDialog.add(title, new Paragraph(), confirmMessage, new Paragraph(), layout);
		deleteDialog.open();

		return deleteDialog;
	}

	public static Dialog beforeLeaveConfirmDialog(Consumer<ClickEvent<Button>> confirmAction,
			Consumer<ClickEvent<Button>> cancelAction, Consumer<ClickEvent<Button>> discardAction) {
		Dialog confirmDialog = new Dialog();
		confirmDialog.add(new Text(UcmdbI18NProvider.getTranslation("ace.ucmdb.save.discard.message")));

		Button confirmButton = new Button(SAVE_CHANGE_BUTTON, event -> {
			confirmAction.accept(event);
			confirmDialog.close();
		});
		confirmButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);

		Button cancelButton = new Button(BUTTON_CANCEL, event -> {
			cancelAction.accept(event);
			confirmDialog.close();
		});
		cancelButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

		Button discardButton = new Button(BUTTON_DISCARD, event -> {
			discardAction.accept(event);
			confirmDialog.close();
		});
		discardButton.addThemeVariants(ButtonVariant.LUMO_ERROR);

		discardButton.getStyle().set("margin-left", "10px");
		cancelButton.getStyle().set("margin-left", "10px");
		HorizontalLayout btns = new HorizontalLayout();
		btns.add(confirmButton, discardButton, cancelButton);
		btns.setJustifyContentMode(JustifyContentMode.CENTER);
		confirmDialog.add(btns);
		confirmDialog.open();
		return confirmDialog;
	}

	public static Dialog createOptionsDialog(String message, HashSet<String> options, Consumer<String> confirmAction) {
		Dialog confirmDialog = new Dialog();
		confirmDialog.add(new Text(message));
		confirmDialog.add(new Span());
		Button confirmButton = new Button("Internal Connection", event -> {
			confirmAction.accept(event.getSource().getText());
			confirmDialog.close();
		});
		confirmButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);

		Button cancelButton = new Button("External Connection", event -> {
			confirmAction.accept(event.getSource().getText());
			confirmDialog.close();
		});
		cancelButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS);

		Button discardButton = new Button(BUTTON_CANCEL, event -> {
			confirmDialog.close();
		});
		discardButton.addThemeVariants(ButtonVariant.LUMO_ERROR);

		discardButton.getStyle().set("margin-left", "10px");
		cancelButton.getStyle().set("margin-left", "10px");
		HorizontalLayout btns = new HorizontalLayout();
		btns.add(confirmButton, cancelButton, discardButton);
		btns.setJustifyContentMode(JustifyContentMode.CENTER);
		confirmDialog.add(btns);
		confirmDialog.open();
		return confirmDialog;

	}

	public static void showView(Component view, String title) {
		Dialog dialog = new Dialog();
	    dialog.setCloseOnEsc(true);
	    dialog.setDraggable(true);
	    dialog.setResizable(true);
	    dialog.setCloseOnOutsideClick(true);
	    dialog.setWidth("50%");
	    dialog.setHeight("60%");
	    dialog.getElement().getStyle().set("padding", "0");

	    // Title
	    Span titleSpan = new Span(title);
	    titleSpan.getStyle()
	        .set("font-weight", "bold")
	        .set("font-size", "16px")
	        .set("margin-left", "10px");

	    // Title Bar Layout
	    HorizontalLayout titleBar = new HorizontalLayout();
	    titleBar.setWidth("100%");
	    titleBar.setSpacing(false);
	    titleBar.setPadding(true);
	    titleBar.getElement().getStyle()
	        .set("background-color", "#F5F5F5")
	        .set("border-bottom", "1px solid #DDD")
	        .set("align-items", "center")
	        .set("display", "flex");

	    titleBar.add(titleSpan);

	    // Content area
	    VerticalLayout contentLayout = new VerticalLayout();
	    contentLayout.setSizeFull();
	    contentLayout.setPadding(false);
	    contentLayout.setSpacing(false);
	    contentLayout.add(view);
	    
	    dialog.add(titleBar, contentLayout);
	    dialog.open();
	}
}
