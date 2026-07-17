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

public class ErrorDialog extends Dialog {

	private static final long serialVersionUID = 1L;

	public ErrorDialog(String title, Component content, String btnLabel) {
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

		Button okButton = new Button(btnLabel, event -> this.close());
		okButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);


		HorizontalLayout footerLayout = new HorizontalLayout();
		footerLayout.setWidthFull();
		footerLayout.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
		footerLayout.setSpacing(true);
		footerLayout.getStyle().set("background-color", "#f8f9fa");
		footerLayout.getStyle().set("padding", "1rem");
		footerLayout.getStyle().set("margin", "0");
		footerLayout.getStyle().set("box-sizing", "border-box");
		footerLayout.add(okButton);
		VerticalLayout contentLayout = new VerticalLayout(layoutTitle, globalLayout, content);
		contentLayout.setPadding(true);
		contentLayout.setSpacing(true);
		contentLayout.setWidthFull();
		this.add(contentLayout, footerLayout);
		this.getElement().getStyle().set("box-sizing", "border-box");
		this.getElement().getStyle().set("width", "100%");
	}
}

