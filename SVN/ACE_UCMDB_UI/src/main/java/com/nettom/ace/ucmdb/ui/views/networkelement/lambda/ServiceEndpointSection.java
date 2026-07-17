package com.nettom.ace.ucmdb.ui.views.networkelement.lambda;

import java.util.List;
import java.util.Optional;

import com.nettom.ace.ucmdb.domain.dto.LightBoardDTO;
import com.nettom.ace.ucmdb.domain.model.dwdm.lambda.LambdaService;
import com.nettom.ace.ucmdb.domain.model.view.network.InvWdm;
import com.nettom.ace.ucmdb.domain.model.view.physicalconfiguration.InvNodeInterface;
import com.nettom.ace.ucmdb.ui.config.UcmdbI18NProvider;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ValidationResult;
import com.vaadin.flow.data.provider.Query;

public class ServiceEndpointSection extends VerticalLayout {

	private static final long serialVersionUID = 1L;

	private final String versionId;
	private final boolean isStartEndpoint;

	private ComboBox<InvWdm> nodeCombo;
	private ComboBox<LightBoardDTO> boardCombo;
	private ComboBox<InvNodeInterface> lineInterfaceCombo;
	private ComboBox<InvNodeInterface> clientInterfaceCombo;

	public ServiceEndpointSection(String versionId, String title, VaadinIcon icon, boolean isStartEndpoint) {
		this.versionId = versionId;
		this.isStartEndpoint = isStartEndpoint;

		setPadding(true);
		setSpacing(true);
		setWidthFull();
		getStyle()
				.set("background", "var(--lumo-contrast-5pct)")
				.set("border-radius", "var(--lumo-border-radius-m)")
				.set("border-left", "4px solid var(--lumo-primary-color)");

		add(createSectionHeader(title, icon));
		add(createForm());
	}

	private HorizontalLayout createSectionHeader(String title, VaadinIcon iconType) {
		HorizontalLayout header = new HorizontalLayout();
		header.setAlignItems(FlexComponent.Alignment.CENTER);
		header.setSpacing(true);

		Icon icon = iconType.create();
		icon.setSize("20px");
		icon.setColor("var(--lumo-primary-color)");

		Span titleSpan = new Span(title);
		titleSpan.getStyle()
				.set("font-weight", "600")
				.set("font-size", "var(--lumo-font-size-m)");

		header.add(icon, titleSpan);
		return header;
	}

	private FormLayout createForm() {
		FormLayout form = new FormLayout();
		form.setResponsiveSteps(
				new FormLayout.ResponsiveStep("0", 1),
				new FormLayout.ResponsiveStep("500px", 2));

		nodeCombo = createCombo(getTranslation("ucmdb.view.node"));
		nodeCombo.setItemLabelGenerator(wdm -> wdm.getObjectId() != null ? wdm.getObjectId() : wdm.getName());
		nodeCombo.addValueChangeListener(e -> {
			if (e.isFromClient()) {
				onNodeChanged(e.getValue());
			}
		});

		boardCombo = createCombo(getTranslation("ucmdb.view.transponder.board"));
		boardCombo.setItemLabelGenerator(LightBoardDTO::getDisplayText);
		boardCombo.addValueChangeListener(e -> {
			if (e.isFromClient()) {
				onBoardChanged(e.getValue());
			}
		});

		lineInterfaceCombo = createCombo(getTranslation("ucmdb.view.line.interface"));
		lineInterfaceCombo.setItemLabelGenerator(this::formatInterface);

		clientInterfaceCombo = createCombo(getTranslation("ucmdb.view.client.interface"));
		clientInterfaceCombo.setItemLabelGenerator(this::formatInterface);

		form.add(nodeCombo, boardCombo, lineInterfaceCombo, clientInterfaceCombo);
		return form;
	}

	private <T> ComboBox<T> createCombo(String label) {
		ComboBox<T> combo = new ComboBox<>(label);
		combo.setWidthFull();
		combo.setClearButtonVisible(true);
		return combo;
	}

	private String formatInterface(InvNodeInterface iface) {
		if (iface == null) {
			return "";
		}
		String key = iface.getKey();
		if (key != null && !key.isEmpty()) {
			return key;
		}
		return iface.getInterfaceName() != null ? iface.getInterfaceName() : iface.getId();
	}

	public void setAvailableNodes(List<InvWdm> nodes) {
		nodeCombo.setItems(nodes);
	}

	public void selectNode(InvWdm node) {
		nodeCombo.setValue(node);
		loadBoardsForNode(node.getId());
	}

	public void clearSelection() {
		boardCombo.clear();
		boardCombo.setItems();
		lineInterfaceCombo.clear();
		lineInterfaceCombo.setItems();
		clientInterfaceCombo.clear();
		clientInterfaceCombo.setItems();
	}

	private void onNodeChanged(InvWdm node) {
		clearSelection();
		if (node != null) {
			loadBoardsForNode(node.getId());
		}
	}

	private void onBoardChanged(LightBoardDTO board) {
		lineInterfaceCombo.clear();
		lineInterfaceCombo.setItems();
		clientInterfaceCombo.clear();
		clientInterfaceCombo.setItems();

		if (board != null) {
			loadInterfacesForBoard(board.getId());
		}
	}

	private void loadBoardsForNode(String nodeId) {
		List<LightBoardDTO> boards = UcmdbServiceProvider.getInstance()
				.getNodeBoardService()
				.findTransponderBoards(versionId, nodeId, null, 0, 1000);
		boardCombo.setItems(boards);
	}

