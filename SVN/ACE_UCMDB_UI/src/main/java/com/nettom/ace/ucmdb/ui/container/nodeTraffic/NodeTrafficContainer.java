package com.nettom.ace.ucmdb.ui.container.nodeTraffic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

import com.nettom.ace.ucmdb.domain.dto.NodeTrafficDto;
import com.nettom.ace.ucmdb.domain.model.UserTypes.PossibleNodeType;
import com.nettom.ace.ucmdb.domain.model.network.Node;
import com.nettom.ace.ucmdb.domain.model.view.network.InvNetworkElement;
import com.nettom.ace.ucmdb.ui.UcmdbConstantUtils;
import com.nettom.ace.ucmdb.ui.explorer.invetory.InventoryLayout;
import com.nettom.ace.ucmdb.ui.menu.AppRouteConstant;
import com.nettom.ace.ucmdb.ui.utils.UcmdbServices;
import com.nettom.ace.ucmdb.ui.views.container.ContentContainer;
import com.nettom.ace.ucmdb.utils.UcmdbServiceProvider;
import com.vaadin.componentfactory.multiselect.MultiComboBox;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.Route;

@Route(value = AppRouteConstant.NODE_TRAFFIC, layout = InventoryLayout.class)
public class NodeTrafficContainer extends ContentContainer<InvNetworkElement>{
	private static final long serialVersionUID = 1L;
	
	Checkbox allTypes = new Checkbox("All Types");
	ComboBox<PossibleNodeType> types = new ComboBox<PossibleNodeType>();
	MultiComboBox<Node> nodes = new MultiComboBox<Node>();
	Button export = new Button("Export");
	Div gridContainer = new Div();
	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		super.beforeEnter(event);
		setContent(new Div());
		
		gridContainer.setWidthFull();
		gridContainer.setHeightFull();
		types.setLabel("Node Types");
		nodes.setLabel("Nodes");
		types.setItems(PossibleNodeType.getNodeTrafficTypes());
		types.addValueChangeListener(e -> {
			nodes.setDataProvider(UcmdbServices.getInstance().getUcmdbDataProvider().getNodeTrafficComboboxProvider(e.getValue(), UcmdbConstantUtils.getSelectedVersionId()));
			nodes.setItemLabelGenerator(Node::getName);
		});
		
		
		allTypes.addValueChangeListener(e -> {
			types.setEnabled(!e.getValue());
			nodes.setEnabled(!e.getValue());
		});
		
		export.addClickListener(e -> {
			gridContainer.removeAll();
			List<NodeTrafficDto> data = null;
			if (allTypes.getValue()) {
				data = UcmdbServiceProvider.getInstance().getCircuitService().getNodeTrafficData(PossibleNodeType.getNodeTrafficTypes(), new HashSet<>(), UcmdbConstantUtils.getSelectedVersionId());
			}
			else {
				data = UcmdbServiceProvider.getInstance().getCircuitService().getNodeTrafficData(new ArrayList<>(Arrays.asList(types.getValue())), nodes.getValue(), UcmdbConstantUtils.getSelectedVersionId());
			}
			
			gridContainer.add(new NodeTrafficGrid(data));
		});
		
		HorizontalLayout hz = new HorizontalLayout();
		hz.add(types, nodes, allTypes, export);
		hz.setAlignItems(Alignment.END);
		add(hz, gridContainer);
	}
}
