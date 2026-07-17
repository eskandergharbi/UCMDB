package com.nettom.ace.ucmdb.ui.csvimport;

import java.util.LinkedList;

import com.nettom.ace.ucmdb.domain.exception.UcmdbException;
import com.nettom.ace.ucmdb.domain.model.Attribute;
import com.nettom.ace.ucmdb.domain.model.network.passiveelement.Category;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.QUcmdbErrorImportLine;
import com.nettom.ace.ucmdb.domain.model.ucmdberrorimport.UcmdbErrorImport;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNode;
import com.nettom.ace.ucmdb.domain.model.view.network.InvOspPathway;
import com.nettom.ace.ucmdb.domain.service.common.ClientCsvHandler;
import com.nettom.ace.ucmdb.domain.service.common.CsvAttributeProvider;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;

public class CsvImportComponent extends AbstractCsvImporter<InvOspPathway> {

	/**
	 * 
	 */

	private static final long serialVersionUID = 1L;

	private String type;
	private ClientCsvHandler clientCsvHandler;


	public CsvImportComponent(String nodeType, ClientCsvHandler clientCsvHandler) {
		super(nodeType);
		this.clientCsvHandler = clientCsvHandler;
		this.type = nodeType;
 	}

	public CsvImportComponent(String nodeType, ClientCsvHandler clientCsvHandler,Category category) {
		super(nodeType,category);
		this.clientCsvHandler = clientCsvHandler;
		this.type = nodeType;
		this.category = category;
	}
	
	public CsvImportComponent(String nodeType, ClientCsvHandler clientCsvHandler,Category category,String commandId) {
		super(nodeType,category, commandId); 
		this.clientCsvHandler = clientCsvHandler;
		this.type = nodeType;
		this.commandId = commandId;
	}
	@Override
	protected void executeImport() {
		try {
			UcmdbErrorImport x = clientCsvHandler.executeImport(getFileContent(), getAttribute(),
					getSelectedVersionId(), getSeparatorcombo().getValue().toString(),
					getHeaderIsFirstRow().getValue());
			if(x != null)
			getErrorDialog(x.getId());
		} catch (UcmdbException e) {
			e.printStackTrace();
		}
	}

	@Override
	public String getTitle() {
		return "CSV Import To ACE";
	}

	@Override
	protected Class getEntityClass() {
		return InvNode.class;
	}

	@Override
	public LinkedList<Attribute> getAttributes() {
		return CsvAttributeProvider.getAttributes(nodeType,category,commandId);
	}

	public Attribute[] getAttribute() {
		LinkedList<Attribute> attributes = CsvAttributeProvider.getAttributes(nodeType,category,commandId);
		return attributes.toArray(new Attribute[0]);
	}

	public Component getErrorDialog(String importId) {
		Dialog dialog = new Dialog();
		dialog.setCloseOnEsc(false);
		dialog.setDraggable(true);
		dialog.setCloseOnOutsideClick(false);
		dialog.setResizable(true);
		dialog.setHeight("65%");
		dialog.setWidth("70%");

		Div titleBar = new Div();
		titleBar.getStyle().set("margin-left", "-24px");
		titleBar.getStyle().set("margin-bottom", "18px");
		titleBar.getStyle().set("margin-top", "-24px");
		titleBar.getStyle().set("color", "#007dc3");
		Icon icon = new Icon(VaadinIcon.CLOSE_SMALL);
		icon.getElement().getStyle().set("float", "right");
		icon.getElement().getStyle().set("width", "15px");
		icon.getElement().getStyle().set("margin-right", "-10px");
		icon.getElement().getStyle().set("margin-top", "7px");
		icon.getElement().getStyle().set("cursor", "pointer");

		titleBar.add(icon);

		icon.addClickListener(e -> {
			UcmdbServiceProvider.getInstance().getUcmdbErrorImportService().deleteById(importId);
			dialog.close();
		});

		dialog.add(titleBar);

		HorizontalLayout layout = new HorizontalLayout();

		H2 title = new H2();
		title.setText(UcmdbI18NProvider.getTranslation("ucmdb.list.of.not.imported.item"));

		layout.add(title);

		layout.setJustifyContentMode(JustifyContentMode.CENTER);
		layout.setAlignItems(Alignment.CENTER);

		dialog.add(layout);

		UcmdbErrorGrid grid = new UcmdbErrorGrid(importId);
		grid.setHeight("70%");
		dialog.add(grid);

		Button close = new Button("Ok"/* , new IronIcon("vaadin", "close-circle-o") */, event -> {
			UcmdbServiceProvider.getInstance().getUcmdbErrorImportService().deleteById(importId);
			dialog.close();
		});

		close.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE);

		HorizontalLayout footer = new HorizontalLayout();
		footer.add(close);
		footer.setJustifyContentMode(JustifyContentMode.END);

		dialog.add(footer);
		if(hasError(importId))
		dialog.open();

		return dialog;
	}

	private boolean hasError(String importId) {
		return UcmdbServiceProvider.getInstance().getUcmdbErrorImportLineService().countAnyMatching(
				QUcmdbErrorImportLine.ucmdbErrorImportLine.importId.eq(importId)) > 0;
	}
}
