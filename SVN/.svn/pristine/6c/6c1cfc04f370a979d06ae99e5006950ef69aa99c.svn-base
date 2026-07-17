package com.nettom.ace.ucmdb.ui.explorer.views;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Version;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvBoard;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvInterfaceAssociation;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.domain.service.view.InvTransmissionLinkService;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.NEInterfaceAssociation;
import com.nettom.ace.ucmdb.ui.utils.PortAssociationModel;
import com.nettom.ace.ucmdb.ui.utils.PortAssociationModelFilter;
import com.nettom.ace.ucmdb.ui.utils.UcmdbConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.grid.HeaderRow;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.textfield.TextFieldVariant;
import com.vaadin.flow.data.provider.ListDataProvider;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.function.ValueProvider;

public class TrLinkPortAssociationsComponent extends VerticalLayout{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<PortAssociationModel> datas = new ArrayList<>();
	private Grid<PortAssociationModel> grid = new Grid<>(PortAssociationModel.class, false);
	private ListDataProvider<PortAssociationModel> dataProvider;
	Grid.Column<PortAssociationModel> ne1Column;
	Grid.Column<PortAssociationModel> port1Column;
	Grid.Column<PortAssociationModel> protectionPort1Column;
	Grid.Column<PortAssociationModel> xpicPort1Column;
	Grid.Column<PortAssociationModel> ne2Column;
	Grid.Column<PortAssociationModel> port2Column;
	Grid.Column<PortAssociationModel> protectionPort2Column;
	Grid.Column<PortAssociationModel> xpicPort2Column;
	private static final String NE1 = getTranslation("ucmdb.view.transmission.link.ne1");
	private static final String PORT1 = getTranslation("ucmdb.view.transmission.link.port1");
	private static final String PROTECTION_PORT1 = getTranslation("ucmdb.view.transmission.link.protectionPort1");
	private static final String XPIC_PORT1 = getTranslation("ucmdb.view.transmission.link.xpicPort1");
	private static final String NE2 = getTranslation("ucmdb.view.transmission.link.ne2");
	private static final String PROTECTION_PORT2 = getTranslation("ucmdb.view.transmission.link.protectionPort2");
	private static final String PORT2 = getTranslation("ucmdb.view.transmission.link.port2");
	private static final String XPIC_PORT2 = getTranslation("ucmdb.view.transmission.link.xpicPort2");
	
	public TrLinkPortAssociationsComponent(InvTransmissionLinkService service,PossibleNodeType possibleNodeType,String elementObjectId) {
			super();
		   Component portAssociationsComponent = buildPortAssociationsComponentTabContent();
		   fillGrid();
		   add(portAssociationsComponent); 
	}
	
