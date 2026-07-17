package com.nettom.ace.ucmdb.ui.utils;

import java.util.function.Consumer;

import com.nettom.ace.ucmdb.ui.ImageConstant;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.crud.Crud;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.IronIcon;
import com.vaadin.flow.component.icon.VaadinIcon;

public class GridUtils<E> {
	
	public static final String DELETE_MESSAGE = getTranslation("ucmdb.view.delete-item");
	protected static final String DEFAULT_ACTION_KEY = "DEFAULT_ACTION_KEY";
	public static final String DISCARD_MESSAGE = "There are unsaved modifications to the %s. Discard changes?";
	public static final String SAVED_ERROR = getTranslation("ucmdb.view.save.error.message");
	public static final String DELETE_ITEM = getTranslation("ucmdb.view.delete.item");
	public static final String DESACTIVE_ITEM = getTranslation("ucmdb.view.desactive.item");
	public static final String DESACTIVE_CONFIRM_MESSAGE = getTranslation("ucmdb.view.desactive.confirm.message");
	public static final String DELETE_CONFIRM_MESSAGE = getTranslation("ucmdb.view.delete.confirm.message");
	public static final String DELETE_BTN = getTranslation("ucmdb.view.btn.delete");
	public static final String CANCEL_BTN = getTranslation("ucmdb.ui.page.button.cancel");
	public static final String SAVE_BTN = getTranslation("ucmdb.view.form.save");
	public static final String DEFAULT_DELETE_KEY = "DEFAULT_DELETE_KEY";
	public static final String DELETE_SUCCESS = getTranslation("ucmdb.ucmdb.deleting.compeleted.successfully");
	public static final String DELETE_CONFIRM = getTranslation("ucmdb.view.delete-item-confirm");
	public static final String DELETE_CANCEL = getTranslation("ucmdb.view.delete-item-cancel");
	public static final String EDIT_ELEMENT = getTranslation("ucmdb.view.edit-item");

	
    
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}

	    public static<E> Button createEditButton(Consumer<E> editAction, E entity) {
	        IronIcon eyeIcon = new IronIcon("vaadin", "edit");
	        Button editButton = new Button(eyeIcon);
	        editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_LARGE);
	        editButton.getElement().setAttribute("title", "Edit Element");
	        editButton.addClickListener(e -> editAction.accept(entity));
	        return editButton;
	    }

	    public static<E> Button createDeleteButton(Consumer<E> deleteAction, E entity) {
	        IronIcon trashIcon = new IronIcon(ImageConstant.VAADIN, ImageConstant.TRASH_ICON);
	        Button deleteButton = new Button(trashIcon);
	        deleteButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_SMALL);
	        deleteButton.getElement().setAttribute("title", "Delete Element");
	        deleteButton.addClickListener(event -> {
	            Dialog confirmDialog = DialogUtils.createConfirmDialog(DELETE_ITEM, DELETE_CONFIRM_MESSAGE, (e) -> deleteAction.accept(entity));
	            confirmDialog.open();
	        });
	        return deleteButton;
	    }

	    public static<E> Button createShowButton(String titre,Consumer<E> showAction, E entity) {
	        IronIcon showIcon = new IronIcon(ImageConstant.VAADIN, ImageConstant.EYE_ICON);
	        Button showButton = new Button(showIcon);
	        showButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_LARGE);
	        showButton.getElement().setAttribute("title", titre);
	        showButton.addClickListener(e -> showAction.accept(entity));
	        return showButton;
	    }
	    

	    public static<E> Button createDeactivateButton(Consumer<E> deactivateAction, E entity) {
	        IronIcon trashIcon = new IronIcon(ImageConstant.VAADIN, ImageConstant.EYE_ICON);
	        Button deactivateButton = new Button(trashIcon);
	        deactivateButton.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_SMALL);
	        deactivateButton.getElement().setAttribute("title", "Deactivate Element");
	        deactivateButton.addClickListener(event -> {
	            Dialog confirmDialog = DialogUtils.createConfirmDialog(DESACTIVE_ITEM, DESACTIVE_CONFIRM_MESSAGE, (e) -> deactivateAction.accept(entity));
	            confirmDialog.open();
	        });
	        return deactivateButton;
	    }
	    
	    public static Button createEditButton() {
	        IronIcon eyeIcon = new IronIcon("vaadin", "edit");
	        Button editButton = new Button(eyeIcon);
	        editButton.addThemeVariants(ButtonVariant.LUMO_SUCCESS, ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_LARGE);
	        editButton.getElement().setAttribute("title", "Edit Element");
	        return editButton;
	    }
	
	    public static <E> Button createEditButton(E item, Crud.EditMode editMode, Consumer<E> editAction) {
	        IronIcon eyeIcon = new IronIcon("vaadin", "edit");
	        eyeIcon.getStyle().set("color", "var(--lumo-success-text-color)");
	        Button editButton = new Button(eyeIcon);
	        editButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_LARGE);
	        editButton.addClickListener(e -> editAction.accept(item));
	        return editButton;
	    }

	    public static Button createFullScreenButton(String cssClass, Component targetComponent) {
	        final Button[] fullscreenButtonHolder = new Button[1];

	        Icon fullscreenIcon = VaadinIcon.EXPAND_SQUARE.create();
	        fullscreenIcon.addClassName("style-full-screen");

	        fullscreenButtonHolder[0] = new Button(fullscreenIcon, event -> {
	            toggleFullScreen(targetComponent);

	            UI.getCurrent().getPage().executeJs("return !!document.fullscreenElement;")
	                    .then(Boolean.class, isFullscreen -> {
	                        Button btn = fullscreenButtonHolder[0];
	                        if (isFullscreen) {
	                            Icon compressIcon = VaadinIcon.EXPAND_SQUARE.create();
	                            compressIcon.addClassName("style-full-screen");
	                            btn.setIcon(compressIcon);
	                            btn.getElement().setProperty("title", "Toggle fullscreen");
	                        } else {
	                            Icon expandIcon = VaadinIcon.COMPRESS_SQUARE.create();
	                            expandIcon.addClassName("style-full-screen");
	                            btn.setIcon(expandIcon);
	                            btn.getElement().setProperty("title", "Back to normal screen");
	                        }
	                    });
	        });

	        if (cssClass != null && !cssClass.isEmpty()) {
	            fullscreenButtonHolder[0].addClassName(cssClass);
	        }
	        fullscreenButtonHolder[0].getElement().setProperty("title", "Toggle fullscreen");

	        return fullscreenButtonHolder[0];
	    }

	    private static void toggleFullScreen(Component component) {
	        UI.getCurrent().getPage().executeJs(
	            "const el = $0;" + // $0 refers to component
	            "const isDark = localStorage.getItem('darkMode') === 'true';" +
	            "const bg = isDark ? '#1e1e1e' : '#ffffff';" +
	            "if (!document.fullscreenElement) {" +
	            "   el.style.backgroundColor = bg;" +
	            "   el.style.width = '100%';" +
	            "   el.style.height = '100%';" +
	            "   el.requestFullscreen().then(() => {" +
	            "       const style = document.createElement('style');" +
	            "       style.innerHTML = `:fullscreen::backdrop { background: ${bg} !important; }`;" +
	            "       document.head.appendChild(style);" +
	            "   });" +
	            "} else if (document.exitFullscreen) {" +
	            "   document.exitFullscreen();" +
	            "   el.style.backgroundColor = '';" +
	            "}", 
	            component.getElement() // pass to javascript as $0
	        );
	    }







}