	private void loadInterfacesForBoard(String boardId) {
		List<InvNodeInterface> lineInterfaces = UcmdbServices.getInstance()
				.getInvNodeInterfaceService()
				.findLineInterfacesByBoardIdAndVersionId(boardId, versionId);
		lineInterfaceCombo.setItems(lineInterfaces);

		List<InvNodeInterface> clientInterfaces = UcmdbServices.getInstance()
				.getInvNodeInterfaceService()
				.findClientInterfacesByBoardIdAndVersionId(boardId, versionId);
		clientInterfaceCombo.setItems(clientInterfaces);
	}

	public void populateFromService(LambdaService service) {
		String interfaceKey = isStartEndpoint ? service.getStartInterface() : service.getEndInterface();
		String lineKey = isStartEndpoint ? service.getStartInterLine() : service.getEndInterLine();

		if (interfaceKey == null) {
			return;
		}

		InvWdm node = nodeCombo.getValue();
		if (node == null) {
			return;
		}

		InvNodeInterface iface = UcmdbServices.getInstance()
				.getInvNodeInterfaceService()
				.findByNodeIdAndNodeIndex(node.getId(), interfaceKey);

		if (iface == null || iface.getBoardId() == null) {
			return;
		}

		boardCombo.getDataProvider()
				.fetch(new Query<>())
				.filter(b -> b.getId().equals(iface.getBoardId()))
				.findFirst()
				.ifPresent(board -> {
					boardCombo.setValue(board);
					loadInterfacesForBoard(board.getId());

					findInterfaceByKey(clientInterfaceCombo, interfaceKey)
							.ifPresent(clientInterfaceCombo::setValue);
					findInterfaceByKey(lineInterfaceCombo, lineKey)
							.ifPresent(lineInterfaceCombo::setValue);
				});
	}

	private Optional<InvNodeInterface> findInterfaceByKey(ComboBox<InvNodeInterface> combo, String key) {
		if (key == null) {
			return Optional.empty();
		}
		return combo.getDataProvider()
				.fetch(new Query<>())
				.filter(i -> key.equals(i.getKey()))
				.findFirst();
	}

	public void bindToForm(Binder<LambdaService> binder) {
		String nodeRequiredKey = isStartEndpoint
				? "ucmdb.view.start.node.required"
				: "ucmdb.view.end.node.required";
		String lineRequiredKey = isStartEndpoint
				? "ucmdb.view.start.line.interface.required"
				: "ucmdb.view.end.line.interface.required";
		String clientRequiredKey = isStartEndpoint
				? "ucmdb.view.start.client.interface.required"
				: "ucmdb.view.end.client.interface.required";

		binder.forField(nodeCombo)
				.withValidator((value, context) -> value != null
						? ValidationResult.ok()
						: ValidationResult.error(getTranslation(nodeRequiredKey)))
				.bind(
						service -> findNodeById(isStartEndpoint ? service.getStartNodeId() : service.getEndNodeId()),
						(service, node) -> {
							if (isStartEndpoint) {
								service.setStartNodeId(node != null ? node.getId() : null);
							} else {
								service.setEndNodeId(node != null ? node.getId() : null);
							}
						});

		binder.forField(lineInterfaceCombo)
				.withValidator((value, context) -> value != null
						? ValidationResult.ok()
						: ValidationResult.error(getTranslation(lineRequiredKey)))
				.bind(
						service -> null,
						(service, iface) -> {
							if (isStartEndpoint) {
								service.setStartInterLine(getInterfaceKey(iface));
							} else {
								service.setEndInterLine(getInterfaceKey(iface));
							}
						});

		binder.forField(clientInterfaceCombo)
				.withValidator((value, context) -> value != null
						? ValidationResult.ok()
						: ValidationResult.error(getTranslation(clientRequiredKey)))
				.bind(
						service -> null,
						(service, iface) -> {
							if (isStartEndpoint) {
								service.setStartInterface(getInterfaceKey(iface));
							} else {
								service.setEndInterface(getInterfaceKey(iface));
							}
						});
	}

	private InvWdm findNodeById(String nodeId) {
		if (nodeId == null) {
			return null;
		}
		return nodeCombo.getDataProvider()
				.fetch(new Query<>())
				.filter(n -> n.getId().equals(nodeId))
				.findFirst()
				.orElse(null);
	}

	private String getInterfaceKey(InvNodeInterface iface) {
		return iface != null ? iface.getKey() : null;
	}

	public InvWdm getSelectedNode() {
		return nodeCombo.getValue();
	}

	public InvNodeInterface getLineInterface() {
		return lineInterfaceCombo.getValue();
	}

	public InvNodeInterface getClientInterface() {
		return clientInterfaceCombo.getValue();
	}

	public ComboBox<InvWdm> getNodeCombo() {
		return nodeCombo;
	}

	public ComboBox<LightBoardDTO> getBoardCombo() {
		return boardCombo;
	}

	public ComboBox<InvNodeInterface> getLineInterfaceCombo() {
		return lineInterfaceCombo;
	}

	public ComboBox<InvNodeInterface> getClientInterfaceCombo() {
		return clientInterfaceCombo;
	}

	private static String getTranslation(String key) {
		return UcmdbI18NProvider.getInstance().getTranslation(key, UI.getCurrent().getLocale());
	}
}