	private Component buildPortAssociationsComponentTabContent() {

		ne1Column = grid.addColumn((ValueProvider<PortAssociationModel, String>) PortAssociationModel::getNe1)
				.setFlexGrow(0);
		port1Column = grid.addColumn((ValueProvider<PortAssociationModel, String>) PortAssociationModel::getPort1);
		protectionPort1Column = grid
				.addColumn((ValueProvider<PortAssociationModel, String>) PortAssociationModel::getProtectionPort1);
		xpicPort1Column = grid
				.addColumn((ValueProvider<PortAssociationModel, String>) PortAssociationModel::getXpicPort1);
		ne2Column = grid.addColumn((ValueProvider<PortAssociationModel, String>) PortAssociationModel::getNe2)
				.setFlexGrow(0);
		port2Column = grid.addColumn((ValueProvider<PortAssociationModel, String>) PortAssociationModel::getPort2);
		protectionPort2Column = grid
				.addColumn((ValueProvider<PortAssociationModel, String>) PortAssociationModel::getProtectionPort2);
		xpicPort2Column = grid
				.addColumn((ValueProvider<PortAssociationModel, String>) PortAssociationModel::getXpicPort2);
		dataProvider = new ListDataProvider<>(datas);
		PortAssociationModelFilter portAssociationModelFilter = new PortAssociationModelFilter(dataProvider);

		grid.getHeaderRows().clear();
		HeaderRow headerRow = grid.appendHeaderRow();

		headerRow.getCell(ne1Column).setComponent(createFilterHeader(NE1, portAssociationModelFilter::setNe1));

		headerRow.getCell(port1Column).setComponent(createFilterHeader(PORT1, portAssociationModelFilter::setPort1));
		headerRow.getCell(protectionPort1Column)
				.setComponent(createFilterHeader(PROTECTION_PORT1, portAssociationModelFilter::setProtectionPort1));

		headerRow.getCell(xpicPort1Column)
				.setComponent(createFilterHeader(XPIC_PORT1, portAssociationModelFilter::setXpicPort1));

		headerRow.getCell(ne2Column).setComponent(createFilterHeader(NE2, portAssociationModelFilter::setNe2));

		headerRow.getCell(port2Column).setComponent(createFilterHeader(PORT2, portAssociationModelFilter::setPort2));
		headerRow.getCell(protectionPort2Column)
				.setComponent(createFilterHeader(PROTECTION_PORT2, portAssociationModelFilter::setProtectionPort2));

		headerRow.getCell(xpicPort2Column)
				.setComponent(createFilterHeader(XPIC_PORT2, portAssociationModelFilter::setXpicPort2));
		return grid;
	}
	private static Component createFilterHeader(String labelText, Consumer<String> filterChangeConsumer) {
		Label label = new Label(labelText);
		label.getStyle().set("padding-top", "var(--lumo-space-m)").set("font-size", "var(--lumo-font-size-xs)");
		TextField textField = new TextField();
		textField.setValueChangeMode(ValueChangeMode.EAGER);
		textField.setClearButtonVisible(true);
		textField.addThemeVariants(TextFieldVariant.LUMO_SMALL);
		textField.setWidthFull();
		textField.getStyle().set("max-width", "100%");
		textField.addValueChangeListener(e -> filterChangeConsumer.accept(e.getValue()));
		VerticalLayout layout = new VerticalLayout(label, textField);
		layout.getThemeList().clear();
		layout.getThemeList().add("spacing-xs");

		return layout;
	}
	private void fillGrid() {
		String interface1Id=null,interface2Id=null;
	//	if (interface1.getValue() == null || interface2.getValue() == null)
		if (interface1Id == null || interface2Id == null)
			return;
		Map<String, Map<String, InvInterfaceAssociation>> map1 = new LinkedHashMap<String, Map<String, InvInterfaceAssociation>>();
		Map<String, Map<String, InvInterfaceAssociation>> map2 = new LinkedHashMap<String, Map<String, InvInterfaceAssociation>>();
		InvNodeInterface interface1DB = UcmdbServices.getInstance().getInvNodeInterfaceService()
				.loadById(interface1Id);
		InvNodeInterface interface2DB = UcmdbServices.getInstance().getInvNodeInterfaceService()
				.loadById(interface2Id);

		List<InvInterfaceAssociation> invInterfaceAssociation1 = UcmdbServices.getInstance()
				.getInvInterfaceAssociationService().findByVersionIdAndNodeIdAndMainInterfaceKey(getSelectedVersionId(),
						interface1DB.getNodeId(), interface1DB.getNodeIndex());
		NEInterfaceAssociation neInterfaceAssociation1 = new NEInterfaceAssociation(invInterfaceAssociation1);
		if (neInterfaceAssociation1 != null)
			map1 = neInterfaceAssociation1.getAssociatedPorts(interface1DB.getNodeIndex());

		List<InvInterfaceAssociation> invInterfaceAssociation2 = UcmdbServices.getInstance()
				.getInvInterfaceAssociationService().findByVersionIdAndNodeIdAndMainInterfaceKey(getSelectedVersionId(),
						interface2DB.getNodeId(), interface2DB.getNodeIndex());
		NEInterfaceAssociation neInterfaceAssociation2 = new NEInterfaceAssociation(invInterfaceAssociation2);
		if (neInterfaceAssociation2 != null)
			map2 = neInterfaceAssociation2.getAssociatedPorts(interface2DB.getNodeIndex());
		ArrayList<ArrayList<String>> rows1 = new ArrayList<ArrayList<String>>();
		for (String key : map1.keySet()) {
			String xpic = "";
			String protection = "";
			InvNodeInterface invNodeInterface = UcmdbServices.getInstance().getInvNodeInterfaceService()
					.findByNodeIdAndNodeIndex(interface1DB.getNodeId(), key);
			if (invNodeInterface != null) {
				InvBoard invBoard = UcmdbServices.getInstance().getInvBoardService()
						.findByIdAndVersionId(invNodeInterface.getBoardId(), getSelectedVersionId());
				InvBoard xpicBoard = UcmdbServices.getInstance().getInvBoardService()
						.findByIdAndVersionId(invBoard.getXpicBoardId(), getSelectedVersionId());
				Collection<InvNodeInterface> invNodeInterfaces = null;// TODO
				if (xpicBoard != null && invNodeInterfaces.size() > 0) {
					xpic = invNodeInterfaces.iterator().next().getNodeIndex() + "|";
				}
				InvInterfaceAssociation interfaceAssociation = UcmdbServices.getInstance()
						.getInvInterfaceAssociationService().findFirstByVersionIdAndNodeIdAndMainInterfaceKey(
								getSelectedVersionId(), invNodeInterface.getNodeId(), invNodeInterface.getNodeIndex());
				if (interfaceAssociation != null)
					protection = interfaceAssociation.getAssociatedInterfaceKey() + "|";

			}

			List<String> oList = neInterfaceAssociation1.getProtectionsForMain(key);
			if (oList != null && oList.size() > 0) {
				for (String p : oList) {
					protection += p + "|";
				}
			}
			oList = neInterfaceAssociation1.getXpicsForMain(key);
			if (oList != null && oList.size() > 0) {
				for (String p : oList) {
					xpic += p + "|";
				}
			}
			if (protection.contains("|"))
				protection = protection.substring(0, protection.lastIndexOf("|"));
			if (xpic.contains("|"))
				xpic = xpic.substring(0, xpic.lastIndexOf("|"));

			ArrayList<String> row = new ArrayList<String>();
			row.add(interface1DB.getNodeName());
			row.add(key);
			row.add(protection);
			row.add(xpic);
			rows1.add(row);
		}

		ArrayList<ArrayList<String>> rows2 = new ArrayList<ArrayList<String>>();
		for (String key : map2.keySet()) {
			String xpic = "";
			String protection = "";

			InvNodeInterface invNodeInterface = UcmdbServices.getInstance().getInvNodeInterfaceService()
					.findByNodeIdAndNodeIndex(interface2DB.getNodeId(), key);
			if (invNodeInterface != null) {
				InvBoard invBoard = UcmdbServices.getInstance().getInvBoardService()
						.findByIdAndVersionId(invNodeInterface.getBoardId(), getSelectedVersionId());
				InvBoard xpicBoard = UcmdbServices.getInstance().getInvBoardService()
						.findByIdAndVersionId(invBoard.getXpicBoardId(), getSelectedVersionId());
				Collection<InvNodeInterface> invNodeInterfaces = null;// TODO
				if (xpicBoard != null && invNodeInterfaces.size() > 0) {
					xpic = invNodeInterfaces.iterator().next().getNodeIndex() + "|";
				}
				InvInterfaceAssociation interfaceAssociation = UcmdbServices.getInstance()
						.getInvInterfaceAssociationService().findFirstByVersionIdAndNodeIdAndMainInterfaceKey(
								getSelectedVersionId(), invNodeInterface.getNodeId(), invNodeInterface.getNodeIndex());
				if (interfaceAssociation != null)
					protection = interfaceAssociation.getAssociatedInterfaceKey() + "|";

			}

			List<String> oList = neInterfaceAssociation2.getProtectionsForMain(key);
			if (oList != null && oList.size() > 0) {
				for (String p : oList) {
					protection += p + "|";
				}
			}
			oList = neInterfaceAssociation2.getXpicsForMain(key);
			if (oList != null && oList.size() > 0) {
				for (String p : oList) {
					xpic += p + "|";
				}
			}
			if (protection.contains("|"))
				protection = protection.substring(0, protection.lastIndexOf("|"));
			if (xpic.contains("|"))
				xpic = xpic.substring(0, xpic.lastIndexOf("|"));

			ArrayList<String> row = new ArrayList<String>();
			row.add(interface2DB.getNodeName());
			row.add(key);
			row.add(protection);
			row.add(xpic);
			rows2.add(row);
		}
		ArrayList<ArrayList<String>> result = new ArrayList<ArrayList<String>>();
		if (rows1.size() >= rows2.size()) {
			result.addAll(rows1);
			for (int i = 0; i < rows2.size(); i++) {
				ArrayList<String> row = result.get(i);
				row.addAll(rows2.get(i));
			}
		} else {
			result.addAll(rows2);
			for (int i = 0; i < rows1.size(); i++) {
				ArrayList<String> row = result.get(i);
				row.addAll(0, rows1.get(i));
			}

			for (int i = rows1.size(); i < rows2.size(); i++) {
				ArrayList<String> row = result.get(i);
				row.add(0, "");
				row.add(0, "");
				row.add(0, "");
				row.add(0, "");
			}
		}
		datas = new ArrayList<>();
		for (List<String> res : result)
			datas.add(new PortAssociationModel(res.get(0), res.get(1), res.get(2), res.get(3), res.get(4), res.get(5),
					res.get(6), res.get(7)));

		dataProvider = new ListDataProvider<>(datas);
		grid.setDataProvider(dataProvider);

	}
	public static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
	public String getSelectedVersionId() {
		Version selectedVersion = (Version) UI.getCurrent().getSession().getAttribute(UcmdbConstant.NETWORK_VERSION);
		return selectedVersion.getIdVersion();
	}
}
