package com.nettom.ace.ucmdb.ui.common.dm.ui;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.FlexComponent.Alignment;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

public class DmDialog extends Dialog{

	private static final long serialVersionUID = 1L;
	private Button confirmButton;
	public DmDialog(String title,Component content,String btnLabel, Runnable onConfirm,Runnable onCancel) {
		this.setCloseOnOutsideClick(false);

		this.getElement().getStyle().set("padding", "0");
		this.getElement().getStyle().set("margin", "0");

		HorizontalLayout layoutTitle;

		Div header = new Div();
		H3 heading = new H3(title);
		header.add(heading);


		layoutTitle = new HorizontalLayout(header);


		layoutTitle.setDefaultVerticalComponentAlignment(Alignment.CENTER);
		layoutTitle.getStyle().set("margin-top", "-14px");
		layoutTitle.getStyle().set("height", "30px");
		VerticalLayout globalLayout = new VerticalLayout();
		globalLayout.setSpacing(false);
		globalLayout.setPadding(false);
		globalLayout.setWidthFull();

		Hr hr = new Hr();
		hr.getStyle().set("border", "1px solid #ccc");
		hr.getStyle().set("width", "100%");

		globalLayout.add(hr);

		confirmButton = new Button(btnLabel, event -> {
			if(onConfirm!=null)
				onConfirm.run();
			this.close();
		});
		if(DMConstants.DELETE.equals(btnLabel))
			confirmButton.addThemeVariants(ButtonVariant.LUMO_ERROR);
		else
			confirmButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
		Button cancelButton = new Button(DMConstants.CANCEL, event -> {
			if(onCancel!=null)
				onCancel.run();
			this.close();
		});
		HorizontalLayout footerLayout = new HorizontalLayout();
		footerLayout.setWidthFull();
		footerLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.END);
		footerLayout.setSpacing(true);
		footerLayout.getStyle().set("background-color", "#f8f9fa");
		footerLayout.getStyle().set("padding", "1rem");
		cancelButton.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
		footerLayout.add(cancelButton, confirmButton);

		VerticalLayout contentLayout = new VerticalLayout(
				layoutTitle,globalLayout,content);
		contentLayout.setPadding(true);
		contentLayout.setSpacing(true);
		this.setMinWidth("40%");
		this.add(contentLayout, footerLayout);

	}
	public Button getConfirmButton() {
		return confirmButton;
	}
}
